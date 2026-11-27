package hackclient.rise;

import net.minecraft.client.d;
import net.minecraft.client.entity.c;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import net.minecraft.util.bt;
import net.minecraft.util.cf;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;

/**
 * Runtime hooks invoked by ASM-patched MC classes (GuiScreen, Minecraft, EntityRenderer,
 * LayerArmorBase, GuiIngame, ItemRenderer) for InputFix, NoViewBob, OldAnimations, and SmoothZoom.
 */
public final class ModHooks {
    private static final float SNEAK_EYE_HEIGHT = 1.54F;
    private static final float STAND_EYE_HEIGHT = 1.62F;
    private static float smoothEyeHeight = STAND_EYE_HEIGHT;
    private static long lastSneakNano = 0L;
    private static long lastSneakAdvanceNano = 0L;

    private static float lastSwingProgress = 0.0F;
    private static boolean usingSwingTriggered = false;
    private static boolean suppressLeftAfterUse = false;

    private static final float DEFAULT_ZOOM_SCALE = 4.0F;
    private static float zoomScale = DEFAULT_ZOOM_SCALE;
    private static boolean zoomActive = false;
    private static boolean savedSmoothCamera = false;
    private static float worldZoomFov = -1.0F;
    private static float handZoomFov = -1.0F;
    private static long lastWorldZoomNano = 0L;
    private static long lastHandZoomNano = 0L;

    private static gn cachedManager = null;
    private static InputFixModule cachedInputFix = null;
    private static NoViewBobModule cachedNoViewBob = null;
    private static OldAnimationsModule cachedOldAnim = null;
    private static SmoothZoomModule cachedSmoothZoom = null;

    private static String cachedZoomKeySpec = null;
    private static int cachedZoomMouseBtn = -1;
    private static int cachedZoomKeyCode = 0;

    private ModHooks() {}

    private static void ensureModuleCache() {
        gn mgr = a.a.g();
        if (mgr == null || mgr == cachedManager) {
            return;
        }
        cachedManager = mgr;
        cachedInputFix = mgr.c(InputFixModule.class);
        cachedNoViewBob = mgr.c(NoViewBobModule.class);
        cachedOldAnim = mgr.c(OldAnimationsModule.class);
        cachedSmoothZoom = mgr.c(SmoothZoomModule.class);
    }

    private static InputFixModule inputFix() {
        ensureModuleCache();
        return cachedInputFix;
    }

    private static NoViewBobModule noViewBob() {
        ensureModuleCache();
        return cachedNoViewBob;
    }

    private static OldAnimationsModule oldAnim() {
        ensureModuleCache();
        return cachedOldAnim;
    }

    private static SmoothZoomModule smoothZoom() {
        ensureModuleCache();
        return cachedSmoothZoom;
    }

    // ---------------------------------------------------------------- InputFix

    /**
     * Replaces {@code Keyboard.getEventKeyState()} inside GuiScreen.handleKeyboardInput.
     * Accepts Windows IME events where keyCode == 0 and keyState == false so CJK text works.
     */
    public static boolean shouldAcceptKeyEvent() {
        if (Keyboard.getEventKeyState()) {
            return true;
        }
        InputFixModule m = inputFix();
        return m != null && m.isEnabled() && Keyboard.getEventKey() == 0 && Character.isDefined(Keyboard.getEventCharacter());
    }

    // -------------------------------------------------------------- NoViewBob

    /** World camera bobbing (Event_gb id 0 in EntityRenderer.setupCameraTransform). */
    public static boolean isCameraBobCancelled(Event_gb event) {
        if (event != null && event.isCancelled()) {
            return true;
        }
        NoViewBobModule m = noViewBob();
        return m != null && m.isEnabled();
    }

    /** First-person hand bobbing (Event_gb ids 1 and 2 in EntityRenderer.renderHand). */
    public static boolean isHandBobCancelled(Event_gb event) {
        if (event != null && event.isCancelled()) {
            return true;
        }
        NoViewBobModule m = noViewBob();
        return m != null && m.cancelsHand();
    }

    // ------------------------------------------------------------ OldAnimations

    public static boolean shouldCombineArmorTextures() {
        OldAnimationsModule m = oldAnim();
        return m != null && m.redArmor();
    }

    /** Applied to the "damage trail" guard in GuiIngame heart rendering. */
    public static boolean filterHealthTrail(boolean highlight) {
        OldAnimationsModule m = oldAnim();
        if (m != null && m.oldHealth()) {
            return false;
        }
        return highlight;
    }

    /**
     * Called at the top of ItemRenderer.renderItemInFirstPerson every frame.
     * Records swing progress and performs the 1.7 "swing while using an item" visual.
     */
    public static void onHandRender(float partialTicks) {
        d mc = d.BL();
        if (mc == null || mc.bki == null) {
            return;
        }
        lastSwingProgress = mc.bki.ba(partialTicks);

        OldAnimationsModule m = oldAnim();
        if (m == null || !m.swingWhileUsing() || !mc.bki.isUsingItem()) {
            return;
        }
        if (mc.aLB.ckU.RQ() && mc.aLB.ckS.RQ() && mc.bkA != null
            && (mc.bkA.dCK == cf.dCO || mc.bkA.dCK == cf.dCP)) {
            usingSwingTriggered = true;
            swingItemVisual(mc.bki);
        }
    }

    /**
     * Replaces the key-handling {@code player.isUsingItem()} check in Minecraft.BE() (runTick).
     * Drains queued attack clicks during item use (1.7 behavior) and prevents phantom swings or
     * accidental block-breaking at the moment eating/blocking finishes.
     */
    public static boolean trackUsingItem(c player) {
        boolean using = player.isUsingItem();
        OldAnimationsModule m = oldAnim();
        if (m == null || !m.swingWhileUsing()) {
            usingSwingTriggered = false;
            suppressLeftAfterUse = false;
            return using;
        }

        d mc = d.BL();
        if (mc == null || mc.aLB == null) {
            return using;
        }

        if (using) {
            if (mc.aLB.ckU.RQ()) {
                usingSwingTriggered = true;
            }
            while (mc.aLB.ckU.RS()) {
                usingSwingTriggered = true;
            }
        } else if (usingSwingTriggered) {
            while (mc.aLB.ckU.RS()) {
                // Discard attack clicks queued while eating/blocking
            }
            usingSwingTriggered = false;
            if (mc.aLB.ckU.RQ()) {
                suppressLeftAfterUse = true;
            }
        }
        return using;
    }

    /**
     * Filters {@code leftClick} in Minecraft.R(boolean) (sendClickBlockToController) so holding
     * left+right during 1.7 blockhit/eat does not mine a block or swing as soon as right ends.
     */
    public static boolean filterLeftClickHold(boolean leftClick) {
        if (!leftClick) {
            suppressLeftAfterUse = false;
            return false;
        }
        if (suppressLeftAfterUse) {
            d mc = d.BL();
            if (mc != null && mc.bki != null && !mc.bki.isUsingItem()) {
                return false;
            }
        }
        return true;
    }

    /**
     * Applied to the second argument of ItemRenderer.n(FF)V: in vanilla the block / eat / drink /
     * bow poses pass 0.0F as swing progress, 1.7 passes the real progress ("blockhit").
     */
    public static float blockhitProgress(float original) {
        if (original != 0.0F) {
            return original;
        }
        OldAnimationsModule m = oldAnim();
        if (m == null || !m.blockhit()) {
            return original;
        }
        d mc = d.BL();
        if (mc == null || mc.bki == null || !mc.bki.isUsingItem()) {
            return original;
        }
        return lastSwingProgress;
    }

    public static boolean isRodPose() {
        OldAnimationsModule m = oldAnim();
        if (m == null || !m.oldRod()) {
            return false;
        }
        d mc = d.BL();
        if (mc == null || mc.bki == null) {
            return false;
        }
        ItemStack held = mc.bki.VW();
        return held != null && held.bP() instanceof net.minecraft.item.be;
    }

    /** 1.7 fishing-rod first-person pose (ItemRenderer.n with rod = true). */
    public static void nRod(float equip, float swing) {
        GlStateManager.j(0.4F, -0.42F, -0.71999997F);
        GlStateManager.j(0.0F, equip * -0.6F, 0.0F);
        GlStateManager.d(50.0F, 0.0F, 1.0F, 0.0F);
        float a = bt.bx(swing * swing * (float) Math.PI);
        float b = bt.bx(bt.bK(swing) * (float) Math.PI);
        GlStateManager.d(a * -20.0F, 0.0F, 1.0F, 0.0F);
        GlStateManager.d(b * -20.0F, 0.0F, 0.0F, 1.0F);
        GlStateManager.d(b * -80.0F, 1.0F, 0.0F, 0.0F);
        GlStateManager.i(0.3F, 0.3F, 0.3F);
    }

    /** Visual-only arm swing; sends no swing packet. */
    public static void swingItemVisual(EntityLivingBase entity) {
        if (entity == null) {
            return;
        }
        if (!entity.cxK || entity.cxL >= entity.WG() / 2 || entity.cxL < 0) {
            entity.cxL = -1;
            entity.cxK = true;
        }
    }

    /**
     * 1.7 sneak: eye drops instantly to 1.54F, then eases back to 1.62F after releasing Shift.
     * Only the camera/render eye height is affected (no gameplay raycasts, no disk logging).
     */
    public static float getCameraEyeHeight(Entity entity) {
        float orig = entity.getEyeHeight();
        OldAnimationsModule m = oldAnim();
        if (m == null || !m.smoothSneak() || orig < 1.0F) {
            return orig;
        }
        d mc = d.BL();
        if (mc == null || entity != mc.bki) {
            return orig;
        }

        long now = System.nanoTime();
        boolean sneaking = entity.isSneaking();
        if (now - lastSneakAdvanceNano < 1_000_000L) {
            return sneaking ? SNEAK_EYE_HEIGHT : smoothEyeHeight;
        }

        float dt = lastSneakNano == 0L ? 0.05F : (float) (now - lastSneakNano) / 1.0E9F;
        lastSneakNano = now;
        lastSneakAdvanceNano = now;
        if (dt < 0.0F) {
            dt = 0.0F;
        } else if (dt > 0.25F) {
            dt = 0.25F;
        }

        if (sneaking) {
            smoothEyeHeight = SNEAK_EYE_HEIGHT;
        } else if (smoothEyeHeight < STAND_EYE_HEIGHT) {
            float diff = STAND_EYE_HEIGHT - smoothEyeHeight;
            smoothEyeHeight = STAND_EYE_HEIGHT - diff * (float) Math.pow(0.6, (double) dt * 20.0);
            if (STAND_EYE_HEIGHT - smoothEyeHeight < 5.0E-4F) {
                smoothEyeHeight = STAND_EYE_HEIGHT;
            }
        }
        return smoothEyeHeight;
    }

    public static void resetSneakEye() {
        smoothEyeHeight = STAND_EYE_HEIGHT;
        lastSneakNano = 0L;
        lastSneakAdvanceNano = 0L;
    }

    // -------------------------------------------------------------- SmoothZoom

    /**
     * Resolves whether the user's configured SmoothZoom key (preset dropdown or Custom Key text)
     * is currently held down. Supports MC's OptiFine zoom key, keyboard names/aliases, and MOUSE3/4/5.
     */
    private static boolean isSmoothZoomKeyDown(SmoothZoomModule m, d mc) {
        if (m == null || mc == null || mc.aLB == null) {
            return false;
        }
        String custom = m.customKey();
        String keySpec = custom.isEmpty() ? m.zoomKeyMode() : custom;
        if (keySpec == null || keySpec.isEmpty() || "MC Zoom Key".equalsIgnoreCase(keySpec)) {
            return net.minecraft.client.settings.a.a(mc.aLB.cnf);
        }
        if (!keySpec.equals(cachedZoomKeySpec)) {
            cachedZoomKeySpec = keySpec;
            cachedZoomMouseBtn = -1;
            cachedZoomKeyCode = 0;
            String norm = keySpec.trim().toUpperCase(java.util.Locale.ROOT).replace(" ", "").replace("_", "");
            if ("MOUSE1".equals(norm) || "MB1".equals(norm) || "LMB".equals(norm)) {
                cachedZoomMouseBtn = 0;
            } else if ("MOUSE2".equals(norm) || "MB2".equals(norm) || "RMB".equals(norm)) {
                cachedZoomMouseBtn = 1;
            } else if ("MOUSE3".equals(norm) || "MB3".equals(norm) || "MMB".equals(norm)) {
                cachedZoomMouseBtn = 2;
            } else if ("MOUSE4".equals(norm) || "MB4".equals(norm) || "XBUTTON1".equals(norm)) {
                cachedZoomMouseBtn = 3;
            } else if ("MOUSE5".equals(norm) || "MB5".equals(norm) || "XBUTTON2".equals(norm)) {
                cachedZoomMouseBtn = 4;
            } else {
                cachedZoomKeyCode = resolveKeyCode(norm);
            }
        }
        if (cachedZoomMouseBtn >= 0) {
            return isMouseDownSafe(cachedZoomMouseBtn);
        }
        return cachedZoomKeyCode > 0 && Keyboard.isCreated() && Keyboard.isKeyDown(cachedZoomKeyCode);
    }

    private static boolean isMouseDownSafe(int button) {
        return Mouse.isCreated() && button >= 0 && button < Mouse.getButtonCount() && Mouse.isButtonDown(button);
    }

    private static int resolveKeyCode(String norm) {
        switch (norm) {
            case "ALT":
            case "LALT":
                return Keyboard.KEY_LMENU;
            case "RALT":
                return Keyboard.KEY_RMENU;
            case "CTRL":
            case "LCTRL":
                return Keyboard.KEY_LCONTROL;
            case "RCTRL":
                return Keyboard.KEY_RCONTROL;
            case "SHIFT":
            case "LSHIFT":
                return Keyboard.KEY_LSHIFT;
            case "RSHIFT":
                return Keyboard.KEY_RSHIFT;
            case "CAPS":
            case "CAPSLOCK":
                return Keyboard.KEY_CAPITAL;
            default:
                return Keyboard.getKeyIndex(norm);
        }
    }

    /**
     * Suppresses OptiFine's built-in zoom key check when SmoothZoom is enabled so both do not fire.
     */
    public static boolean isOptiFineZoomDown(net.minecraft.client.settings.d key) {
        SmoothZoomModule m = smoothZoom();
        if (m != null && m.isEnabled()) {
            return false;
        }
        return net.minecraft.client.settings.a.a(key);
    }

    /**
     * Intercepts {@code Mouse.getEventDWheel()} inside Minecraft.BE() while holding the zoom key
     * with Wheel Zoom enabled, adjusting zoomScale (2x..20x) without scrolling the hotbar.
     */
    public static int consumeMouseWheelForZoom() {
        int wheel = Mouse.getEventDWheel();
        if (wheel == 0) {
            return 0;
        }
        SmoothZoomModule m = smoothZoom();
        d mc = d.BL();
        if (m == null || !m.wheelZoom() || mc == null || mc.bkp != null) {
            return wheel;
        }
        if (isSmoothZoomKeyDown(m, mc)) {
            zoomScale = Math.min(Math.max(zoomScale + (float) wheel / 60.0F, 2.0F), 20.0F);
            return 0;
        }
        return wheel;
    }

    /**
     * Ported from FPSMaster SmoothZoom: smoothly interpolates world and hand FOV on zoom press
     * and release using frame delta timing, with optional smooth mouse sensitivity handling.
     */
    public static float applySmoothZoom(float fov, boolean useFovSetting) {
        SmoothZoomModule m = smoothZoom();
        d mc = d.BL();
        if (m == null || !m.isEnabled() || mc == null || mc.aLB == null) {
            worldZoomFov = -1.0F;
            handZoomFov = -1.0F;
            lastWorldZoomNano = 0L;
            lastHandZoomNano = 0L;
            return fov;
        }

        boolean zoomDown = mc.bkp == null && isSmoothZoomKeyDown(m, mc);
        if (zoomDown) {
            if (!zoomActive) {
                zoomActive = true;
                savedSmoothCamera = mc.aLB.clr;
                if (mc.bke != null) {
                    mc.bke.bSf = true;
                }
            }
            if (m.smoothMouse()) {
                mc.aLB.clr = true;
            }
        } else if (zoomActive) {
            zoomActive = false;
            zoomScale = DEFAULT_ZOOM_SCALE;
            mc.aLB.clr = savedSmoothCamera;
            if (mc.bke != null) {
                mc.bke.bSf = true;
            }
        }

        float zoomedFov = fov / zoomScale;
        if (!m.smoothZoom()) {
            float instant = zoomDown ? zoomedFov : fov;
            if (useFovSetting) {
                worldZoomFov = instant;
            } else {
                handZoomFov = instant;
            }
            return instant;
        }

        long now = System.nanoTime();
        long prevNano = useFovSetting ? lastWorldZoomNano : lastHandZoomNano;
        float dt = prevNano == 0L ? (1.0F / 60.0F) : (float) (now - prevNano) / 1.0E9F;
        if (dt <= 0.0F) {
            dt = 1.0F / 240.0F;
        } else if (dt > 0.05F) {
            dt = 0.05F;
        }
        if (useFovSetting) {
            lastWorldZoomNano = now;
        } else {
            lastHandZoomNano = now;
        }

        float cur = useFovSetting ? worldZoomFov : handZoomFov;
        if (cur <= 0.0F || Float.isNaN(cur)) {
            cur = fov;
        }

        float start = zoomDown ? fov : zoomedFov;
        float target = zoomDown ? zoomedFov : fov;
        float step = m.speed() * 150.0F * dt;
        float next = stepZoomFov(cur, start, target, step);

        if (useFovSetting) {
            worldZoomFov = next;
        } else {
            handZoomFov = next;
        }
        return next;
    }

    private static float stepZoomFov(float current, float start, float target, float speed) {
        float denom = start - target;
        if (Math.abs(denom) < 1.0E-4F) {
            return target;
        }
        float k = speed / denom;
        float delta = (k * (current - start) + speed) * (start > target ? -1.0F : 1.0F);
        float next = current + delta;
        float min = Math.min(start, target);
        float max = Math.max(start, target);
        if (next < min) {
            next = min;
        } else if (next > max) {
            next = max;
        }
        if (Math.abs(next - target) < 0.05F) {
            return target;
        }
        return next;
    }

    public static void resetSmoothZoom() {
        if (zoomActive) {
            d mc = d.BL();
            if (mc != null && mc.aLB != null) {
                mc.aLB.clr = savedSmoothCamera;
            }
            if (mc != null && mc.bke != null) {
                mc.bke.bSf = true;
            }
            zoomActive = false;
        }
        zoomScale = DEFAULT_ZOOM_SCALE;
        worldZoomFov = -1.0F;
        handZoomFov = -1.0F;
        lastWorldZoomNano = 0L;
        lastHandZoomNano = 0L;
    }
}
