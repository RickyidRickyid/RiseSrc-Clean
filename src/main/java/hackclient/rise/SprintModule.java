package hackclient.rise;

import java.util.UUID;
import net.minecraft.network.play.server.ah;
import net.minecraft.network.play.server.ai;

@gm(
   aliases = {"module.movement.sprint.name"},
   description = "module.movement.sprint.description",
   category = Category.MOVEMENT
)
public class SprintModule extends gj {
   private float jp;
   private float jq;
   public static int Em;
   private boolean dk;
   private boolean En;
   private net.minecraft.util.b Eo;
   private int Ep;
   public static boolean Eq;
   public static boolean Er;
   private final BooleanValue Es = new BooleanValue("Legit", this, true);
   private final BooleanValue Et = new BooleanValue("Watchdog Prediction", this, false);
   @EventLink(
      cH = 2
   )
   public final dk<Event_ep> Eu = var1 -> {
      if (!this.Et.xq() || aHu.aLB.ckO.RQ() || Em < 12 && KillAuraModule.nS || aiy.ws() == -1 || this.e(InventoryManagerModule.class).kH() && Em < 12) {
         aHu.aLB.ckQ.az(true);
         Em = 0;
         Eq = false;
      }

      if (aHu.bki.cuV == 2 && !KillAuraModule.nS && this.Et.xq()) {
         aHu.aLB.ckQ.az(false);
      }

      if (!this.Es.xq() && !this.Et.xq()) {
         aHu.bki.bob = ait.isMoving();
         ait.preventDiagonalSpeed();
         aHu.bki.setSprinting(!this.Es.xq() && ait.isMoving() && !aHu.bki.cvm && !aHu.bki.isSneaking() && !aHu.bki.isUsingItem());
      }

      if (this.Et.xq()) {
         if (Em < 12 && aHu.bki.cuV > 3 && aHu.bki.cyp > 0.0F && !KillAuraModule.nS && aiy.ws() != -1 && !this.e(InventoryManagerModule.class).kH()) {
            aHu.bki.cLn.cMU = aiy.ws();
            Em++;
            if (Em > 1) {
               aHu.aLB.ckS.az(true);
            }
         } else if (!aHu.aLB.ckO.RQ() && aHu.bki.cyp > 0.0F && !KillAuraModule.nS) {
            aHu.aLB.ckS.az(false);
         }
      }
   };
   @EventLink
   dk<Event_ee> Ev = var0 -> {
      if (Em == 15) {
      }
   };
   @EventLink
   dk<Event_eo> Ew = var0 -> {
   };
   @EventLink
   dk<ej> Ex = var0 -> {
   };
   @EventLink
   public final dk<Event_fi> Ey = var0 -> {
      if (var0.ds() instanceof ah var1 && var1.getEntityId() == aHu.bki.getEntityId()) {
         for (ai var3 : var1.ahN()) {
            for (net.minecraft.entity.ai.attributes.a var5 : var3.ahQ()) {
               if (!var5.Ya().equals(UUID.fromString("662A6B8D-DA3E-4C1C-8813-96EA6097278D")) && !aHu.bki.isSprinting()) {
                  Em = Em;
               }
            }
         }
      }
   };
   @EventLink
   dk<Event_ea> yt = var1 -> {
      this.jp = var1.getForward();
      this.jq = var1.getStrafe();
   };
   @EventLink
   dk<Event_ek> dq = var0 -> {
      if (aHu.bki != null && aHu.bkd != null) {
         if (aHu.bki.cuV <= 1) {
         }
      }
   };

   @Override
   public void onEnable() {
      ChatUtil.b("don't start on an edge when enabling");
      Eq = false;
      Er = false;
      this.En = true;
      Em = 0;
   }

   @Override
   public void onDisable() {
      aHu.bki.setSprinting(aHu.aLB.ckQ.RQ());
      aHu.bki.bob = false;
      Eq = false;
      Em = 0;
      Er = false;
      this.En = true;
      aHu.aLB.ckS.az(false);
   }
}
