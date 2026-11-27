package hackclient.rise;

import net.minecraft.block.Block;
import net.minecraft.block.BlockLeaves;
import net.minecraft.block.BlockSnow;
import net.minecraft.block.material.Material;
import net.minecraft.network.Packet;
import net.minecraft.util.AxisAlignedBB;

public class Phase_Watchdog1171FullBlockMode extends aks<PhaseModule> {
   public final BooleanValue Ra = new BooleanValue("Smart Mode (if you want it to be always be toggled on)", this, false);
   public final BooleanValue Rb = new BooleanValue("Silent", this, false);
   private boolean QT;
   private final rip.vantage.commons.util.time.a Rc = new rip.vantage.commons.util.time.a();
   private boolean yq;
   private static final int Rd = 10;
   private static final double Re = Math.cos(Math.toRadians(130.0));
   @EventLink
   public final dk<Event_ek> Rf = var1x -> {
      AxisAlignedBB var2x = aHu.bki.Ve().af(0.05, 0.0, 0.05);
      boolean var3 = !aHu.bkd.a(aHu.bki, var2x).isEmpty();
      if ((
            (aHu.bki.cvm && this.Rb.xq() || aHu.bki.cvm && !this.Rb.xq())
                  && this.QT
                  && aHu.bki.cuV > 2
                  && !aHu.aLB.ckO.RQ()
                  && !this.e(ScaffoldModule.class).isEnabled()
                  && !(aHu.bkp instanceof net.minecraft.client.gui.inventory.i)
               || !this.Ra.xq() && var3 && this.QT
         )
         && !aiv.we()) {
         this.QT = false;
         net.minecraft.util.b var4 = this.u(10);
         if (var4 != null) {
            double var5 = (double)var4.xf() + 0.5;
            double var7 = (double)var4.xg();
            double var9 = (double)var4.xj() + 0.5;
            ahu.n(new net.minecraft.network.play.client.f(var5, var7, var9, aHu.bki.aO));
         } else {
            ahu.n(new net.minecraft.network.play.client.f(aHu.bki.gW + 0.5, aHu.bki.gX, aHu.bki.gY + 0.5, aHu.bki.aO));
         }
      }
   };
   @EventLink
   public final dk<Event_fi> Rg = var1x -> {
      Packet var2x = var1x.ds();
      if (var2x instanceof net.minecraft.network.play.server.i && !this.QT && (!this.Rb.xq() || aiv.we())) {
         net.minecraft.network.play.server.i var3 = (net.minecraft.network.play.server.i)var2x;
         var1x.cF();
         double var4 = var3.getX();
         double var6 = var3.getY();
         double var8 = var3.getZ();
         float var10 = var3.getYaw();
         float var11 = var3.getPitch();
         this.QT = true;
         ahu.n(new net.minecraft.network.play.client.h(var4, var6, var8, var10, var11, aHu.bki.aO));
         if (!this.Rb.xq()) {
            aHu.bki.setPosition(var4, var6, var8);
         }
      }
   };
   @EventLink
   public final dk<Event_fa> Rh = var1x -> {
      if (!this.QT && !this.Rb.xq()) {
         var1x.setPosZ(0.0);
         var1x.setPosX(0.0);
      }
   };
   @EventLink
   public final dk<Event_et> Ri = var1x -> {
      if (!this.QT && var1x.dg() instanceof Block && this.Rb.xq()) {
         net.minecraft.util.b var2x = var1x.dh();
         net.minecraft.util.b var3 = new net.minecraft.util.b(
            net.minecraft.util.bt.aI(aHu.bki.gW), (int)(aHu.bki.Ve().dwY - 0.49), net.minecraft.util.bt.aI(aHu.bki.gY)
         );
         if (!var2x.equals(var3) && this.Rb.xq()) {
            if (aiv.we()) {
               ait.strafe(-0.1);
            }

            var1x.cF();
         }
      }
   };
   @EventLink
   public final dk<Event_ea> Rj = var1x -> {
      if (!this.QT) {
      }
   };
   @EventLink
   public final dk<Event_el> Rk = Event_dh::cF;

   public Phase_Watchdog1171FullBlockMode(String var1, PhaseModule var2) {
      super(var1, var2);
   }

   private boolean e(double var1, double var3) {
      double var5 = aHu.bki.gW;
      double var7 = aHu.bki.gY;
      float var9 = aHu.bki.pn;
      double var10 = Math.toRadians((double)var9);
      double var12 = -Math.sin(var10);
      double var14 = Math.cos(var10);
      double var16 = var1 - var5;
      double var18 = var3 - var7;
      double var20 = var12 * var16 + var14 * var18;
      double var22 = Math.sqrt(var12 * var12 + var14 * var14);
      double var24 = Math.sqrt(var16 * var16 + var18 * var18);
      if (var24 < 1.0E-8) {
         return false;
      } else {
         double var26 = var20 / (var22 * var24);
         return var26 <= Re;
      }
   }

   private net.minecraft.util.b u(int var1) {
      double var2 = aHu.bki.gW;
      double var4 = aHu.bki.gX;
      double var6 = aHu.bki.gY;
      int var8 = net.minecraft.util.bt.aI(var4);
      double var9 = Double.MAX_VALUE;
      net.minecraft.util.b var11 = null;

      for (int var12 = -var1; var12 <= var1; var12++) {
         for (int var13 = -var1; var13 <= var1; var13++) {
            for (int var14 = -var1; var14 <= var1; var14++) {
               int var15 = net.minecraft.util.bt.aI(var2) + var12;
               int var16 = var8 + var13;
               int var17 = net.minecraft.util.bt.aI(var6) + var14;
               net.minecraft.util.b var18 = new net.minecraft.util.b(var15, var16, var17);
               Block var19 = aHu.bkd.L(var18).dg();
               Material var20 = var19.xO();
               if (var20.Ai() && var19.isFullBlock() && !(var19 instanceof BlockLeaves) && !(var19 instanceof BlockSnow)) {
                  double var21 = aHu.bki.getDistance((double)var18.xf() + 0.5, (double)var18.xg() + 0.5, (double)var18.xj() + 0.5);
                  if (var21 >= 1.0 && var21 <= 10.0 && this.e((double)var18.xf() + 0.5, (double)var18.xj() + 0.5) && var21 < var9) {
                     var9 = var21;
                     var11 = var18;
                  }
               }
            }
         }
      }

      return var11;
   }

   @Override
   public void onEnable() {
      this.QT = true;
   }
}
