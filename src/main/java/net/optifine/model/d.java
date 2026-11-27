package net.optifine.model;

import net.minecraft.client.model.ag;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.util.bt;
import org.lwjgl.opengl.GL11;

public class d {
   private ag ejA = null;
   private int bEY = 0;
   private int bEZ = 0;
   private float aLo = 0.0F;
   private float aLp = 0.0F;
   private float eoK = 0.0F;
   private int cGV = 0;
   private int cGW = 0;
   private int eoL = 0;
   private float eoM = 0.0F;
   private float ccs = 0.0F;
   private float ccu = 0.0F;
   private float cct = 0.0F;
   private float ccv = 0.0F;

   public d(ag var1, int var2, int var3, float var4, float var5, float var6, int var7, int var8, int var9, float var10) {
      this.ejA = var1;
      this.bEY = var2;
      this.bEZ = var3;
      this.aLo = var4;
      this.aLp = var5;
      this.eoK = var6;
      this.cGV = var7;
      this.cGW = var8;
      this.eoL = var9;
      this.eoM = var10;
      this.ccs = (float)var2 / var1.bEW;
      this.ccu = (float)var3 / var1.bEX;
      this.cct = (float)(var2 + var7) / var1.bEW;
      this.ccv = (float)(var3 + var8) / var1.bEX;
   }

   public void a(Tessellator var1, float var2) {
      GlStateManager.j(this.aLo * var2, this.aLp * var2, this.eoK * var2);
      float var3 = this.ccs;
      float var4 = this.cct;
      float var5 = this.ccu;
      float var6 = this.ccv;
      if (this.ejA.bFi) {
         var3 = this.cct;
         var4 = this.ccs;
      }

      if (this.ejA.bFt) {
         var5 = this.ccv;
         var6 = this.ccu;
      }

      a(var1, var3, var5, var4, var6, this.cGV, this.cGW, var2 * (float)this.eoL, this.ejA.bEW, this.ejA.bEX);
      GlStateManager.j(-this.aLo * var2, -this.aLp * var2, -this.eoK * var2);
   }

   public static void a(Tessellator var0, float var1, float var2, float var3, float var4, int var5, int var6, float var7, float var8, float var9) {
      if (var7 < 6.25E-4F) {
         var7 = 6.25E-4F;
      }

      float var10 = var3 - var1;
      float var11 = var4 - var2;
      double var12 = (double)(bt.bz(var10) * (var8 / 16.0F));
      double var14 = (double)(bt.bz(var11) * (var9 / 16.0F));
      WorldRenderer var16 = var0.LV();
      GL11.glNormal3f(0.0F, 0.0F, -1.0F);
      var16.a(7, DefaultVertexFormats.cfe);
      var16.H(0.0, var14, 0.0).s((double)var1, (double)var4).Mj();
      var16.H(var12, var14, 0.0).s((double)var3, (double)var4).Mj();
      var16.H(var12, 0.0, 0.0).s((double)var3, (double)var2).Mj();
      var16.H(0.0, 0.0, 0.0).s((double)var1, (double)var2).Mj();
      var0.qu();
      GL11.glNormal3f(0.0F, 0.0F, 1.0F);
      var16.a(7, DefaultVertexFormats.cfe);
      var16.H(0.0, 0.0, (double)var7).s((double)var1, (double)var2).Mj();
      var16.H(var12, 0.0, (double)var7).s((double)var3, (double)var2).Mj();
      var16.H(var12, var14, (double)var7).s((double)var3, (double)var4).Mj();
      var16.H(0.0, var14, (double)var7).s((double)var1, (double)var4).Mj();
      var0.qu();
      float var17 = 0.5F * var10 / (float)var5;
      float var18 = 0.5F * var11 / (float)var6;
      GL11.glNormal3f(-1.0F, 0.0F, 0.0F);
      var16.a(7, DefaultVertexFormats.cfe);

      for (int var19 = 0; var19 < var5; var19++) {
         float var20 = (float)var19 / (float)var5;
         float var21 = var1 + var10 * var20 + var17;
         var16.H((double)var20 * var12, var14, (double)var7).s((double)var21, (double)var4).Mj();
         var16.H((double)var20 * var12, var14, 0.0).s((double)var21, (double)var4).Mj();
         var16.H((double)var20 * var12, 0.0, 0.0).s((double)var21, (double)var2).Mj();
         var16.H((double)var20 * var12, 0.0, (double)var7).s((double)var21, (double)var2).Mj();
      }

      var0.qu();
      GL11.glNormal3f(1.0F, 0.0F, 0.0F);
      var16.a(7, DefaultVertexFormats.cfe);

      for (int var23 = 0; var23 < var5; var23++) {
         float var26 = (float)var23 / (float)var5;
         float var29 = var1 + var10 * var26 + var17;
         float var22 = var26 + 1.0F / (float)var5;
         var16.H((double)var22 * var12, 0.0, (double)var7).s((double)var29, (double)var2).Mj();
         var16.H((double)var22 * var12, 0.0, 0.0).s((double)var29, (double)var2).Mj();
         var16.H((double)var22 * var12, var14, 0.0).s((double)var29, (double)var4).Mj();
         var16.H((double)var22 * var12, var14, (double)var7).s((double)var29, (double)var4).Mj();
      }

      var0.qu();
      GL11.glNormal3f(0.0F, 1.0F, 0.0F);
      var16.a(7, DefaultVertexFormats.cfe);

      for (int var24 = 0; var24 < var6; var24++) {
         float var27 = (float)var24 / (float)var6;
         float var30 = var2 + var11 * var27 + var18;
         float var32 = var27 + 1.0F / (float)var6;
         var16.H(0.0, (double)var32 * var14, (double)var7).s((double)var1, (double)var30).Mj();
         var16.H(var12, (double)var32 * var14, (double)var7).s((double)var3, (double)var30).Mj();
         var16.H(var12, (double)var32 * var14, 0.0).s((double)var3, (double)var30).Mj();
         var16.H(0.0, (double)var32 * var14, 0.0).s((double)var1, (double)var30).Mj();
      }

      var0.qu();
      GL11.glNormal3f(0.0F, -1.0F, 0.0F);
      var16.a(7, DefaultVertexFormats.cfe);

      for (int var25 = 0; var25 < var6; var25++) {
         float var28 = (float)var25 / (float)var6;
         float var31 = var2 + var11 * var28 + var18;
         var16.H(var12, (double)var28 * var14, (double)var7).s((double)var3, (double)var31).Mj();
         var16.H(0.0, (double)var28 * var14, (double)var7).s((double)var1, (double)var31).Mj();
         var16.H(0.0, (double)var28 * var14, 0.0).s((double)var1, (double)var31).Mj();
         var16.H(var12, (double)var28 * var14, 0.0).s((double)var3, (double)var31).Mj();
      }

      var0.qu();
   }
}
