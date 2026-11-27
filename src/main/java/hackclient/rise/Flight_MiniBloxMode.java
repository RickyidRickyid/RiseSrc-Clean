package hackclient.rise;

import net.minecraft.block.Block;
import net.minecraft.block.BlockAir;
import net.minecraft.block.BlockLeaves;
import net.minecraft.block.material.Material;
import net.minecraft.network.Packet;
import net.minecraft.util.AxisAlignedBB;

public class Flight_MiniBloxMode extends aks<FlightModule> {
   private final NumberValue Fu = new NumberValue("Speed", this, 5, 5, 9.5, 0.1);
   private Vector3d Fv;
   private Vector2f kc;
   private static final int Fw = 50;
   private boolean zb;
   @EventLink
   public final dk<ej> Fx = var1x -> {
      double var2x = Math.toRadians((double)aHu.bki.pn);
      double var4 = Math.sin(var2x);
      double var6 = Math.cos(var2x);
      if (aHu.bki.cvm) {
         aHu.bki.setPosition(aHu.bki.gW - var4 * 0.005, aHu.bki.gX, aHu.bki.gY + var6 * 0.005);
      } else if (aiv.we()) {
         ahu.n(new net.minecraft.network.play.client.f(aHu.bki.gW - var4 * 9.5, aHu.bki.gX, aHu.bki.gY + var6 * 9.5, true));
         aHu.bki.uf *= 0.3;
         aHu.bki.uh *= 0.3;
      }

      if (aHu.bki.aUE % 20 == 0) {
         net.minecraft.util.b var8 = this.s(50);
         if (var8 != null) {
            aHu.bki.setPosition((double)var8.xf() + 0.5, (double)var8.xg(), (double)var8.xj() + 0.5);
            this.zb = true;
         }
      } else if (this.zb) {
         this.zb = false;
      }

      float var9 = this.Fu.xq().floatValue();
      aHu.bki.ug = 0.0 + (aHu.aLB.ckO.RQ() ? (double)var9 : 0.0) - (aHu.aLB.ckP.RQ() ? (double)var9 : 0.0);
   };
   @EventLink
   public final dk<Event_ep> Fy = var1x -> {
      float var2x = this.Fu.xq().floatValue();
      var1x.setSpeed((double)var2x);
   };
   @EventLink
   public final dk<Event_fe> Fz = var0 -> {
   };
   @EventLink
   public final dk<Event_fj> FA = var0 -> {
      Packet var1x = var0.ds();
      if (var1x instanceof net.minecraft.network.play.client.e) {
      }
   };
   @EventLink
   public final dk<Event_el> FB = Event_dh::cF;
   @EventLink
   public final dk<Event_ek> FC = var0 -> {
   };
   @EventLink
   public final dk<Event_et> FD = var0 -> {
      if (var0.dg() instanceof BlockAir) {
         double var1x = (double)var0.dh().xf();
         double var3 = (double)var0.dh().xg();
         double var5 = (double)var0.dh().xj();
         if (var3 < aHu.bki.gX) {
            var0.a(AxisAlignedBB.h(-15.0, -1.0, -15.0, 15.0, 1.0, 15.0).ag(var1x, var3, var5));
         }
      }
   };

   public Flight_MiniBloxMode(String var1, FlightModule var2) {
      super(var1, var2);
   }

   @Override
   public void onDisable() {
      ait.stop();
      net.minecraft.util.b var1 = this.s(50);
      if (var1 != null) {
         aHu.bki.setPosition((double)var1.xf() + 0.51, (double)var1.xg(), (double)var1.xj() + 0.51);
      }

      double var2 = Math.toRadians((double)aHu.bki.pn);
      Math.sin(var2);
      Math.cos(var2);
      aHu.bka.dDF = 0.2F;
   }

   @Override
   public void onEnable() {
      ChatUtil.b("try to clip through a block on disable");
      net.minecraft.util.b var1 = this.s(50);
      if (var1 != null) {
         aHu.bki.setPosition((double)var1.xf() + 0.51, (double)var1.xg(), (double)var1.xj() + 0.51);
      }

      aHu.bka.dDF = 0.2F;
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
            if (var18.Ai() && var17.isFullBlock() && !(var17 instanceof BlockLeaves)) {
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
}
