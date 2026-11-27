package hackclient.rise;

import net.minecraft.block.Block;
import net.minecraft.block.BlockLeaves;
import net.minecraft.block.BlockSnow;
import net.minecraft.block.material.Material;

public final class Speed_MiniBloxMode extends aks<SpeedModule> {
   private final NumberValue RG = new NumberValue("Speed", this, 4, 1, 9.5, 0.1);
   private double xw;
   private boolean xx;
   private static final int RH = 500;
   private int xz;
   @EventLink
   public final dk<Event_el> RI = Event_dh::cF;
   @EventLink
   private final dk<Event_fe> RJ = var1x -> {
      if (aHu.bki.aUE - this.xz > 7) {
         ChatUtil.c("silently accepted");
         var1x.cF();
      }

      this.xw = this.getBaseMoveSpeed();
   };
   @EventLink
   public final dk<Event_ep> RK = var1x -> {
      ait.useDiagonalSpeed();
      if (aHu.bki.aO && ait.isMoving()) {
         aHu.bki.jump();
         aHu.bki.ug = 0.399;
      }

      if (this.xx && aHu.bki.abP > 0) {
         ait.strafe(this.getBaseMoveSpeed() * (double)this.RG.xq().floatValue());
      } else if (aHu.bki.abP > 0) {
         ait.strafe(this.getBaseMoveSpeed() * 1.24);
      }
   };
   @EventLink
   public final dk<Event_ek> RL = var0 -> bm.a(25000, true, false, false, false, false, false);
   @EventLink
   public final dk<ej> RM = var1x -> {
      if (this.xx && aHu.bki.aUE - this.xz >= 24) {
         this.xx = false;
      }

      double var2x = Math.toRadians((double)aHu.bki.pn);
      double var4 = Math.sin(var2x);
      double var6 = Math.cos(var2x);
      if (aHu.bki.cvm) {
         double var8 = aHu.bki.gW - var4 * 0.005;
         double var10000 = aHu.bki.gY + var6 * 0.005;
      } else if (aiv.we()) {
      }

      if (aHu.bki.aUE % 24 == 0) {
         ChatUtil.c("payload sent");
         net.minecraft.util.b var15 = this.s(500);
         if (var15 != null) {
            this.xx = true;
            this.xz = aHu.bki.aUE;
            double var9 = (double)(var15.xf() + 0);
            double var11 = (double)(var15.xg() + 0);
            double var13 = (double)(var15.xj() + 0);
            ahu.n(new net.minecraft.network.play.client.f(var9 + 0.5, var11, var13 + 0.5, aHu.bki.aO));
            ahu.n(new net.minecraft.network.play.client.f(aHu.bki.gW + aHu.bki.uf, aHu.bki.gX + aHu.bki.ug, aHu.bki.gY + aHu.bki.uh, aHu.bki.aO));
         } else {
            ahu.n(new net.minecraft.network.play.client.f(var4 * 9.5, aHu.bki.gX, var6 * 9.5, aHu.bki.aO));
         }
      }
   };

   public Speed_MiniBloxMode(String var1, SpeedModule var2) {
      super(var1, var2);
   }

   @Override
   public void onEnable() {
      net.minecraft.util.b var1 = this.s(500);
      if (var1 != null) {
         this.xx = true;
         this.xz = aHu.bki.aUE;
         double var2 = (double)(var1.xf() + 0);
         double var4 = (double)(var1.xg() + 0);
         double var6 = (double)(var1.xj() + 0);
         ahu.n(new net.minecraft.network.play.client.f(var2 + 0.5, var4, var6 + 0.5, aHu.bki.aO));
         ahu.n(new net.minecraft.network.play.client.f(aHu.bki.gW + aHu.bki.uf, aHu.bki.gX + aHu.bki.ug, aHu.bki.gY + aHu.bki.uh, aHu.bki.aO));
      }

      this.xw = 0.0;
   }

   @Override
   public void onDisable() {
      ait.stop();
   }

   private net.minecraft.util.b s(int var1) {
      double var2 = aHu.bki.gW;
      double var4 = aHu.bki.gX;
      double var6 = aHu.bki.gY;
      int var8 = net.minecraft.util.bt.aI(var4);
      double var9 = Double.MAX_VALUE;
      net.minecraft.util.b var11 = null;

      for (int var12 = -var1; var12 <= var1; var12++) {
         for (int var13 = -var1; var13 <= var1; var13++) {
            int var14 = net.minecraft.util.bt.aI(var2) + var12;
            int var15 = net.minecraft.util.bt.aI(var6) + var13;
            net.minecraft.util.b var16 = new net.minecraft.util.b(var14, var8, var15);
            Block var17 = aHu.bkd.L(var16).dg();
            Material var18 = var17.xO();
            if (var18.Ai() && var17.isFullBlock() && !(var17 instanceof BlockLeaves) && !(var17 instanceof BlockSnow)) {
               double var19 = aHu.bki.getDistance((double)var16.xf() + 0.5, (double)var16.xg(), (double)var16.xj() + 0.5);
               if (var19 < var9) {
                  var9 = var19;
                  var11 = var16;
               }
            }
         }
      }

      return var11;
   }

   private double getBaseMoveSpeed() {
      return this.m(0.2873);
   }

   private double m(double var1) {
      if (aHu.bki.a(net.minecraft.potion.a.djM)) {
         var1 *= 1.0 + 0.2 * (double)(aHu.bki.b(net.minecraft.potion.a.djM).ajR() + 1);
      }

      return var1;
   }
}
