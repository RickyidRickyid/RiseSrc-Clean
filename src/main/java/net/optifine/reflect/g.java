package net.optifine.reflect;

import com.google.common.base.Optional;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import javax.vecmath.Matrix4f;
import net.minecraft.block.Block;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.gui.am;
import net.minecraft.client.gui.bp;
import net.minecraft.client.gui.s;
import net.minecraft.client.gui.y;
import net.minecraft.client.model.af;
import net.minecraft.client.model.ag;
import net.minecraft.client.model.aj;
import net.minecraft.client.model.ak;
import net.minecraft.client.model.an;
import net.minecraft.client.model.aq;
import net.minecraft.client.model.as;
import net.minecraft.client.model.at;
import net.minecraft.client.model.au;
import net.minecraft.client.model.o;
import net.minecraft.client.model.q;
import net.minecraft.client.model.t;
import net.minecraft.client.model.u;
import net.minecraft.client.model.v;
import net.minecraft.client.renderer.EntityRenderer;
import net.minecraft.client.renderer.block.model.ModelBlock;
import net.minecraft.client.renderer.entity.RenderBoat;
import net.minecraft.client.renderer.entity.RenderLeashKnot;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.entity.RenderMinecart;
import net.minecraft.client.renderer.entity.RendererLivingEntity;
import net.minecraft.client.renderer.tileentity.RenderEnderCrystal;
import net.minecraft.client.renderer.tileentity.RenderItemFrame;
import net.minecraft.client.renderer.tileentity.RenderWitherSkull;
import net.minecraft.client.renderer.tileentity.TileEntityBannerRenderer;
import net.minecraft.client.renderer.tileentity.TileEntityChestRenderer;
import net.minecraft.client.renderer.tileentity.TileEntityEnchantmentTableRenderer;
import net.minecraft.client.renderer.tileentity.TileEntityEnderChestRenderer;
import net.minecraft.client.renderer.tileentity.TileEntitySignRenderer;
import net.minecraft.client.renderer.tileentity.TileEntitySkullRenderer;
import net.minecraft.client.renderer.vertex.VertexFormatElement$EnumUsage;
import net.minecraft.client.resources.DefaultResourcePack;
import net.minecraft.client.resources.model.ModelManager;
import net.minecraft.client.resources.model.ModelRotation;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.aa;
import net.minecraft.entity.p;
import net.minecraft.entity.passive.z;
import net.minecraft.inventory.ab;
import net.minecraft.inventory.ad;
import net.minecraft.item.Item;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.av;
import net.minecraft.util.bq;
import net.minecraft.world.World;
import net.minecraft.world.ac;

public class g {
   private static final boolean eqx = iw("*** Reflector Forge ***");
   public static h eqy = new h("mods.betterfoliage.client.BetterFoliageClient");
   public static h eqz = new h("net.minecraftforge.fml.common.asm.transformers.BlamingTransformer");
   public static m eqA = new m(eqz, "onCrash");
   public static h eqB = new h("net.minecraftforge.event.world.ChunkWatchEvent$UnWatch");
   public static i eqC = new i(eqB, new Class[]{net.minecraft.world.b.class, net.minecraft.entity.player.e.class});
   public static h eqD = new h("net.minecraftforge.fml.relauncher.CoreModManager");
   public static m eqE = new m(eqD, "onCrash");
   public static h eqF = new h("net.minecraftforge.common.DimensionManager");
   public static m eqG = new m(eqF, "createProviderFor");
   public static m eqH = new m(eqF, "getStaticDimensionIDs");
   public static h eqI = new h("net.minecraftforge.client.event.GuiScreenEvent$DrawScreenEvent$Pre");
   public static i eqJ = new i(eqI, new Class[]{bp.class, int.class, int.class, float.class});
   public static h eqK = new h("net.minecraftforge.client.event.GuiScreenEvent$DrawScreenEvent$Post");
   public static i eqL = new i(eqK, new Class[]{bp.class, int.class, int.class, float.class});
   public static h eqM = new h("net.minecraftforge.client.event.EntityViewRenderEvent$CameraSetup");
   public static i eqN = new i(eqM, new Class[]{EntityRenderer.class, Entity.class, Block.class, double.class, float.class, float.class, float.class});
   public static j eqO = new j(eqM, "yaw");
   public static j eqP = new j(eqM, "pitch");
   public static j eqQ = new j(eqM, "roll");
   public static h eqR = new h("net.minecraftforge.client.event.EntityViewRenderEvent$FogColors");
   public static i eqS = new i(eqR, new Class[]{EntityRenderer.class, Entity.class, Block.class, double.class, float.class, float.class, float.class});
   public static j eqT = new j(eqR, "red");
   public static j eqU = new j(eqR, "green");
   public static j eqV = new j(eqR, "blue");
   public static h eqW = new h("net.minecraftforge.fml.common.eventhandler.Event");
   public static m eqX = new m(eqW, "isCanceled");
   public static h eqY = new h("net.minecraftforge.fml.common.eventhandler.EventBus");
   public static m eqZ = new m(eqY, "post");
   public static h era = new h("net.minecraftforge.fml.common.eventhandler.Event$Result");
   public static j erb = new j(era, "DENY");
   public static j erc = new j(era, "ALLOW");
   public static j erd = new j(era, "DEFAULT");
   public static h ere = new h("net.minecraftforge.common.property.ExtendedBlockState");
   public static i erf = new i(ere, new Class[]{Block.class, IProperty[].class, net.minecraftforge.common.property.a[].class});
   public static h erg = new h("net.minecraftforge.fml.client.FMLClientHandler");
   public static m erh = new m(erg, "instance");
   public static m eri = new m(erg, "handleLoadingScreen");
   public static m erj = new m(erg, "isLoading");
   public static m erk = new m(erg, "trackBrokenTexture");
   public static m erl = new m(erg, "trackMissingTexture");
   public static h erm = new h("net.minecraftforge.fml.common.FMLCommonHandler");
   public static m ern = new m(erm, "callFuture");
   public static m ero = new m(erm, "enhanceCrashReport");
   public static m erp = new m(erm, "getBrandings");
   public static m erq = new m(erm, "handleServerAboutToStart");
   public static m err = new m(erm, "handleServerStarting");
   public static m ers = new m(erm, "instance");
   public static h ert = new h(net.minecraft.world.biome.j.class);
   public static m eru = new m(ert, "getWaterColorMultiplier");
   public static h erv = new h(Block.class);
   public static m erw = new m(erv, "addDestroyEffects");
   public static m erx = new m(erv, "addHitEffects");
   public static m ery = new m(erv, "canCreatureSpawn");
   public static m erz = new m(erv, "canRenderInLayer", new Class[]{av.class});
   public static m erA = new m(erv, "doesSideBlockRendering");
   public static m erB = new m(erv, "getBedDirection");
   public static m erC = new m(erv, "getExtendedState");
   public static m erD = new m(erv, "getLightOpacity", new Class[]{net.minecraft.world.l.class, net.minecraft.util.b.class});
   public static m erE = new m(erv, "getLightValue", new Class[]{net.minecraft.world.l.class, net.minecraft.util.b.class});
   public static m erF = new m(erv, "hasTileEntity", new Class[]{IBlockState.class});
   public static m erG = new m(erv, "isAir");
   public static m erH = new m(erv, "isBed");
   public static m erI = new m(erv, "isBedFoot");
   public static m erJ = new m(erv, "isSideSolid");
   public static h erK = new h(net.minecraft.world.a.class);
   public static m erL = new m(erK, "isSideSolid");
   public static h erM = new h(Entity.class);
   public static m erN = new m(erM, "canRiderInteract");
   public static j erO = new j(erM, "captureDrops");
   public static j erP = new j(erM, "capturedDrops");
   public static m erQ = new m(erM, "shouldRenderInPass");
   public static m erR = new m(erM, "shouldRiderSit");
   public static h erS = new h("net.minecraftforge.event.ForgeEventFactory");
   public static m erT = new m(erS, "canEntityDespawn");
   public static m erU = new m(erS, "canEntitySpawn");
   public static m erV = new m(erS, "doSpecialSpawn", new Class[]{p.class, World.class, float.class, float.class, float.class});
   public static m erW = new m(erS, "getMaxSpawnPackSize");
   public static m erX = new m(erS, "renderBlockOverlay");
   public static m erY = new m(erS, "renderFireOverlay");
   public static m erZ = new m(erS, "renderWaterOverlay");
   public static h esa = new h("net.minecraftforge.common.ForgeHooks");
   public static m esb = new m(esa, "onLivingAttack");
   public static m esc = new m(esa, "onLivingDeath");
   public static m esd = new m(esa, "onLivingDrops");
   public static m ese = new m(esa, "onLivingFall");
   public static m esf = new m(esa, "onLivingHurt");
   public static m esg = new m(esa, "onLivingJump");
   public static m esh = new m(esa, "onLivingSetAttackTarget");
   public static m esi = new m(esa, "onLivingUpdate");
   public static h esj = new h("net.minecraftforge.client.ForgeHooksClient");
   public static m esk = new m(esj, "applyTransform", new Class[]{Matrix4f.class, Optional.class});
   public static m esl = new m(esj, "dispatchRenderLast");
   public static m esm = new m(esj, "drawScreen");
   public static m esn = new m(esj, "fillNormal");
   public static m eso = new m(esj, "handleCameraTransforms");
   public static m esp = new m(esj, "getArmorModel");
   public static m esq = new m(esj, "getArmorTexture");
   public static m esr = new m(esj, "getFogDensity");
   public static m ess = new m(esj, "getFOVModifier");
   public static m est = new m(esj, "getMatrix", new Class[]{ModelRotation.class});
   public static m esu = new m(esj, "getOffsetFOV");
   public static m esv = new m(esj, "loadEntityShader");
   public static m esw = new m(esj, "onDrawBlockHighlight");
   public static m esx = new m(esj, "onFogRender");
   public static m esy = new m(esj, "onTextureStitchedPre");
   public static m esz = new m(esj, "onTextureStitchedPost");
   public static m esA = new m(esj, "orientBedCamera");
   public static m esB = new m(esj, "putQuadColor");
   public static m esC = new m(esj, "renderFirstPersonHand");
   public static m esD = new m(esj, "renderMainMenu");
   public static m esE = new m(esj, "setRenderLayer");
   public static m esF = new m(esj, "setRenderPass");
   public static m esG = new m(esj, "transform");
   public static h esH = new h(Item.class);
   public static j esI = new j(esH, "delegate");
   public static m esJ = new m(esH, "getDurabilityForDisplay");
   public static m esK = new m(esH, "getModel");
   public static m esL = new m(esH, "onEntitySwing");
   public static m esM = new m(esH, "shouldCauseReequipAnimation");
   public static m esN = new m(esH, "showDurabilityBar");
   public static h esO = new h("net.minecraftforge.common.ForgeModContainer");
   public static j esP = new j(esO, "forgeLightPipelineEnabled");
   public static h esQ = new h(net.minecraft.potion.d.class);
   public static m esR = new m(esQ, "isCurativeItem");
   public static h esS = new h(net.minecraft.tileentity.d.class);
   public static m esT = new m(esS, "canRenderBreaking");
   public static m esU = new m(esS, "getRenderBoundingBox");
   public static m esV = new m(esS, "hasFastRenderer");
   public static m esW = new m(esS, "shouldRenderInPass");
   public static h esX = new h(VertexFormatElement$EnumUsage.class);
   public static m esY = new m(esX, "preDraw");
   public static m esZ = new m(esX, "postDraw");
   public static h eta = new h(World.class);
   public static m etb = new m(eta, "countEntities", new Class[]{aa.class, boolean.class});
   public static m etc = new m(eta, "getPerWorldStorage");
   public static h etd = new h(ac.class);
   public static m ete = new m(etd, "getCloudRenderer");
   public static m etf = new m(etd, "getSkyRenderer");
   public static m etg = new m(etd, "getWeatherRenderer");
   public static m eth = new m(etd, "getSaveFolder");
   public static h eti = new h("net.minecraftforge.fml.client.GuiModList");
   public static i etj = new i(eti, new Class[]{bp.class});
   public static h etk = new h("net.minecraftforge.client.model.IColoredBakedQuad");
   public static h etl = new h("net.minecraftforge.common.property.IExtendedBlockState");
   public static m etm = new m(etl, "getClean");
   public static h etn = new h("net.minecraftforge.client.model.IModel");
   public static m eto = new m(etn, "getTextures");
   public static h etp = new h("net.minecraftforge.client.IRenderHandler");
   public static m etq = new m(etp, "render");
   public static h etr = new h("net.minecraftforge.client.ItemModelMesherForge");
   public static i ets = new i(etr, new Class[]{ModelManager.class});
   public static h ett = new h("net.minecraft.launchwrapper.Launch");
   public static j etu = new j(ett, "blackboard");
   public static h etv = new h("net.minecraftforge.client.model.pipeline.LightUtil");
   public static j etw = new j(etv, "itemConsumer");
   public static m etx = new m(etv, "putBakedQuad");
   public static m ety = new m(etv, "renderQuadColor");
   public static j etz = new j(etv, "tessellator");
   public static h etA = new h("net.minecraftforge.fml.common.Loader");
   public static m etB = new m(etA, "getActiveModList");
   public static m etC = new m(etA, "instance");
   public static h etD = new h("net.minecraftforge.common.MinecraftForge");
   public static j etE = new j(etD, "EVENT_BUS");
   public static h etF = new h("net.minecraftforge.client.MinecraftForgeClient");
   public static m etG = new m(etF, "getRenderPass");
   public static m etH = new m(etF, "onRebuildChunk");
   public static h etI = new h("net.minecraftforge.fml.common.ModContainer");
   public static m etJ = new m(etI, "getModId");
   public static h etK = new h("net.minecraftforge.client.model.ModelLoader");
   public static j etL = new j(etK, "stateModels");
   public static m etM = new m(etK, "onRegisterItems");
   public static m etN = new m(etK, "getInventoryVariant");
   public static j etO = new j(etK, "textures", true);
   public static h etP = new h("net.minecraftforge.client.model.ModelLoader$VanillaLoader", true);
   public static j etQ = new j(etP, "instance", true);
   public static m etR = new m(etP, "loadModel", null, true);
   public static h etS = new h("net.minecraftforge.client.event.RenderBlockOverlayEvent$OverlayType");
   public static j etT = new j(etS, "BLOCK");
   public static h etU = new h("net.minecraftforge.fml.client.registry.RenderingRegistry");
   public static m etV = new m(etU, "loadEntityRenderers", new Class[]{RenderManager.class, Map.class});
   public static h etW = new h("net.minecraftforge.client.event.RenderItemInFrameEvent");
   public static i etX = new i(etW, new Class[]{net.minecraft.entity.item.j.class, RenderItemFrame.class});
   public static h etY = new h("net.minecraftforge.client.event.RenderLivingEvent$Pre");
   public static i etZ = new i(etY, new Class[]{EntityLivingBase.class, RendererLivingEntity.class, double.class, double.class, double.class});
   public static h eua = new h("net.minecraftforge.client.event.RenderLivingEvent$Post");
   public static i eub = new i(eua, new Class[]{EntityLivingBase.class, RendererLivingEntity.class, double.class, double.class, double.class});
   public static h euc = new h("net.minecraftforge.client.event.RenderLivingEvent$Specials$Pre");
   public static i eud = new i(euc, new Class[]{EntityLivingBase.class, RendererLivingEntity.class, double.class, double.class, double.class});
   public static h eue = new h("net.minecraftforge.client.event.RenderLivingEvent$Specials$Post");
   public static i euf = new i(eue, new Class[]{EntityLivingBase.class, RendererLivingEntity.class, double.class, double.class, double.class});
   public static h eug = new h("net.minecraftforge.fml.client.SplashProgress");
   public static h euh = new h("net.minecraftforge.event.world.WorldEvent$Load");
   public static i eui = new i(euh, new Class[]{World.class});
   private static final boolean euj = iw("*** Reflector Vanilla ***");
   public static h euk = new h(net.minecraft.client.multiplayer.a.class);
   public static j eul = new j(euk, bq.class);
   public static h eum = new h(z.class);
   public static j eun = new j(
      new e(z.class, new Class[0], int.class, new Class[]{int.class, boolean.class, boolean.class, ad.class}, "EntityVillager.careerId")
   );
   public static j euo = new j(
      new e(z.class, new Class[]{int.class}, int.class, new Class[]{boolean.class, boolean.class, ad.class}, "EntityVillager.careerLevel")
   );
   public static h eup = new h(net.minecraft.client.gui.inventory.b.class);
   public static j euq = new j(eup, ab.class);
   public static h eur = new h(net.minecraft.client.gui.inventory.g.class);
   public static j eus = new j(eur, ab.class);
   public static h eut = new h(net.minecraft.client.gui.inventory.h.class);
   public static j euu = new j(eut, ab.class, 1);
   public static h euv = new h(s.class);
   public static j euw = new j(euv, net.minecraft.world.p.class);
   public static h eux = new h(net.minecraft.client.gui.inventory.p.class);
   public static j euy = new j(eux, ab.class);
   public static h euz = new h(y.class);
   public static j euA = new j(euz, ab.class, 1);
   public static h euB = new h(am.class);
   public static j euC = new j(euB, String.class);
   public static h euD = new h(net.minecraft.client.d.class);
   public static j euE = new j(euD, DefaultResourcePack.class);
   public static h euF = new h(v.class);
   public static j euG = new j(euF, ag.class);
   public static h euH = new h(net.minecraft.client.model.e.class);
   public static k euI = new k(euH, ag.class, 6);
   public static h euJ = new h(net.minecraft.client.model.g.class);
   public static j euK = new j(euJ, ag.class);
   public static j euL = new j(euJ, ag[].class);
   public static h euM = new h(ModelBlock.class);
   public static j euN = new j(euM, ResourceLocation.class);
   public static j euO = new j(euM, Map.class);
   public static h euP = new h(o.class);
   public static k euQ = new k(euP, ag.class, 12);
   public static h euR = new h(net.minecraft.client.model.p.class);
   public static k euS = new k(euR, ag.class, 3);
   public static h euT = new h(RenderEnderCrystal.class);
   public static j euU = new j(euT, net.minecraft.client.model.d.class, 0);
   public static h euV = new h(q.class);
   public static j euW = new j(euV, ag[].class);
   public static h euX = new h(net.minecraft.client.model.s.class);
   public static j euY = new j(euX, ag.class);
   public static j euZ = new j(euX, ag[].class);
   public static h eva = new h(t.class);
   public static j evb = new j(eva, ag.class, 0);
   public static j evc = new j(eva, ag.class, 1);
   public static j evd = new j(eva, ag[].class, 0);
   public static j eve = new j(eva, ag[].class, 1);
   public static h evf = new h(u.class);
   public static k evg = new k(evf, ag.class, 39);
   public static h evh = new h(RenderLeashKnot.class);
   public static j evi = new j(evh, net.minecraft.client.model.y.class);
   public static h evj = new h(net.minecraft.client.model.z.class);
   public static j evk = new j(evj, ag.class);
   public static j evl = new j(evj, ag[].class);
   public static h evm = new h(net.minecraft.client.model.ab.class);
   public static k evn = new k(evm, ag.class, 8);
   public static h evo = new h(af.class);
   public static k evp = new k(evo, ag.class, 12);
   public static h evq = new h(ak.class);
   public static j evr = new j(evq, ag[].class, 0);
   public static j evs = new j(evq, ag[].class, 1);
   public static h evt = new h(an.class);
   public static k evu = new k(evt, ag.class, 4);
   public static h evv = new h(aq.class);
   public static j evw = new j(evv, ag.class);
   public static j evx = new j(evv, ag[].class);
   public static h evy = new h(as.class);
   public static j evz = new j(evy, ag.class, 0);
   public static j evA = new j(evy, ag.class, 1);
   public static h evB = new h(at.class);
   public static j evC = new j(evB, ag[].class, 0);
   public static j evD = new j(evB, ag[].class, 1);
   public static h evE = new h(au.class);
   public static j evF = new j(evE, ag.class, 6);
   public static j evG = new j(evE, ag.class, 7);
   public static h evH = new h("optifine.OptiFineClassTransformer");
   public static j evI = new j(evH, "instance");
   public static m evJ = new m(evH, "getOptiFineResource");
   public static h evK = new h(RenderBoat.class);
   public static j evL = new j(evK, net.minecraft.client.model.d.class);
   public static h evM = new h(RenderMinecart.class);
   public static j evN = new j(evM, net.minecraft.client.model.d.class);
   public static h evO = new h(RenderWitherSkull.class);
   public static j evP = new j(evO, net.minecraft.client.model.am.class);
   public static h evQ = new h(TileEntityBannerRenderer.class);
   public static j evR = new j(evQ, net.minecraft.client.model.c.class);
   public static h evS = new h(net.minecraft.tileentity.j.class);
   public static j evT = new j(evS, String.class);
   public static h evU = new h(net.minecraft.tileentity.l.class);
   public static j evV = new j(evU, String.class);
   public static h evW = new h(TileEntityChestRenderer.class);
   public static j evX = new j(evW, net.minecraft.client.model.k.class, 0);
   public static j evY = new j(evW, net.minecraft.client.model.k.class, 1);
   public static h evZ = new h(net.minecraft.tileentity.u.class);
   public static j ewa = new j(evZ, String.class);
   public static h ewb = new h(TileEntityEnchantmentTableRenderer.class);
   public static j ewc = new j(ewb, net.minecraft.client.model.i.class);
   public static h ewd = new h(TileEntityEnderChestRenderer.class);
   public static j ewe = new j(ewd, net.minecraft.client.model.k.class);
   public static h ewf = new h(net.minecraft.tileentity.y.class);
   public static j ewg = new j(ewf, String.class);
   public static h ewh = new h(TileEntitySignRenderer.class);
   public static j ewi = new j(ewh, aj.class);
   public static h ewj = new h(TileEntitySkullRenderer.class);
   public static j ewk = new j(ewj, net.minecraft.client.model.am.class, 0);
   public static j ewl = new j(ewj, net.minecraft.client.model.am.class, 1);

   public static void a(m var0, Object... var1) {
      try {
         Method var2 = var0.aEu();
         if (var2 == null) {
            return;
         }

         var2.invoke(null, var1);
      } catch (Throwable var3) {
         a(var3, null, var0, var1);
      }
   }

   public static boolean b(m var0, Object... var1) {
      try {
         Method var2 = var0.aEu();
         if (var2 == null) {
            return false;
         } else {
            Boolean var3 = (Boolean)var2.invoke(null, var1);
            return var3;
         }
      } catch (Throwable var4) {
         a(var4, null, var0, var1);
         return false;
      }
   }

   public static int c(m var0, Object... var1) {
      try {
         Method var2 = var0.aEu();
         if (var2 == null) {
            return 0;
         } else {
            Integer var3 = (Integer)var2.invoke(null, var1);
            return var3;
         }
      } catch (Throwable var4) {
         a(var4, null, var0, var1);
         return 0;
      }
   }

   public static float d(m var0, Object... var1) {
      try {
         Method var2 = var0.aEu();
         if (var2 == null) {
            return 0.0F;
         } else {
            Float var3 = (Float)var2.invoke(null, var1);
            return var3;
         }
      } catch (Throwable var4) {
         a(var4, null, var0, var1);
         return 0.0F;
      }
   }

   public static double e(m var0, Object... var1) {
      try {
         Method var2 = var0.aEu();
         if (var2 == null) {
            return 0.0;
         } else {
            Double var3 = (Double)var2.invoke(null, var1);
            return var3;
         }
      } catch (Throwable var4) {
         a(var4, null, var0, var1);
         return 0.0;
      }
   }

   public static String f(m var0, Object... var1) {
      try {
         Method var2 = var0.aEu();
         return var2 == null ? null : (String)var2.invoke(null, var1);
      } catch (Throwable var4) {
         a(var4, null, var0, var1);
         return null;
      }
   }

   public static Object g(m var0, Object... var1) {
      try {
         Method var2 = var0.aEu();
         return var2 == null ? null : var2.invoke(null, var1);
      } catch (Throwable var4) {
         a(var4, null, var0, var1);
         return null;
      }
   }

   public static void a(Object var0, m var1, Object... var2) {
      try {
         if (var0 == null) {
            return;
         }

         Method var3 = var1.aEu();
         if (var3 == null) {
            return;
         }

         var3.invoke(var0, var2);
      } catch (Throwable var4) {
         a(var4, var0, var1, var2);
      }
   }

   public static boolean b(Object var0, m var1, Object... var2) {
      try {
         Method var3 = var1.aEu();
         if (var3 == null) {
            return false;
         } else {
            Boolean var4 = (Boolean)var3.invoke(var0, var2);
            return var4;
         }
      } catch (Throwable var5) {
         a(var5, var0, var1, var2);
         return false;
      }
   }

   public static int c(Object var0, m var1, Object... var2) {
      try {
         Method var3 = var1.aEu();
         if (var3 == null) {
            return 0;
         } else {
            Integer var4 = (Integer)var3.invoke(var0, var2);
            return var4;
         }
      } catch (Throwable var5) {
         a(var5, var0, var1, var2);
         return 0;
      }
   }

   public static float d(Object var0, m var1, Object... var2) {
      try {
         Method var3 = var1.aEu();
         if (var3 == null) {
            return 0.0F;
         } else {
            Float var4 = (Float)var3.invoke(var0, var2);
            return var4;
         }
      } catch (Throwable var5) {
         a(var5, var0, var1, var2);
         return 0.0F;
      }
   }

   public static double e(Object var0, m var1, Object... var2) {
      try {
         Method var3 = var1.aEu();
         if (var3 == null) {
            return 0.0;
         } else {
            Double var4 = (Double)var3.invoke(var0, var2);
            return var4;
         }
      } catch (Throwable var5) {
         a(var5, var0, var1, var2);
         return 0.0;
      }
   }

   public static String f(Object var0, m var1, Object... var2) {
      try {
         Method var3 = var1.aEu();
         return var3 == null ? null : (String)var3.invoke(var0, var2);
      } catch (Throwable var5) {
         a(var5, var0, var1, var2);
         return null;
      }
   }

   public static Object g(Object var0, m var1, Object... var2) {
      try {
         Method var3 = var1.aEu();
         return var3 == null ? null : var3.invoke(var0, var2);
      } catch (Throwable var5) {
         a(var5, var0, var1, var2);
         return null;
      }
   }

   public static Object a(j var0) {
      return a(null, var0);
   }

   public static Object a(Object var0, j var1) {
      try {
         Field var2 = var1.aEq();
         return var2 == null ? null : var2.get(var0);
      } catch (Throwable var4) {
         var4.printStackTrace();
         return null;
      }
   }

   public static boolean a(j var0, boolean var1) {
      try {
         Field var2 = var0.aEq();
         return var2 == null ? var1 : var2.getBoolean(null);
      } catch (Throwable var4) {
         var4.printStackTrace();
         return var1;
      }
   }

   public static boolean a(Object var0, j var1, boolean var2) {
      try {
         Field var3 = var1.aEq();
         return var3 == null ? var2 : var3.getBoolean(var0);
      } catch (Throwable var5) {
         var5.printStackTrace();
         return var2;
      }
   }

   public static Object a(k var0, int var1) {
      j var2 = var0.jA(var1);
      return var2 == null ? null : a(var2);
   }

   public static Object a(Object var0, k var1, int var2) {
      j var3 = var1.jA(var2);
      return var3 == null ? null : a(var0, var3);
   }

   public static float a(Object var0, j var1, float var2) {
      try {
         Field var3 = var1.aEq();
         return var3 == null ? var2 : var3.getFloat(var0);
      } catch (Throwable var5) {
         var5.printStackTrace();
         return var2;
      }
   }

   public static int a(Object var0, j var1, int var2) {
      try {
         Field var3 = var1.aEq();
         return var3 == null ? var2 : var3.getInt(var0);
      } catch (Throwable var5) {
         var5.printStackTrace();
         return var2;
      }
   }

   public static long a(Object var0, j var1, long var2) {
      try {
         Field var4 = var1.aEq();
         return var4 == null ? var2 : var4.getLong(var0);
      } catch (Throwable var7) {
         var7.printStackTrace();
         return var2;
      }
   }

   public static boolean a(j var0, Object var1) {
      return a(null, var0, var1);
   }

   public static boolean a(Object var0, j var1, Object var2) {
      try {
         Field var3 = var1.aEq();
         if (var3 == null) {
            return false;
         } else {
            var3.set(var0, var2);
            return true;
         }
      } catch (Throwable var4) {
         var4.printStackTrace();
         return false;
      }
   }

   public static boolean a(j var0, int var1) {
      return b(null, var0, var1);
   }

   public static boolean b(Object var0, j var1, int var2) {
      try {
         Field var3 = var1.aEq();
         if (var3 == null) {
            return false;
         } else {
            var3.setInt(var0, var2);
            return true;
         }
      } catch (Throwable var4) {
         var4.printStackTrace();
         return false;
      }
   }

   public static boolean a(i var0, Object... var1) {
      Object var2 = b(var0, var1);
      return var2 != null && E(var2);
   }

   public static boolean E(Object var0) {
      if (var0 == null) {
         return false;
      } else {
         Object var1 = a(etE);
         if (var1 == null) {
            return false;
         } else {
            return !(g(var1, eqZ, var0) instanceof Boolean var3) ? false : var3;
         }
      }
   }

   public static Object b(i var0, Object... var1) {
      Constructor var2 = var0.aEo();
      if (var2 == null) {
         return null;
      } else {
         try {
            return var2.newInstance(var1);
         } catch (Throwable var4) {
            a(var4, var0, var1);
            return null;
         }
      }
   }

   public static boolean a(Class[] var0, Class[] var1) {
      if (var0.length != var1.length) {
         return false;
      } else {
         for (int var2 = 0; var2 < var1.length; var2++) {
            Class var3 = var0[var2];
            Class var4 = var1[var2];
            if (var3 != var4) {
               return false;
            }
         }

         return true;
      }
   }

   private static void a(boolean var0, String var1, m var2, Object[] var3, Object var4) {
      String var5 = var2.aEu().getDeclaringClass().getName();
      String var6 = var2.aEu().getName();
      String var7 = "";
      if (var0) {
         var7 = " static";
      }

      net.minecraft.src.a.fQ(var1 + var7 + " " + var5 + "." + var6 + "(" + net.minecraft.src.a.c(var3) + ") => " + var4);
   }

   private static void a(boolean var0, String var1, m var2, Object[] var3) {
      String var4 = var2.aEu().getDeclaringClass().getName();
      String var5 = var2.aEu().getName();
      String var6 = "";
      if (var0) {
         var6 = " static";
      }

      net.minecraft.src.a.fQ(var1 + var6 + " " + var4 + "." + var5 + "(" + net.minecraft.src.a.c(var3) + ")");
   }

   private static void a(boolean var0, String var1, j var2, Object var3) {
      String var4 = var2.aEq().getDeclaringClass().getName();
      String var5 = var2.aEq().getName();
      String var6 = "";
      if (var0) {
         var6 = " static";
      }

      net.minecraft.src.a.fQ(var1 + var6 + " " + var4 + "." + var5 + " => " + var3);
   }

   private static void a(Throwable var0, Object var1, m var2, Object[] var3) {
      if (var0 instanceof InvocationTargetException) {
         if (var0.getCause() instanceof RuntimeException var5) {
            throw var5;
         }

         var0.printStackTrace();
      } else {
         if (var0 instanceof IllegalArgumentException) {
            net.minecraft.src.a.warn("*** IllegalArgumentException ***");
            net.minecraft.src.a.warn("Method: " + var2.aEu());
            net.minecraft.src.a.warn("Object: " + var1);
            net.minecraft.src.a.warn("Parameter classes: " + net.minecraft.src.a.c(e(var3)));
            net.minecraft.src.a.warn("Parameters: " + net.minecraft.src.a.c(var3));
         }

         net.minecraft.src.a.warn("*** Exception outside of method ***");
         net.minecraft.src.a.warn("Method deactivated: " + var2.aEu());
         var2.aEp();
         var0.printStackTrace();
      }
   }

   private static void a(Throwable var0, i var1, Object[] var2) {
      if (var0 instanceof InvocationTargetException) {
         var0.printStackTrace();
      } else {
         if (var0 instanceof IllegalArgumentException) {
            net.minecraft.src.a.warn("*** IllegalArgumentException ***");
            net.minecraft.src.a.warn("Constructor: " + var1.aEo());
            net.minecraft.src.a.warn("Parameter classes: " + net.minecraft.src.a.c(e(var2)));
            net.minecraft.src.a.warn("Parameters: " + net.minecraft.src.a.c(var2));
         }

         net.minecraft.src.a.warn("*** Exception outside of constructor ***");
         net.minecraft.src.a.warn("Constructor deactivated: " + var1.aEo());
         var1.aEp();
         var0.printStackTrace();
      }
   }

   private static Object[] e(Object[] var0) {
      if (var0 == null) {
         return new Class[0];
      } else {
         Class[] var1 = new Class[var0.length];

         for (int var2 = 0; var2 < var1.length; var2++) {
            Object var3 = var0[var2];
            if (var3 != null) {
               var1[var2] = var3.getClass();
            }
         }

         return var1;
      }
   }

   private static j[] a(h var0, Class var1, int var2) {
      j[] var3 = new j[var2];

      for (int var4 = 0; var4 < var3.length; var4++) {
         var3[var4] = new j(var0, var1, var4);
      }

      return var3;
   }

   private static boolean iw(String var0) {
      net.minecraft.src.a.fQ(var0);
      return true;
   }
}
