package hackclient.rise;

import net.minecraft.block.Block;
import net.minecraft.block.BlockLeaves;
import net.minecraft.block.BlockSnow;
import net.minecraft.block.BlockWeb;
import net.minecraft.block.material.Material;
import net.minecraft.network.Packet;

public class Disabler_Mode_js extends aks<DisablerModule> {
   private final NumberValue xt = new NumberValue("Silent Ticks", this, 7, 1, 15, 1);
   private final NumberValue xu = new NumberValue("Teleport Delay", this, 20, 10, 25, 1);
   private final BooleanValue xv = new BooleanValue("Silent Accept Teleports", this, true);
   private double xw;
   private boolean xx;
   private static final int xy = 500;
   private int xz;
   @EventLink
   public final dk<Event_el> xA = Event_dh::cF;
   @EventLink
   private final dk<Event_fe> xB = var1x -> {
      if (aHu.bki.aUE - this.xz > this.xt.xq().intValue() && !aHu.bki.cLJ.cNb) {
         var1x.cF();
      }

      this.xw = this.getBaseMoveSpeed();
   };
   @EventLink
   public final dk<Event_ep> xC = var0 -> {
   };
   @EventLink
   public final dk<Event_ek> xD = var0 -> bm.a(1000, true, false, false, false, false, false);
   @EventLink
   public final dk<ej> xE = var1x -> {
      if (this.xx && aHu.bki.aUE - this.xz >= this.xu.xq().intValue()) {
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

      if (aHu.bki.cLJ.cNb) {
         this.xz = aHu.bki.aUE;
      }

      if (aHu.bki.aUE % this.xu.xq().intValue() == 0 && !aHu.bki.cLJ.cNb) {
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
   @EventLink
   public final dk<Event_fi> xF = var1x -> {
      Packet var2x = var1x.ds();
      if (var2x instanceof net.minecraft.network.play.server.i && aHu.bki.aUE - this.xz > 0 && !aHu.bki.cLJ.cNb && this.xv.xq()) {
         var1x.setCancelled(true);
         net.minecraft.network.play.server.i var3 = (net.minecraft.network.play.server.i)var2x;
         double var4 = var3.getX();
         double var6 = var3.getY();
         double var8 = var3.getZ();
         float var10 = var3.getYaw();
         float var11 = var3.getPitch();
         ahu.n(new net.minecraft.network.play.client.h(var4, var6, var8, var10, var11, aHu.bki.aO));
         ahu.n(new net.minecraft.network.play.client.h(var4, var6, var8, var10, var11, aHu.bki.aO));
      }
   };

   public Disabler_Mode_js(String var1, DisablerModule var2) {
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
            if (var18.Ai() && var17.isFullBlock() && !(var17 instanceof BlockLeaves) && !(var17 instanceof BlockSnow) && !(var17 instanceof BlockWeb)) {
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
