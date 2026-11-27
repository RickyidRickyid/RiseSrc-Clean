package net.minecraft.client.renderer.entity;

import hackclient.rise.RiseFontRenderer;
import net.minecraft.block.Block;
import net.minecraft.client.d;
import net.minecraft.client.model.f;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.culling.ICamera;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.entity.Entity;
import net.minecraft.entity.p;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.src.a;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.av;
import net.minecraft.util.b;
import net.minecraft.util.bt;
import net.minecraft.world.World;
import net.optifine.entity.model.g;
import net.optifine.shaders.ah;
import org.lwjgl.opengl.GL11;

public abstract class Render<T extends Entity> implements g {
   private static final ResourceLocation bXI = new ResourceLocation("textures/misc/shadow.png");
   protected final RenderManager bXJ;
   public float bXK;
   protected float bXL = 1.0F;
   private Class bXM = null;
   private ResourceLocation bXN = null;

   protected Render(RenderManager var1) {
      this.bXJ = var1;
   }

   public boolean a(T var1, ICamera var2, double var3, double var5, double var7) {
      AxisAlignedBB var9 = var1.Ve();
      if (var9.arI() || var9.arH() == 0.0) {
         var9 = new AxisAlignedBB(var1.gW - 2.0, var1.gX - 2.0, var1.gY - 2.0, var1.gW + 2.0, var1.gX + 2.0, var1.gY + 2.0);
      }

      double var10 = 0.1 + (double)var1.UJ();
      var9 = var9.af(var10, var10, var10);
      return var1.Q(var3, var5, var7) && (var1.cwf || var2.k(var9));
   }

   public void a(T var1, double var2, double var4, double var6, float var8, float var9) {
      if (var1.cvl) {
         this.a((T)var1, var2, var4, var6);
      }
   }

   protected void a(T var1, double var2, double var4, double var6) {
      if (this.N((T)var1)) {
         this.a((T)var1, var1.yJ().getFormattedText(), var2, var4, var6);
      }
   }

   protected boolean N(T var1) {
      return var1.Vb() && var1.yI();
   }

   protected void a(T var1, double var2, double var4, double var6, String var8, float var9, double var10) {
      this.a((T)var1, var8, var2, var4, var6);
   }

   protected abstract ResourceLocation M(T var1);

   protected boolean O(T var1) {
      ResourceLocation var2 = this.M((T)var1);
      if (this.bXN != null) {
         var2 = this.bXN;
      }

      if (var2 == null) {
         return false;
      } else {
         this.a(var2);
         return true;
      }
   }

   public void a(ResourceLocation var1) {
      this.bXJ.aLn.a(var1);
   }

   public void dz(int var1) {
      this.bXJ.aLn.dz(var1);
   }

   private void a(Entity var1, double var2, double var4, double var6, float var8) {
      GlStateManager.Km();
      TextureMap var9 = d.BL().Cg();
      TextureAtlasSprite var10 = var9.dt("minecraft:blocks/fire_layer_0");
      TextureAtlasSprite var11 = var9.dt("minecraft:blocks/fire_layer_1");
      GlStateManager.KH();
      GlStateManager.j((float)var2, (float)var4, (float)var6);
      float var12 = var1.width * 1.4F;
      GlStateManager.i(var12, var12, var12);
      Tessellator var13 = Tessellator.LU();
      WorldRenderer var14 = var13.LV();
      float var15 = 0.5F;
      float var16 = 0.0F;
      float var17 = var1.height / var12;
      float var18 = (float)(var1.gX - var1.Ve().dwY);
      GlStateManager.d(-this.bXJ.bZc, 0.0F, 1.0F, 0.0F);
      GlStateManager.j(0.0F, 0.0F, -0.3F + (float)((int)var17) * 0.02F);
      GlStateManager.e(1.0F, 1.0F, 1.0F, 1.0F);
      float var19 = 0.0F;
      int var20 = 0;
      boolean var21 = a.Mq();
      if (var21) {
         var14.d(av.dBl);
      }

      var14.a(7, DefaultVertexFormats.cfe);

      while (var17 > 0.0F) {
         TextureAtlasSprite var22 = var20 % 2 == 0 ? var10 : var11;
         var14.c(var22);
         this.a(TextureMap.cdc);
         float var23 = var22.OK();
         float var24 = var22.OM();
         float var25 = var22.OL();
         float var26 = var22.ON();
         if (var20 / 2 % 2 == 0) {
            float var27 = var25;
            var25 = var23;
            var23 = var27;
         }

         var14.H((double)(var15 - 0.0F), (double)(0.0F - var18), (double)var19).s((double)var25, (double)var26).Mj();
         var14.H((double)(-var15 - 0.0F), (double)(0.0F - var18), (double)var19).s((double)var23, (double)var26).Mj();
         var14.H((double)(-var15 - 0.0F), (double)(1.4F - var18), (double)var19).s((double)var23, (double)var24).Mj();
         var14.H((double)(var15 - 0.0F), (double)(1.4F - var18), (double)var19).s((double)var25, (double)var24).Mj();
         var17 -= 0.45F;
         var18 -= 0.45F;
         var15 *= 0.9F;
         var19 += 0.03F;
         var20++;
      }

      var13.qu();
      if (var21) {
         var14.d(null);
         GlStateManager.KN();
      }

      GlStateManager.KI();
      GlStateManager.Kl();
   }

   private void b(Entity var1, double var2, double var4, double var6, float var8, float var9) {
      if (!a.aps() || !ah.eES) {
         GlStateManager.uk();
         GlStateManager.R(770, 771);
         this.bXJ.aLn.a(bXI);
         World var10 = this.NY();
         GlStateManager.ao(false);
         float var11 = this.bXK;
         if (var1 instanceof p var12) {
            var11 *= var12.VU();
            if (var12.Vl()) {
               var11 *= 0.5F;
            }
         }

         double var35 = var1.cvC + (var1.gW - var1.cvC) * (double)var9;
         double var14 = var1.cvD + (var1.gX - var1.cvD) * (double)var9;
         double var16 = var1.cvE + (var1.gY - var1.cvE) * (double)var9;
         int var18 = bt.aI(var35 - (double)var11);
         int var19 = bt.aI(var35 + (double)var11);
         int var20 = bt.aI(var14 - (double)var11);
         int var21 = bt.aI(var14);
         int var22 = bt.aI(var16 - (double)var11);
         int var23 = bt.aI(var16 + (double)var11);
         double var24 = var2 - var35;
         double var26 = var4 - var14;
         double var28 = var6 - var16;
         Tessellator var30 = Tessellator.LU();
         WorldRenderer var31 = var30.LV();
         var31.a(7, DefaultVertexFormats.cfg);

         for (b var33 : b.c(new b(var18, var20, var22), new b(var19, var21, var23))) {
            Block var34 = var10.L(var33.arK()).dg();
            if (var34.xT() != -1 && var10.aP(var33) > 3) {
               this.a(var34, var2, var4, var6, var33, var8, var11, var24, var26, var28);
            }
         }

         var30.qu();
         GlStateManager.e(1.0F, 1.0F, 1.0F, 1.0F);
         GlStateManager.ul();
         GlStateManager.ao(true);
      }
   }

   private World NY() {
      return this.bXJ.bes;
   }

   private void a(Block var1, double var2, double var4, double var6, b var8, float var9, float var10, double var11, double var13, double var15) {
      if (var1.xS()) {
         Tessellator var17 = Tessellator.LU();
         WorldRenderer var18 = var17.LV();
         double var19 = ((double)var9 - (var4 - ((double)var8.xg() + var13)) / 2.0) * 0.5 * (double)this.NY().aR(var8);
         if (var19 >= 0.0) {
            if (var19 > 1.0) {
               var19 = 1.0;
            }

            double var21 = (double)var8.xf() + var1.yb() + var11;
            double var23 = (double)var8.xf() + var1.yc() + var11;
            double var25 = (double)var8.xg() + var1.yd() + var13 + 0.015625;
            double var27 = (double)var8.xj() + var1.yf() + var15;
            double var29 = (double)var8.xj() + var1.yg() + var15;
            float var31 = (float)((var2 - var21) / 2.0 / (double)var10 + 0.5);
            float var32 = (float)((var2 - var23) / 2.0 / (double)var10 + 0.5);
            float var33 = (float)((var6 - var27) / 2.0 / (double)var10 + 0.5);
            float var34 = (float)((var6 - var29) / 2.0 / (double)var10 + 0.5);
            var18.H(var21, var25, var27).s((double)var31, (double)var33).g(1.0F, 1.0F, 1.0F, (float)var19).Mj();
            var18.H(var21, var25, var29).s((double)var31, (double)var34).g(1.0F, 1.0F, 1.0F, (float)var19).Mj();
            var18.H(var23, var25, var29).s((double)var32, (double)var34).g(1.0F, 1.0F, 1.0F, (float)var19).Mj();
            var18.H(var23, var25, var27).s((double)var32, (double)var33).g(1.0F, 1.0F, 1.0F, (float)var19).Mj();
         }
      }
   }

   public static void b(AxisAlignedBB var0, double var1, double var3, double var5) {
      GlStateManager.KA();
      Tessellator var7 = Tessellator.LU();
      WorldRenderer var8 = var7.LV();
      GlStateManager.e(1.0F, 1.0F, 1.0F, 1.0F);
      var8.I(var1, var3, var5);
      var8.a(7, DefaultVertexFormats.cff);
      var8.H(var0.dwX, var0.dxb, var0.dwZ).n(0.0F, 0.0F, -1.0F).Mj();
      var8.H(var0.dxa, var0.dxb, var0.dwZ).n(0.0F, 0.0F, -1.0F).Mj();
      var8.H(var0.dxa, var0.dwY, var0.dwZ).n(0.0F, 0.0F, -1.0F).Mj();
      var8.H(var0.dwX, var0.dwY, var0.dwZ).n(0.0F, 0.0F, -1.0F).Mj();
      var8.H(var0.dwX, var0.dwY, var0.dxc).n(0.0F, 0.0F, 1.0F).Mj();
      var8.H(var0.dxa, var0.dwY, var0.dxc).n(0.0F, 0.0F, 1.0F).Mj();
      var8.H(var0.dxa, var0.dxb, var0.dxc).n(0.0F, 0.0F, 1.0F).Mj();
      var8.H(var0.dwX, var0.dxb, var0.dxc).n(0.0F, 0.0F, 1.0F).Mj();
      var8.H(var0.dwX, var0.dwY, var0.dwZ).n(0.0F, -1.0F, 0.0F).Mj();
      var8.H(var0.dxa, var0.dwY, var0.dwZ).n(0.0F, -1.0F, 0.0F).Mj();
      var8.H(var0.dxa, var0.dwY, var0.dxc).n(0.0F, -1.0F, 0.0F).Mj();
      var8.H(var0.dwX, var0.dwY, var0.dxc).n(0.0F, -1.0F, 0.0F).Mj();
      var8.H(var0.dwX, var0.dxb, var0.dxc).n(0.0F, 1.0F, 0.0F).Mj();
      var8.H(var0.dxa, var0.dxb, var0.dxc).n(0.0F, 1.0F, 0.0F).Mj();
      var8.H(var0.dxa, var0.dxb, var0.dwZ).n(0.0F, 1.0F, 0.0F).Mj();
      var8.H(var0.dwX, var0.dxb, var0.dwZ).n(0.0F, 1.0F, 0.0F).Mj();
      var8.H(var0.dwX, var0.dwY, var0.dxc).n(-1.0F, 0.0F, 0.0F).Mj();
      var8.H(var0.dwX, var0.dxb, var0.dxc).n(-1.0F, 0.0F, 0.0F).Mj();
      var8.H(var0.dwX, var0.dxb, var0.dwZ).n(-1.0F, 0.0F, 0.0F).Mj();
      var8.H(var0.dwX, var0.dwY, var0.dwZ).n(-1.0F, 0.0F, 0.0F).Mj();
      var8.H(var0.dxa, var0.dwY, var0.dwZ).n(1.0F, 0.0F, 0.0F).Mj();
      var8.H(var0.dxa, var0.dxb, var0.dwZ).n(1.0F, 0.0F, 0.0F).Mj();
      var8.H(var0.dxa, var0.dxb, var0.dxc).n(1.0F, 0.0F, 0.0F).Mj();
      var8.H(var0.dxa, var0.dwY, var0.dxc).n(1.0F, 0.0F, 0.0F).Mj();
      var7.qu();
      var8.I(0.0, 0.0, 0.0);
      GlStateManager.Kz();
   }

   public void c(Entity var1, double var2, double var4, double var6, float var8, float var9) {
      if (this.bXJ.bmY != null) {
         if (this.bXJ.bmY.ckI && this.bXK > 0.0F && !var1.isInvisible() && this.bXJ.Oh()) {
            double var10 = this.bXJ.L(var1.gW, var1.gX, var1.gY);
            float var12 = (float)((1.0 - var10 / 256.0) * (double)this.bXL);
            if (var12 > 0.0F) {
               this.b(var1, var2, var4, var6, var12, var9);
            }
         }

         if (var1.UW() && (!(var1 instanceof EntityPlayer) || !((EntityPlayer)var1).DL())) {
            this.a(var1, var2, var4, var6, var9);
         }
      }
   }

   public RiseFontRenderer NZ() {
      return this.bXJ.Fm();
   }

   protected void a(T var1, String var2, double var3, double var5, double var7) {
      double var9 = var1.U(this.bXJ.bZb);
      if (var9 <= 625.0) {
         RiseFontRenderer var11 = this.NZ();
         float var12 = 1.6F;
         float var13 = 0.02666667F;
         GlStateManager.KH();
         GlStateManager.j((float)var3 + 0.0F, (float)var5 + var1.height + 0.5F, (float)var7);
         GL11.glNormal3f(0.0F, 1.0F, 0.0F);
         GlStateManager.d(-this.bXJ.bZc, 0.0F, 1.0F, 0.0F);
         GlStateManager.d(this.bXJ.bZd, d.BL().aLB.cln == 2 ? -1.0F : 1.0F, 0.0F, 0.0F);
         GlStateManager.i(-0.02666667F, -0.02666667F, 0.02666667F);
         GlStateManager.Km();
         GlStateManager.ao(false);
         GlStateManager.Kp();
         GlStateManager.uk();
         GlStateManager.h(770, 771, 1, 0);
         Tessellator var14 = Tessellator.LU();
         WorldRenderer var15 = var14.LV();
         int var16 = var11.bQ(var2);
         int var17 = var16 / 2;
         GlStateManager.KA();
         var15.a(7, DefaultVertexFormats.cfd);
         var15.H((double)(-var17 - 1), -1.0, 0.0).g(0.0F, 0.0F, 0.0F, 0.25F).Mj();
         var15.H((double)(-var17 - 1), 8.0, 0.0).g(0.0F, 0.0F, 0.0F, 0.25F).Mj();
         var15.H((double)(var17 + 1), 8.0, 0.0).g(0.0F, 0.0F, 0.0F, 0.25F).Mj();
         var15.H((double)(var17 + 1), -1.0, 0.0).g(0.0F, 0.0F, 0.0F, 0.25F).Mj();
         var14.qu();
         GlStateManager.Kz();
         var11.a(var2, (double)(-var16 / 2), 0.0, 553648127);
         GlStateManager.Kq();
         GlStateManager.ao(true);
         var11.a(var2, (double)(-var16 / 2), 0.0, -1);
         GlStateManager.Kl();
         GlStateManager.ul();
         GlStateManager.e(1.0F, 1.0F, 1.0F, 1.0F);
         GlStateManager.KI();
      }
   }

   public RenderManager Cr() {
      return this.bXJ;
   }

   public boolean Oa() {
      return false;
   }

   public void d(T var1, double var2, double var4, double var6, float var8, float var9) {
   }

   @Override
   public Class Ob() {
      return this.bXM;
   }

   @Override
   public void f(Class var1) {
      this.bXM = var1;
   }

   @Override
   public ResourceLocation Oc() {
      return this.bXN;
   }

   @Override
   public void i(ResourceLocation var1) {
      this.bXN = var1;
   }

   public static void a(RenderBiped var0, f var1) {
      var0.bXR = var1;
   }
}
