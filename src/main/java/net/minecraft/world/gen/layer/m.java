package net.minecraft.world.gen.layer;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class m extends a {
   private static final Logger dSQ = LogManager.getLogger();
   private final a dSR;

   public m(long var1, a var3, a var4) {
      super(var1);
      this.dSB = var3;
      this.dSR = var4;
   }

   @Override
   public int[] B(int var1, int var2, int var3, int var4) {
      int[] var5 = this.dSB.B(var1 - 1, var2 - 1, var3 + 2, var4 + 2);
      int[] var6 = this.dSR.B(var1 - 1, var2 - 1, var3 + 2, var4 + 2);
      int[] var7 = x.iG(var3 * var4);

      for (int var8 = 0; var8 < var4; var8++) {
         for (int var9 = 0; var9 < var3; var9++) {
            this.b((long)(var9 + var1), (long)(var8 + var2));
            int var10 = var5[var9 + 1 + (var8 + 1) * (var3 + 2)];
            int var11 = var6[var9 + 1 + (var8 + 1) * (var3 + 2)];
            boolean var12 = (var11 - 2) % 29 == 0;
            if (var10 > 255) {
               dSQ.debug("old! " + var10);
            }

            if (var10 != 0 && var11 >= 2 && (var11 - 2) % 29 == 1 && var10 < 128) {
               if (net.minecraft.world.biome.j.io(var10 + 128) != null) {
                  var7[var9 + var8 * var3] = var10 + 128;
               } else {
                  var7[var9 + var8 * var3] = var10;
               }
            } else if (this.iB(3) != 0 && !var12) {
               var7[var9 + var8 * var3] = var10;
            } else {
               int var13 = var10;
               if (var10 == net.minecraft.world.biome.j.dJx.dKE) {
                  var13 = net.minecraft.world.biome.j.dJM.dKE;
               } else if (var10 == net.minecraft.world.biome.j.dJz.dKE) {
                  var13 = net.minecraft.world.biome.j.dJN.dKE;
               } else if (var10 == net.minecraft.world.biome.j.dJW.dKE) {
                  var13 = net.minecraft.world.biome.j.dJX.dKE;
               } else if (var10 == net.minecraft.world.biome.j.dJY.dKE) {
                  var13 = net.minecraft.world.biome.j.dJw.dKE;
               } else if (var10 == net.minecraft.world.biome.j.dJA.dKE) {
                  var13 = net.minecraft.world.biome.j.dJO.dKE;
               } else if (var10 == net.minecraft.world.biome.j.dKb.dKE) {
                  var13 = net.minecraft.world.biome.j.dKc.dKE;
               } else if (var10 == net.minecraft.world.biome.j.dJZ.dKE) {
                  var13 = net.minecraft.world.biome.j.dKa.dKE;
               } else if (var10 == net.minecraft.world.biome.j.dJw.dKE) {
                  if (this.iB(3) == 0) {
                     var13 = net.minecraft.world.biome.j.dJN.dKE;
                  } else {
                     var13 = net.minecraft.world.biome.j.dJz.dKE;
                  }
               } else if (var10 == net.minecraft.world.biome.j.dJH.dKE) {
                  var13 = net.minecraft.world.biome.j.dJI.dKE;
               } else if (var10 == net.minecraft.world.biome.j.dJQ.dKE) {
                  var13 = net.minecraft.world.biome.j.dJR.dKE;
               } else if (var10 == net.minecraft.world.biome.j.dJv.dKE) {
                  var13 = net.minecraft.world.biome.j.dJT.dKE;
               } else if (var10 == net.minecraft.world.biome.j.dJy.dKE) {
                  var13 = net.minecraft.world.biome.j.dKd.dKE;
               } else if (var10 == net.minecraft.world.biome.j.dKe.dKE) {
                  var13 = net.minecraft.world.biome.j.dKf.dKE;
               } else if (bj(var10, net.minecraft.world.biome.j.dKh.dKE)) {
                  var13 = net.minecraft.world.biome.j.dKg.dKE;
               } else if (var10 == net.minecraft.world.biome.j.dJT.dKE && this.iB(3) == 0) {
                  int var14 = this.iB(2);
                  if (var14 == 0) {
                     var13 = net.minecraft.world.biome.j.dJw.dKE;
                  } else {
                     var13 = net.minecraft.world.biome.j.dJz.dKE;
                  }
               }

               if (var12 && var13 != var10) {
                  if (net.minecraft.world.biome.j.io(var13 + 128) != null) {
                     var13 += 128;
                  } else {
                     var13 = var10;
                  }
               }

               if (var13 == var10) {
                  var7[var9 + var8 * var3] = var10;
               } else {
                  int var19 = var5[var9 + 1 + (var8 + 1 - 1) * (var3 + 2)];
                  int var15 = var5[var9 + 1 + 1 + (var8 + 1) * (var3 + 2)];
                  int var16 = var5[var9 + 1 - 1 + (var8 + 1) * (var3 + 2)];
                  int var17 = var5[var9 + 1 + (var8 + 1 + 1) * (var3 + 2)];
                  int var18 = 0;
                  if (bj(var19, var10)) {
                     var18++;
                  }

                  if (bj(var15, var10)) {
                     var18++;
                  }

                  if (bj(var16, var10)) {
                     var18++;
                  }

                  if (bj(var17, var10)) {
                     var18++;
                  }

                  if (var18 >= 3) {
                     var7[var9 + var8 * var3] = var13;
                  } else {
                     var7[var9 + var8 * var3] = var10;
                  }
               }
            }
         }
      }

      return var7;
   }
}
