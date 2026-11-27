package hackclient.rise;

import net.minecraft.util.AxisAlignedBB;

public final class AntiVoid_RewoundJumpMode extends aks<AntiVoidModule> {
   private final NumberValue akK = new NumberValue("Distance", this, 5, 0, 10, 1);
   private final BooleanValue akL = new BooleanValue("Jump To Last Ground", this, false);
   private final NumberValue akM = new NumberValue("Motion", this, 1, 0.1, 5, 0.1, this.akL::xq);
   private static final double akN = 0.25;
   private boolean akO;
   @EventLink
   public final dk<ej> akP = var1x -> {
      double var2x = aHu.bki.aI - aHu.bki.gX;
      if (aHu.bki.aO || var2x <= this.akK.xq().doubleValue() || !this.lg()) {
         this.akO = false;
      } else if (!this.akO) {
         ahu.m(new net.minecraft.network.play.client.e(true));
         aHu.bki.ug = this.akL.xq() ? t(var2x + 0.25) : this.akM.xq().doubleValue();
         this.akO = true;
      }
   };

   public AntiVoid_RewoundJumpMode(String var1, AntiVoidModule var2) {
      super(var1, var2);
   }

   @Override
   public void onEnable() {
      this.akO = false;
   }

   private boolean lg() {
      AxisAlignedBB var1 = aHu.bki.Ve();
      if (var1.dwY <= 0.0) {
         return true;
      } else {
         AxisAlignedBB var2 = new AxisAlignedBB(var1.dwX + 0.001, 0.0, var1.dwZ + 0.001, var1.dxa - 0.001, var1.dwY - 0.001, var1.dxc - 0.001);
         return aHu.bkd.a(aHu.bki, var2).isEmpty();
      }
   }

   private static double t(double var0) {
      double var2 = 0.0;
      double var4 = 10.0;

      for (int var6 = 0; var6 < 40; var6++) {
         double var7 = (var2 + var4) / 2.0;
         if (u(var7) >= var0) {
            var4 = var7;
         } else {
            var2 = var7;
         }
      }

      return var4;
   }

   private static double u(double var0) {
      double var2 = 0.0;

      while (var0 > 0.0) {
         var2 += var0;
         var0 = ait.predictedMotion(var0);
      }

      return var2;
   }
}
