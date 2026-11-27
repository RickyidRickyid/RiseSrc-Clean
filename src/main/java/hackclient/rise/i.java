package hackclient.rise;

import java.util.ArrayList;
import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.v;
import net.minecraft.network.play.server.z;
import net.minecraft.util.Vec3;

@e(
   R = "Flight",
   S = "Prediction",
   description = "Detects flight"
)
public final class i extends d {
   private aej<Vec3> V = new aej<>(144);
   private ArrayList<Double> W = new ArrayList<>();
   private double X = 1.0E-5;
   private int Y = 60;
   private int Z = 10;
   private int aa = 5;
   private int ab;
   private rip.vantage.commons.util.time.a ac = new rip.vantage.commons.util.time.a();
   private int ad;
   private int ae;
   private boolean af;
   private boolean ag;

   public i(m var1) {
      super(var1);

      for (int var2 = 0; var2 < this.aa; var2++) {
         double var3 = 0.42F;
         if (var2 != 0) {
            var3 += (double)((float)(var2 + 1) * 0.1F);
         }

         this.W.add(var3);
      }

      this.W.add(0.0);
   }

   @Override
   public void a(Packet<?> var1) {
      if (o.b(var1) && ((v)var1).cuU == this.R.Y().getEntityId() || var1 instanceof z && ((z)var1).cuU == this.R.Y().getEntityId()) {
         net.minecraft.client.entity.b var2 = this.R.Y();
         if (!this.af && this.R.ae() <= 20) {
            this.af = true;
            this.ae = 0;
            this.ag = false;
            this.M();
         }

         if (var2.aUE <= 100) {
            this.M();
         }

         this.ae++;
         if (var2.isInvisible()) {
            return;
         }

         if (this.R.aD() || this.R.aC() || this.R.isOnGround() || this.R.aA()) {
            this.V.removeIf(var1x -> Math.abs(this.R.getX() - var1x.dDW) + Math.abs(this.R.getZ() - var1x.dDY) > 10.0);
         }

         for (double var3 = 0.0; var3 >= -0.5; var3 -= 0.5) {
            for (int var5 = -3; var5 <= 3; var5++) {
               for (int var6 = -2; var6 <= 2; var6++) {
                  for (int var7 = -3; var7 <= 3; var7++) {
                     Block var8 = aiv.p(var2.gW + (double)var5, var2.gX + (double)var6, var2.gY + (double)var7);
                     if (var8.xO() != Blocks.cOs.xO()) {
                        double var9 = Math.floor(var2.gW + (double)var5);
                        double var11 = Math.floor(var2.gX + (double)var6) + var8.ye() + var3;
                        double var13 = Math.floor(var2.gY + (double)var7);
                        Vec3 var15 = new Vec3(var9, var11, var13);
                        if (this.V.stream().noneMatch(var2x -> var2x.dDX == var11)) {
                           this.V.add(var15);
                        }
                     }
                  }
               }
            }
         }

         if (this.V.size() <= 2) {
            return;
         }

         if (this.R.getY() < this.R.ar() - (double)this.Z) {
            return;
         }

         double var20 = Double.MAX_VALUE;
         double var21 = Double.MAX_VALUE;
         int var22 = Integer.MAX_VALUE;
         double var23 = Double.MAX_VALUE;

         for (Vec3 var26 : this.V) {
            for (double var27 : this.W) {
               double var28 = var26.dDX;

               for (int var17 = 0; var17 < this.Y; var17++) {
                  var28 += ait.predictedMotion(var27, var17);
                  double var18 = Math.abs(var28 - this.R.getY());
                  if (var18 < var20) {
                     var20 = var18;
                     var22 = var17;
                     var23 = var26.dDX;
                  }

                  if (var28 < var21) {
                     var21 = var28;
                  }
               }
            }
         }

         if (this.R.getY() < var21) {
            return;
         }

         if (this.ac.T(250L) && this.R.aC()) {
            this.ac.aX();
            this.ad = 0;
         }

         if (this.af) {
            if (var20 > 0.001
               && var20 != 0.015485600668696975
               && var20 != 0.013749987F
               && var20 != 0.002786007340908725
               && var20 != 0.0013359791121487774
               && var20 != 0.0013735326446351337
               && var20 != 0.005455650520339361
               && var20 != 0.026450877005913753
               && var20 != 0.006179987693194278
               && var20 != 0.0029422088919233147
               && var20 != 0.0031678198715923145) {
               this.ag = true;
            }

            if (this.R.aC() && this.R.isOnGround() && var20 <= this.X && this.ae >= 30) {
               this.af = false;
               this.M();
            }

            if (this.ae == 25) {
               f var25 = (f)this.R.a(f.class);
               if (var25 == null) {
                  return;
               }

               if (this.ag) {
                  var25.L();
               } else {
                  var25.K();
                  if (var25.Q() > 1.0) {
                     var25.J();
                  }
               }

               this.ag = true;
            }
         } else {
            if (var22 <= this.ab && !this.R.aC() && var22 > 2 && this.ab > 2) {
               this.ad++;
               if (this.ad > 1) {
                  this.ad = 0;
                  this.a(0.11);
               }
            }

            if (var20 < this.X) {
               this.b(0.1F);
            }

            this.a(var20);
            if (this.Q() > 0.3) {
               this.J();
               this.M();
            }
         }

         this.ab = var22;
      }
   }
}
