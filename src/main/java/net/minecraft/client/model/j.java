package net.minecraft.client.model;

import net.minecraft.client.renderer.WorldRenderer;

public class j {
   private final ax[] bCs;
   private final az[] bCt;
   public final float bCu;
   public final float bCv;
   public final float bCw;
   public final float bCx;
   public final float bCy;
   public final float bCz;
   public String bCA;

   public j(ag var1, int var2, int var3, float var4, float var5, float var6, int var7, int var8, int var9, float var10) {
      this(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var1.bFi);
   }

   public j(ag var1, int[][] var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, boolean var10) {
      this.bCu = var3;
      this.bCv = var4;
      this.bCw = var5;
      this.bCx = var3 + var6;
      this.bCy = var4 + var7;
      this.bCz = var5 + var8;
      this.bCs = new ax[8];
      this.bCt = new az[6];
      float var11 = var3 + var6;
      float var12 = var4 + var7;
      float var13 = var5 + var8;
      var3 -= var9;
      var4 -= var9;
      var5 -= var9;
      var11 += var9;
      var12 += var9;
      var13 += var9;
      if (var10) {
         float var14 = var11;
         var11 = var3;
         var3 = var14;
      }

      ax var32 = new ax(var3, var4, var5, 0.0F, 0.0F);
      ax var15 = new ax(var11, var4, var5, 0.0F, 8.0F);
      ax var16 = new ax(var11, var12, var5, 8.0F, 8.0F);
      ax var17 = new ax(var3, var12, var5, 8.0F, 0.0F);
      ax var18 = new ax(var3, var4, var13, 0.0F, 0.0F);
      ax var19 = new ax(var11, var4, var13, 0.0F, 8.0F);
      ax var20 = new ax(var11, var12, var13, 8.0F, 8.0F);
      ax var21 = new ax(var3, var12, var13, 8.0F, 0.0F);
      this.bCs[0] = var32;
      this.bCs[1] = var15;
      this.bCs[2] = var16;
      this.bCs[3] = var17;
      this.bCs[4] = var18;
      this.bCs[5] = var19;
      this.bCs[6] = var20;
      this.bCs[7] = var21;
      this.bCt[0] = this.a(new ax[]{var19, var15, var16, var20}, var2[4], false, var1.bEW, var1.bEX);
      this.bCt[1] = this.a(new ax[]{var32, var18, var21, var17}, var2[5], false, var1.bEW, var1.bEX);
      this.bCt[2] = this.a(new ax[]{var19, var18, var32, var15}, var2[1], true, var1.bEW, var1.bEX);
      this.bCt[3] = this.a(new ax[]{var16, var17, var21, var20}, var2[0], true, var1.bEW, var1.bEX);
      this.bCt[4] = this.a(new ax[]{var15, var32, var17, var16}, var2[2], false, var1.bEW, var1.bEX);
      this.bCt[5] = this.a(new ax[]{var18, var19, var20, var21}, var2[3], false, var1.bEW, var1.bEX);
      if (var10) {
         for (az var25 : this.bCt) {
            var25.HU();
         }
      }
   }

   private az a(ax[] var1, int[] var2, boolean var3, float var4, float var5) {
      return var2 == null
         ? null
         : (var3 ? new az(var1, var2[2], var2[3], var2[0], var2[1], var4, var5) : new az(var1, var2[0], var2[1], var2[2], var2[3], var4, var5));
   }

   public j(ag var1, int var2, int var3, float var4, float var5, float var6, int var7, int var8, int var9, float var10, boolean var11) {
      this.bCu = var4;
      this.bCv = var5;
      this.bCw = var6;
      this.bCx = var4 + (float)var7;
      this.bCy = var5 + (float)var8;
      this.bCz = var6 + (float)var9;
      this.bCs = new ax[8];
      this.bCt = new az[6];
      float var12 = var4 + (float)var7;
      float var13 = var5 + (float)var8;
      float var14 = var6 + (float)var9;
      var4 -= var10;
      var5 -= var10;
      var6 -= var10;
      var12 += var10;
      var13 += var10;
      var14 += var10;
      if (var11) {
         float var15 = var12;
         var12 = var4;
         var4 = var15;
      }

      ax var30 = new ax(var4, var5, var6, 0.0F, 0.0F);
      ax var16 = new ax(var12, var5, var6, 0.0F, 8.0F);
      ax var17 = new ax(var12, var13, var6, 8.0F, 8.0F);
      ax var18 = new ax(var4, var13, var6, 8.0F, 0.0F);
      ax var19 = new ax(var4, var5, var14, 0.0F, 0.0F);
      ax var20 = new ax(var12, var5, var14, 0.0F, 8.0F);
      ax var21 = new ax(var12, var13, var14, 8.0F, 8.0F);
      ax var22 = new ax(var4, var13, var14, 8.0F, 0.0F);
      this.bCs[0] = var30;
      this.bCs[1] = var16;
      this.bCs[2] = var17;
      this.bCs[3] = var18;
      this.bCs[4] = var19;
      this.bCs[5] = var20;
      this.bCs[6] = var21;
      this.bCs[7] = var22;
      this.bCt[0] = new az(
         new ax[]{var20, var16, var17, var21}, var2 + var9 + var7, var3 + var9, var2 + var9 + var7 + var9, var3 + var9 + var8, var1.bEW, var1.bEX
      );
      this.bCt[1] = new az(new ax[]{var30, var19, var22, var18}, var2, var3 + var9, var2 + var9, var3 + var9 + var8, var1.bEW, var1.bEX);
      this.bCt[2] = new az(new ax[]{var20, var19, var30, var16}, var2 + var9, var3, var2 + var9 + var7, var3 + var9, var1.bEW, var1.bEX);
      this.bCt[3] = new az(new ax[]{var17, var18, var22, var21}, var2 + var9 + var7, var3 + var9, var2 + var9 + var7 + var7, var3, var1.bEW, var1.bEX);
      this.bCt[4] = new az(new ax[]{var16, var30, var18, var17}, var2 + var9, var3 + var9, var2 + var9 + var7, var3 + var9 + var8, var1.bEW, var1.bEX);
      this.bCt[5] = new az(
         new ax[]{var19, var20, var21, var22}, var2 + var9 + var7 + var9, var3 + var9, var2 + var9 + var7 + var9 + var7, var3 + var9 + var8, var1.bEW, var1.bEX
      );
      if (var11) {
         for (int var23 = 0; var23 < this.bCt.length; var23++) {
            this.bCt[var23].HU();
         }
      }
   }

   public void a(WorldRenderer var1, float var2) {
      for (int var3 = 0; var3 < this.bCt.length; var3++) {
         az var4 = this.bCt[var3];
         if (var4 != null) {
            var4.b(var1, var2);
         }
      }
   }

   public j cZ(String var1) {
      this.bCA = var1;
      return this;
   }
}
