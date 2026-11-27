package hackclient.rise;

import net.minecraft.block.BlockAir;
import net.minecraft.network.Packet;
import net.minecraft.util.AxisAlignedBB;

public class Phase_VulcanMode extends aks<PhaseModule> {
   private boolean yq = false;
   private boolean Mj = false;
   private boolean En = true;
   private int QK = 0;
   private int QL = 0;
   private int qJ = 0;
   private boolean QM = false;
   private boolean LN = true;
   private boolean GS = true;
   @EventLink
   public final dk<ej> QN = var1x -> {
      aHu.bki.aTt = 0.1F;
      if (this.QL > 25 && aiv.we()) {
         if (aHu.bki.ug > 0.0) {
         }

         aHu.bki.aO = false;
      }

      if (aiv.we()) {
         this.QL++;
      }

      if (this.LN && this.QL < 25) {
         cl.cn();
      } else if (this.GS) {
      }

      if (aiv.we() && !this.En && this.GS) {
         this.GS = false;
         ChatUtil.b("Phased");
      }

      if (aiv.we() && !this.En) {
      }
   };
   @EventLink
   public final dk<Event_et> QO = var1x -> {
      if (aiv.we()) {
         var1x.a(null);
         if (!(var1x.dg() instanceof BlockAir) && !aHu.aLB.ckP.RQ()) {
            double var2x = (double)var1x.dh().xf();
            double var4 = (double)var1x.dh().xg();
            double var6 = (double)var1x.dh().xj();
            if (var4 < aHu.bki.gX) {
               var1x.a(AxisAlignedBB.h(-15.0, -1.0, -15.0, 15.0, 1.0, 15.0).ag(var2x, var4, var6));
            }
         }
      } else if (!this.yq) {
         if (var1x.dg() instanceof BlockAir && !aHu.bki.isSneaking()) {
            double var8 = (double)var1x.dh().xf();
            double var9 = (double)var1x.dh().xg();
            double var10 = (double)var1x.dh().xj();
            if (var9 < aHu.bki.gX) {
               var1x.a(AxisAlignedBB.h(-15.0, -1.0, -15.0, 15.0, 1.0, 15.0).ag(var8, var9, var10));
            }
         }
      } else if (this.yq && !aiv.we()) {
         ChatUtil.b("Disabled due to not being in a block");
         this.e(PhaseModule.class).toggle();
      }
   };
   @EventLink
   public final dk<Event_ff> QP = var0 -> {
   };
   @EventLink
   public final dk<Event_ep> QQ = var1x -> {
      aiy.wr();
      if ((!aHu.aLB.ckO.RQ() || aHu.bki.cxN <= 0) && !aHu.aLB.ckP.RQ() && !aHu.aLB.ckO.RQ() && aiv.we() && this.QL > 25) {
      }

      if (aiv.we()) {
         if (aHu.bki.a(net.minecraft.potion.a.djM)) {
            var1x.setSpeed(0.0605 * (double)(1 + aHu.bki.b(net.minecraft.potion.a.djM).ajR()) + 0.306);
         } else {
            var1x.setSpeed(0.306);
         }
      }

      if (aHu.bki.aO && this.En && this.yq) {
         aHu.bki.jump();
         this.yq = false;
         this.En = false;
      }

      if (aHu.bki.aO && !this.yq && !this.En) {
         if (aHu.bki.aUE % 2 != 1 && aHu.bki.cyp == 0.0F) {
            ait.strafe(0.0);
            var1x.setForward(-1.0F);
         } else {
            var1x.setForward(1.0F);
         }
      }
   };
   @EventLink
   public final dk<Event_fi> QR = var1x -> {
      Packet var2x = var1x.ds();
      if (var2x instanceof net.minecraft.network.play.server.i) {
         this.yq = true;
         this.QK++;
      }

      if (this.QK > 4) {
         this.LN = false;
      } else {
         this.LN = true;
      }
   };
   @EventLink
   public final dk<Event_el> QS = var0 -> var0.cF();

   public Phase_VulcanMode(String var1, PhaseModule var2) {
      super(var1, var2);
   }

   @Override
   public void onEnable() {
      this.Mj = false;
      this.LN = true;
      this.GS = true;
      this.QL = 0;
      this.QK = 0;
      this.yq = false;
      this.En = true;
      if (aHu.bki.aO) {
         aHu.bki.setPosition(aHu.bki.gW, aHu.bki.gX - 1.0, aHu.bki.gY);
         ait.stop();
      } else {
         ChatUtil.b("You must me on the ground to do this");
         this.e(PhaseModule.class).toggle();
      }
   }

   @Override
   public void onDisable() {
      this.Mj = false;
   }
}
