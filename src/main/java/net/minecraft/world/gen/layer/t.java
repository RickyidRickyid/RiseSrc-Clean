package net.minecraft.world.gen.layer;

public class t extends a {
   public t(long var1, a var3) {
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
            net.minecraft.world.biome.j var10 = net.minecraft.world.biome.j.io(var9);
            if (var9 == net.minecraft.world.biome.j.dJJ.dKE) {
               int var11 = var5[var8 + 1 + (var7 + 1 - 1) * (var3 + 2)];
               int var12 = var5[var8 + 1 + 1 + (var7 + 1) * (var3 + 2)];
               int var13 = var5[var8 + 1 - 1 + (var7 + 1) * (var3 + 2)];
               int var14 = var5[var8 + 1 + (var7 + 1 + 1) * (var3 + 2)];
               if (var11 != net.minecraft.world.biome.j.dJv.dKE
                  && var12 != net.minecraft.world.biome.j.dJv.dKE
                  && var13 != net.minecraft.world.biome.j.dJv.dKE
                  && var14 != net.minecraft.world.biome.j.dJv.dKE) {
                  var6[var8 + var7 * var3] = var9;
               } else {
                  var6[var8 + var7 * var3] = net.minecraft.world.biome.j.dJK.dKE;
               }
            } else if (var10 != null && var10.axQ() == net.minecraft.world.biome.w.class) {
               int var17 = var5[var8 + 1 + (var7 + 1 - 1) * (var3 + 2)];
               int var20 = var5[var8 + 1 + 1 + (var7 + 1) * (var3 + 2)];
               int var23 = var5[var8 + 1 - 1 + (var7 + 1) * (var3 + 2)];
               int var26 = var5[var8 + 1 + (var7 + 1 + 1) * (var3 + 2)];
               if (!this.iE(var17) || !this.iE(var20) || !this.iE(var23) || !this.iE(var26)) {
                  var6[var8 + var7 * var3] = net.minecraft.world.biome.j.dJS.dKE;
               } else if (!iC(var17) && !iC(var20) && !iC(var23) && !iC(var26)) {
                  var6[var8 + var7 * var3] = var9;
               } else {
                  var6[var8 + var7 * var3] = net.minecraft.world.biome.j.dJL.dKE;
               }
            } else if (var9 == net.minecraft.world.biome.j.dJy.dKE
               || var9 == net.minecraft.world.biome.j.dKd.dKE
               || var9 == net.minecraft.world.biome.j.dJP.dKE) {
               this.a(var5, var6, var8, var7, var3, var9, net.minecraft.world.biome.j.dJU.dKE);
            } else if (var10 != null && var10.axO()) {
               this.a(var5, var6, var8, var7, var3, var9, net.minecraft.world.biome.j.dJV.dKE);
            } else if (var9 == net.minecraft.world.biome.j.dKg.dKE || var9 == net.minecraft.world.biome.j.dKh.dKE) {
               int var16 = var5[var8 + 1 + (var7 + 1 - 1) * (var3 + 2)];
               int var19 = var5[var8 + 1 + 1 + (var7 + 1) * (var3 + 2)];
               int var22 = var5[var8 + 1 - 1 + (var7 + 1) * (var3 + 2)];
               int var25 = var5[var8 + 1 + (var7 + 1 + 1) * (var3 + 2)];
               if (iC(var16) || iC(var19) || iC(var22) || iC(var25)) {
                  var6[var8 + var7 * var3] = var9;
               } else if (this.iF(var16) && this.iF(var19) && this.iF(var22) && this.iF(var25)) {
                  var6[var8 + var7 * var3] = var9;
               } else {
                  var6[var8 + var7 * var3] = net.minecraft.world.biome.j.dJx.dKE;
               }
            } else if (var9 != net.minecraft.world.biome.j.dJv.dKE
               && var9 != net.minecraft.world.biome.j.dJT.dKE
               && var9 != net.minecraft.world.biome.j.dJC.dKE
               && var9 != net.minecraft.world.biome.j.dJB.dKE) {
               int var15 = var5[var8 + 1 + (var7 + 1 - 1) * (var3 + 2)];
               int var18 = var5[var8 + 1 + 1 + (var7 + 1) * (var3 + 2)];
               int var21 = var5[var8 + 1 - 1 + (var7 + 1) * (var3 + 2)];
               int var24 = var5[var8 + 1 + (var7 + 1 + 1) * (var3 + 2)];
               if (!iC(var15) && !iC(var18) && !iC(var21) && !iC(var24)) {
                  var6[var8 + var7 * var3] = var9;
               } else {
                  var6[var8 + var7 * var3] = net.minecraft.world.biome.j.dJL.dKE;
               }
            } else {
               var6[var8 + var7 * var3] = var9;
            }
         }
      }

      return var6;
   }

   private void a(int[] var1, int[] var2, int var3, int var4, int var5, int var6, int var7) {
      if (iC(var6)) {
         var2[var3 + var4 * var5] = var6;
      } else {
         int var8 = var1[var3 + 1 + (var4 + 1 - 1) * (var5 + 2)];
         int var9 = var1[var3 + 1 + 1 + (var4 + 1) * (var5 + 2)];
         int var10 = var1[var3 + 1 - 1 + (var4 + 1) * (var5 + 2)];
         int var11 = var1[var3 + 1 + (var4 + 1 + 1) * (var5 + 2)];
         if (!iC(var8) && !iC(var9) && !iC(var10) && !iC(var11)) {
            var2[var3 + var4 * var5] = var6;
         } else {
            var2[var3 + var4 * var5] = var7;
         }
      }
   }

   private boolean iE(int var1) {
      return net.minecraft.world.biome.j.io(var1) != null && net.minecraft.world.biome.j.io(var1).axQ() == net.minecraft.world.biome.w.class
         || var1 == net.minecraft.world.biome.j.dJS.dKE
         || var1 == net.minecraft.world.biome.j.dJQ.dKE
         || var1 == net.minecraft.world.biome.j.dJR.dKE
         || var1 == net.minecraft.world.biome.j.dJz.dKE
         || var1 == net.minecraft.world.biome.j.dJA.dKE
         || iC(var1);
   }

   private boolean iF(int var1) {
      return net.minecraft.world.biome.j.io(var1) instanceof net.minecraft.world.biome.x;
   }
}
