package net.minecraft.world.gen.layer;

import net.minecraft.world.ap;

public class g extends a {
   private net.minecraft.world.biome.j[] dSG = new net.minecraft.world.biome.j[]{
      net.minecraft.world.biome.j.dJx,
      net.minecraft.world.biome.j.dJx,
      net.minecraft.world.biome.j.dJx,
      net.minecraft.world.biome.j.dKe,
      net.minecraft.world.biome.j.dKe,
      net.minecraft.world.biome.j.dJw
   };
   private final net.minecraft.world.biome.j[] dSH = new net.minecraft.world.biome.j[]{
      net.minecraft.world.biome.j.dJz,
      net.minecraft.world.biome.j.dJY,
      net.minecraft.world.biome.j.dJy,
      net.minecraft.world.biome.j.dJw,
      net.minecraft.world.biome.j.dJW,
      net.minecraft.world.biome.j.dJB
   };
   private final net.minecraft.world.biome.j[] dSI = new net.minecraft.world.biome.j[]{
      net.minecraft.world.biome.j.dJz, net.minecraft.world.biome.j.dJy, net.minecraft.world.biome.j.dJA, net.minecraft.world.biome.j.dJw
   };
   private final net.minecraft.world.biome.j[] dSJ = new net.minecraft.world.biome.j[]{
      net.minecraft.world.biome.j.dJH, net.minecraft.world.biome.j.dJH, net.minecraft.world.biome.j.dJH, net.minecraft.world.biome.j.dJZ
   };
   private final net.minecraft.world.gen.g dSK;

   public g(long var1, a var3, ap var4, String var5) {
      super(var1);
      this.dSB = var3;
      if (var4 == ap.dHZ) {
         this.dSG = new net.minecraft.world.biome.j[]{
            net.minecraft.world.biome.j.dJx,
            net.minecraft.world.biome.j.dJz,
            net.minecraft.world.biome.j.dJy,
            net.minecraft.world.biome.j.dJB,
            net.minecraft.world.biome.j.dJw,
            net.minecraft.world.biome.j.dJA
         };
         this.dSK = null;
      } else if (var4 == ap.dHX) {
         this.dSK = net.minecraft.world.gen.h.gK(var5).ayU();
      } else {
         this.dSK = null;
      }
   }

   @Override
   public int[] B(int var1, int var2, int var3, int var4) {
      int[] var5 = this.dSB.B(var1, var2, var3, var4);
      int[] var6 = x.iG(var3 * var4);

      for (int var7 = 0; var7 < var4; var7++) {
         for (int var8 = 0; var8 < var3; var8++) {
            this.b((long)(var8 + var1), (long)(var7 + var2));
            int var9 = var5[var8 + var7 * var3];
            int var10 = (var9 & 3840) >> 8;
            var9 &= -3841;
            if (this.dSK != null && this.dSK.dPI >= 0) {
               var6[var8 + var7 * var3] = this.dSK.dPI;
            } else if (iC(var9)) {
               var6[var8 + var7 * var3] = var9;
            } else if (var9 == net.minecraft.world.biome.j.dJJ.dKE) {
               var6[var8 + var7 * var3] = var9;
            } else if (var9 == 1) {
               if (var10 > 0) {
                  if (this.iB(3) == 0) {
                     var6[var8 + var7 * var3] = net.minecraft.world.biome.j.dKi.dKE;
                  } else {
                     var6[var8 + var7 * var3] = net.minecraft.world.biome.j.dKh.dKE;
                  }
               } else {
                  var6[var8 + var7 * var3] = this.dSG[this.iB(this.dSG.length)].dKE;
               }
            } else if (var9 == 2) {
               if (var10 > 0) {
                  var6[var8 + var7 * var3] = net.minecraft.world.biome.j.dJQ.dKE;
               } else {
                  var6[var8 + var7 * var3] = this.dSH[this.iB(this.dSH.length)].dKE;
               }
            } else if (var9 == 3) {
               if (var10 > 0) {
                  var6[var8 + var7 * var3] = net.minecraft.world.biome.j.dKb.dKE;
               } else {
                  var6[var8 + var7 * var3] = this.dSI[this.iB(this.dSI.length)].dKE;
               }
            } else if (var9 == 4) {
               var6[var8 + var7 * var3] = this.dSJ[this.iB(this.dSJ.length)].dKE;
            } else {
               var6[var8 + var7 * var3] = net.minecraft.world.biome.j.dJJ.dKE;
            }
         }
      }

      return var6;
   }
}
