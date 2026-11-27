package net.minecraft.world.gen.layer;

public class h extends a {
   public h(long var1, a var3) {
      super(var1);
      this.dSB = var3;
   }

   @Override
   public int[] B(int var1, int var2, int var3, int var4) {
      int[] var5 = this.dSB.B(var1 - 1, var2 - 1, var3 + 2, var4 + 2);
      int[] var6 = x.iG(var3 * var4);

      for (int var7 = 0; var7 < var4; var7++) {
         for (int var8 = 0; var8 < var3; var8++) {
            this.b((long)(var8 + var1), (long)(var7 + var2));
            int var9 = var5[var8 + 1 + (var7 + 1) * (var3 + 2)];
            if (!this.a(var5, var6, var8, var7, var3, var9, net.minecraft.world.biome.j.dJy.dKE, net.minecraft.world.biome.j.dJP.dKE)
               && !this.b(var5, var6, var8, var7, var3, var9, net.minecraft.world.biome.j.dKh.dKE, net.minecraft.world.biome.j.dKg.dKE)
               && !this.b(var5, var6, var8, var7, var3, var9, net.minecraft.world.biome.j.dKi.dKE, net.minecraft.world.biome.j.dKg.dKE)
               && !this.b(var5, var6, var8, var7, var3, var9, net.minecraft.world.biome.j.dKb.dKE, net.minecraft.world.biome.j.dJA.dKE)) {
               if (var9 == net.minecraft.world.biome.j.dJx.dKE) {
                  int var10 = var5[var8 + 1 + (var7 + 1 - 1) * (var3 + 2)];
                  int var11 = var5[var8 + 1 + 1 + (var7 + 1) * (var3 + 2)];
                  int var12 = var5[var8 + 1 - 1 + (var7 + 1) * (var3 + 2)];
                  int var13 = var5[var8 + 1 + (var7 + 1 + 1) * (var3 + 2)];
                  if (var10 != net.minecraft.world.biome.j.dJH.dKE
                     && var11 != net.minecraft.world.biome.j.dJH.dKE
                     && var12 != net.minecraft.world.biome.j.dJH.dKE
                     && var13 != net.minecraft.world.biome.j.dJH.dKE) {
                     var6[var8 + var7 * var3] = var9;
                  } else {
                     var6[var8 + var7 * var3] = net.minecraft.world.biome.j.dKd.dKE;
                  }
               } else if (var9 == net.minecraft.world.biome.j.dJB.dKE) {
                  int var14 = var5[var8 + 1 + (var7 + 1 - 1) * (var3 + 2)];
                  int var15 = var5[var8 + 1 + 1 + (var7 + 1) * (var3 + 2)];
                  int var16 = var5[var8 + 1 - 1 + (var7 + 1) * (var3 + 2)];
                  int var17 = var5[var8 + 1 + (var7 + 1 + 1) * (var3 + 2)];
                  if (var14 == net.minecraft.world.biome.j.dJx.dKE
                     || var15 == net.minecraft.world.biome.j.dJx.dKE
                     || var16 == net.minecraft.world.biome.j.dJx.dKE
                     || var17 == net.minecraft.world.biome.j.dJx.dKE
                     || var14 == net.minecraft.world.biome.j.dJZ.dKE
                     || var15 == net.minecraft.world.biome.j.dJZ.dKE
                     || var16 == net.minecraft.world.biome.j.dJZ.dKE
                     || var17 == net.minecraft.world.biome.j.dJZ.dKE
                     || var14 == net.minecraft.world.biome.j.dJH.dKE
                     || var15 == net.minecraft.world.biome.j.dJH.dKE
                     || var16 == net.minecraft.world.biome.j.dJH.dKE
                     || var17 == net.minecraft.world.biome.j.dJH.dKE) {
                     var6[var8 + var7 * var3] = net.minecraft.world.biome.j.dJw.dKE;
                  } else if (var14 != net.minecraft.world.biome.j.dJQ.dKE
                     && var17 != net.minecraft.world.biome.j.dJQ.dKE
                     && var15 != net.minecraft.world.biome.j.dJQ.dKE
                     && var16 != net.minecraft.world.biome.j.dJQ.dKE) {
                     var6[var8 + var7 * var3] = var9;
                  } else {
                     var6[var8 + var7 * var3] = net.minecraft.world.biome.j.dJS.dKE;
                  }
               } else {
                  var6[var8 + var7 * var3] = var9;
               }
            }
         }
      }

      return var6;
   }

   private boolean a(int[] var1, int[] var2, int var3, int var4, int var5, int var6, int var7, int var8) {
      if (!bj(var6, var7)) {
         return false;
      } else {
         int var9 = var1[var3 + 1 + (var4 + 1 - 1) * (var5 + 2)];
         int var10 = var1[var3 + 1 + 1 + (var4 + 1) * (var5 + 2)];
         int var11 = var1[var3 + 1 - 1 + (var4 + 1) * (var5 + 2)];
         int var12 = var1[var3 + 1 + (var4 + 1 + 1) * (var5 + 2)];
         if (this.bk(var9, var7) && this.bk(var10, var7) && this.bk(var11, var7) && this.bk(var12, var7)) {
            var2[var3 + var4 * var5] = var6;
         } else {
            var2[var3 + var4 * var5] = var8;
         }

         return true;
      }
   }

   private boolean b(int[] var1, int[] var2, int var3, int var4, int var5, int var6, int var7, int var8) {
      if (var6 != var7) {
         return false;
      } else {
         int var9 = var1[var3 + 1 + (var4 + 1 - 1) * (var5 + 2)];
         int var10 = var1[var3 + 1 + 1 + (var4 + 1) * (var5 + 2)];
         int var11 = var1[var3 + 1 - 1 + (var4 + 1) * (var5 + 2)];
         int var12 = var1[var3 + 1 + (var4 + 1 + 1) * (var5 + 2)];
         if (bj(var9, var7) && bj(var10, var7) && bj(var11, var7) && bj(var12, var7)) {
            var2[var3 + var4 * var5] = var6;
         } else {
            var2[var3 + var4 * var5] = var8;
         }

         return true;
      }
   }

   private boolean bk(int var1, int var2) {
      if (bj(var1, var2)) {
         return true;
      } else {
         net.minecraft.world.biome.j var3 = net.minecraft.world.biome.j.io(var1);
         net.minecraft.world.biome.j var4 = net.minecraft.world.biome.j.io(var2);
         if (var3 != null && var4 != null) {
            net.minecraft.world.biome.n var5 = var3.axR();
            net.minecraft.world.biome.n var6 = var4.axR();
            return var5 == var6 || var5 == net.minecraft.world.biome.n.dKP || var6 == net.minecraft.world.biome.n.dKP;
         } else {
            return false;
         }
      }
   }
}
