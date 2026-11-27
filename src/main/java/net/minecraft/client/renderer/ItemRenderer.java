package net.minecraft.client.renderer;

import hackclient.rise.Event_fx;
import net.minecraft.block.Block;
import net.minecraft.client.d;
import net.minecraft.client.entity.c;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms$TransformType;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderItem;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.entity.RenderPlayer;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.bo;
import net.minecraft.src.a;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.av;
import net.minecraft.util.b;
import net.minecraft.util.bt;
import net.minecraft.world.storage.f;
import net.optifine.ao;
import net.optifine.reflect.g;
import net.optifine.shaders.ah;
import org.lwjgl.opengl.GL11;

public class ItemRenderer {
   private static final ResourceLocation bPC = new ResourceLocation("textures/map/map_background.png");
   private static final ResourceLocation bPD = new ResourceLocation("textures/misc/underwater.png");
   private final d bPE;
   private ItemStack kp;
   public float bPF;
   public float bPG;
   private final RenderManager bPH;
   private final RenderItem bPI;
   private boolean bPJ;
   private int bPK = -1;

   public ItemRenderer(d var1) {
      this.bPE = var1;
      this.bPH = var1.Cr();
      this.bPI = var1.Cs();
   }

   public void a(EntityLivingBase var1, ItemStack var2, ItemCameraTransforms$TransformType var3) {
      if (var2 != null) {
         Item var4 = var2.bP();
         Block var5 = Block.f(var4);
         GlStateManager.KH();
         if (this.bPI.Q(var2)) {
            GlStateManager.i(2.0F, 2.0F, 2.0F);
            if (this.A(var5) && (!a.aps() || !ah.eBC)) {
               GlStateManager.ao(false);
            }
         }

         this.bPI.a(var2, var1, var3);
         if (this.A(var5)) {
            GlStateManager.ao(true);
         }

         GlStateManager.KI();
      }
   }

   private boolean A(Block var1) {
      return var1 != null && var1.ya() == av.dBo;
   }

   private void m(float var1, float var2) {
      GlStateManager.KH();
      GlStateManager.d(var1, 1.0F, 0.0F, 0.0F);
      GlStateManager.d(var2, 0.0F, 1.0F, 0.0F);
      RenderHelper.LS();
      GlStateManager.KI();
   }

   private void a(net.minecraft.client.entity.a var1) {
      int var2 = this.bPE.bkd.b(new b(var1.gW, var1.gX + (double)var1.getEyeHeight(), var1.gY), 0);
      if (a.apM()) {
         var2 = ao.f(this.bPE.Co(), var2);
      }

      float var3 = (float)(var2 & 65535);
      float var4 = (float)(var2 >> 16);
      OpenGlHelper.a(OpenGlHelper.bQh, var3, var4);
   }

   private void b(c var1, float var2) {
      float var3 = var1.bnW + (var1.bnT - var1.bnW) * var2;
      float var4 = var1.bnV + (var1.bnS - var1.bnV) * var2;
      GlStateManager.d((var1.po - var3) * 0.1F, 1.0F, 0.0F, 0.0F);
      GlStateManager.d((var1.pn - var4) * 0.1F, 0.0F, 1.0F, 0.0F);
   }

   private float aw(float var1) {
      float var2 = 1.0F - var1 / 45.0F + 0.1F;
      var2 = bt.I(var2, 0.0F, 1.0F);
      return -bt.bB(var2 * (float) Math.PI) * 0.5F + 0.5F;
   }

   private void a(RenderPlayer var1) {
      GlStateManager.KH();
      GlStateManager.d(54.0F, 0.0F, 1.0F, 0.0F);
      GlStateManager.d(64.0F, 1.0F, 0.0F, 0.0F);
      GlStateManager.d(-62.0F, 0.0F, 0.0F, 1.0F);
      GlStateManager.j(0.25F, -0.85F, 0.75F);
      var1.e(this.bPE.bki);
      GlStateManager.KI();
   }

   private void b(RenderPlayer var1) {
      GlStateManager.KH();
      GlStateManager.d(92.0F, 0.0F, 1.0F, 0.0F);
      GlStateManager.d(45.0F, 1.0F, 0.0F, 0.0F);
      GlStateManager.d(41.0F, 0.0F, 0.0F, 1.0F);
      GlStateManager.j(-0.3F, -1.1F, 0.45F);
      var1.f(this.bPE.bki);
      GlStateManager.KI();
   }

   private void b(net.minecraft.client.entity.a var1) {
      this.bPE.Cc().a(var1.DP());
      Render var2 = this.bPH.P(this.bPE.bki);
      RenderPlayer var3 = (RenderPlayer)var2;
      if (!var1.isInvisible()) {
         GlStateManager.Ku();
         this.a(var3);
         this.b(var3);
         GlStateManager.Kt();
      }
   }

   private void a(net.minecraft.client.entity.a var1, float var2, float var3, float var4) {
      float var5 = -0.4F * bt.bx(bt.bK(var4) * (float) Math.PI);
      float var6 = 0.2F * bt.bx(bt.bK(var4) * (float) Math.PI * 2.0F);
      float var7 = -0.2F * bt.bx(var4 * (float) Math.PI);
      GlStateManager.j(var5, var6, var7);
      float var8 = this.aw(var2);
      GlStateManager.j(0.0F, 0.04F, -0.72F);
      GlStateManager.j(0.0F, var3 * -1.2F, 0.0F);
      GlStateManager.j(0.0F, var8 * -0.5F, 0.0F);
      GlStateManager.d(90.0F, 0.0F, 1.0F, 0.0F);
      GlStateManager.d(var8 * -85.0F, 0.0F, 0.0F, 1.0F);
      GlStateManager.d(0.0F, 1.0F, 0.0F, 0.0F);
      this.b(var1);
      float var9 = bt.bx(var4 * var4 * (float) Math.PI);
      float var10 = bt.bx(bt.bK(var4) * (float) Math.PI);
      GlStateManager.d(var9 * -20.0F, 0.0F, 1.0F, 0.0F);
      GlStateManager.d(var10 * -20.0F, 0.0F, 0.0F, 1.0F);
      GlStateManager.d(var10 * -80.0F, 1.0F, 0.0F, 0.0F);
      GlStateManager.i(0.38F, 0.38F, 0.38F);
      GlStateManager.d(90.0F, 0.0F, 1.0F, 0.0F);
      GlStateManager.d(180.0F, 0.0F, 0.0F, 1.0F);
      GlStateManager.d(0.0F, 1.0F, 0.0F, 0.0F);
      GlStateManager.j(-1.0F, -1.0F, 0.0F);
      GlStateManager.i(0.015625F, 0.015625F, 0.015625F);
      this.bPE.Cc().a(bPC);
      Tessellator var11 = Tessellator.LU();
      WorldRenderer var12 = var11.LV();
      GL11.glNormal3f(0.0F, 0.0F, -1.0F);
      var12.a(7, DefaultVertexFormats.cfe);
      var12.H(-7.0, 135.0, 0.0).s(0.0, 1.0).Mj();
      var12.H(135.0, 135.0, 0.0).s(1.0, 1.0).Mj();
      var12.H(135.0, -7.0, 0.0).s(1.0, 0.0).Mj();
      var12.H(-7.0, -7.0, 0.0).s(0.0, 0.0).Mj();
      var11.qu();
      f var13 = Items.cUx.a(this.kp, this.bPE.bkd);
      if (var13 != null) {
         this.bPE.bkr.Kb().a(var13, false);
      }
   }

   public void a(net.minecraft.client.entity.a var1, float var2, float var3) {
      float var4 = -0.3F * bt.bx(bt.bK(var3) * (float) Math.PI);
      float var5 = 0.4F * bt.bx(bt.bK(var3) * (float) Math.PI * 2.0F);
      float var6 = -0.4F * bt.bx(var3 * (float) Math.PI);
      GlStateManager.j(var4, var5, var6);
      GlStateManager.j(0.64000005F, -0.6F, -0.71999997F);
      GlStateManager.j(0.0F, var2 * -0.6F, 0.0F);
      GlStateManager.d(45.0F, 0.0F, 1.0F, 0.0F);
      float var7 = bt.bx(var3 * var3 * (float) Math.PI);
      float var8 = bt.bx(bt.bK(var3) * (float) Math.PI);
      GlStateManager.d(var8 * 70.0F, 0.0F, 1.0F, 0.0F);
      GlStateManager.d(var7 * -20.0F, 0.0F, 0.0F, 1.0F);
      this.bPE.Cc().a(var1.DP());
      GlStateManager.j(-1.0F, 3.6F, 3.5F);
      GlStateManager.d(120.0F, 0.0F, 0.0F, 1.0F);
      GlStateManager.d(200.0F, 1.0F, 0.0F, 0.0F);
      GlStateManager.d(-135.0F, 0.0F, 1.0F, 0.0F);
      GlStateManager.i(1.0F, 1.0F, 1.0F);
      GlStateManager.j(5.6F, 0.0F, 0.0F);
      Render var9 = this.bPH.P(this.bPE.bki);
      GlStateManager.Ku();
      RenderPlayer var10 = (RenderPlayer)var9;
      var10.e(this.bPE.bki);
      GlStateManager.Kt();
   }

   public void ax(float var1) {
      float var2 = -0.4F * bt.bx(bt.bK(var1) * (float) Math.PI);
      float var3 = 0.2F * bt.bx(bt.bK(var1) * (float) Math.PI * 2.0F);
      float var4 = -0.2F * bt.bx(var1 * (float) Math.PI);
      GlStateManager.j(var2, var3, var4);
   }

   private void a(net.minecraft.client.entity.a var1, float var2) {
      float var3 = (float)var1.acs() - var2 + 1.0F;
      float var4 = var3 / (float)this.kp.aeT();
      float var5 = bt.bz(bt.bB(var3 / 4.0F * (float) Math.PI) * 0.1F);
      if (var4 >= 0.8F) {
         var5 = 0.0F;
      }

      GlStateManager.j(0.0F, var5, 0.0F);
      float var6 = 1.0F - (float)Math.pow((double)var4, 27.0);
      GlStateManager.j(var6 * 0.6F, var6 * -0.5F, var6 * 0.0F);
      GlStateManager.d(var6 * 90.0F, 0.0F, 1.0F, 0.0F);
      GlStateManager.d(var6 * 10.0F, 1.0F, 0.0F, 0.0F);
      GlStateManager.d(var6 * 30.0F, 0.0F, 0.0F, 1.0F);
   }

   public void n(float var1, float var2) {
      GlStateManager.j(0.56F, -0.52F, -0.71999997F);
      GlStateManager.j(0.0F, var1 * -0.6F, 0.0F);
      GlStateManager.d(45.0F, 0.0F, 1.0F, 0.0F);
      float var3 = bt.bx(var2 * var2 * (float) Math.PI);
      float var4 = bt.bx(bt.bK(var2) * (float) Math.PI);
      GlStateManager.d(var3 * -20.0F, 0.0F, 1.0F, 0.0F);
      GlStateManager.d(var4 * -20.0F, 0.0F, 0.0F, 1.0F);
      GlStateManager.d(var4 * -80.0F, 1.0F, 0.0F, 0.0F);
      GlStateManager.i(0.4F, 0.4F, 0.4F);
   }

   private void a(float var1, net.minecraft.client.entity.a var2) {
      GlStateManager.d(-18.0F, 0.0F, 0.0F, 1.0F);
      GlStateManager.d(-12.0F, 0.0F, 1.0F, 0.0F);
      GlStateManager.d(-8.0F, 1.0F, 0.0F, 0.0F);
      GlStateManager.j(-0.9F, 0.2F, 0.0F);
      float var3 = (float)this.kp.aeT() - ((float)var2.acs() - var1 + 1.0F);
      float var4 = var3 / 20.0F;
      var4 = (var4 * var4 + var4 * 2.0F) / 3.0F;
      if (var4 > 1.0F) {
         var4 = 1.0F;
      }

      if (var4 > 0.1F) {
         float var5 = bt.bx((var3 - 0.1F) * 1.3F);
         float var6 = var4 - 0.1F;
         float var7 = var5 * var6;
         GlStateManager.j(var7 * 0.0F, var7 * 0.01F, var7 * 0.0F);
      }

      GlStateManager.j(var4 * 0.0F, var4 * 0.0F, var4 * 0.1F);
      GlStateManager.i(1.0F, 1.0F, 1.0F + var4 * 0.2F);
   }

   public void KX() {
      GlStateManager.j(-0.5F, 0.2F, 0.0F);
      GlStateManager.d(30.0F, 0.0F, 1.0F, 0.0F);
      GlStateManager.d(-80.0F, 1.0F, 0.0F, 0.0F);
      GlStateManager.d(60.0F, 0.0F, 1.0F, 0.0F);
   }

   public void KY() {
      this.bPJ = true;
   }

   public boolean O(ItemStack var1) {
      if (var1.bP().aej()) {
         GlStateManager.d(180.0F, 0.0F, 1.0F, 0.0F);
      }

      GlStateManager.j(0.58800083F, 0.36999986F, -0.77000016F);
      GlStateManager.j(0.0F, -0.3F, 0.0F);
      GlStateManager.i(1.5F, 1.5F, 1.5F);
      GlStateManager.d(50.0F, 0.0F, 1.0F, 0.0F);
      GlStateManager.d(335.0F, 0.0F, 0.0F, 1.0F);
      GlStateManager.j(-0.9375F, -0.0625F, 0.0F);
      GlStateManager.i(-2.0F, 2.0F, -2.0F);
      if (this.bPI.Q(var1)) {
         GlStateManager.i(0.58823526F, 0.58823526F, 0.58823526F);
         GlStateManager.d(-25.0F, 0.0F, 0.0F, 1.0F);
         GlStateManager.d(0.0F, 1.0F, 0.0F, 0.0F);
         GlStateManager.d(135.0F, 0.0F, 1.0F, 0.0F);
         GlStateManager.j(0.0F, -0.25F, -0.125F);
         GlStateManager.i(0.5F, 0.5F, 0.5F);
         return true;
      } else {
         GlStateManager.i(0.5F, 0.5F, 0.5F);
         return false;
      }
   }

   public void ay(float var1) {
      if (!a.aps() || !ah.aHu()) {
         float var2 = 1.0F - (this.bPG + (this.bPF - this.bPG) * var1);
         c var3 = this.bPE.bki;
         float var4 = var3.ba(var1);
         float var5 = var3.cvj + (var3.po - var3.cvj) * var1;
         float var6 = var3.cvh + (var3.pn - var3.cvh) * var1;
         this.m(var5, var6);
         this.a(var3);
         this.b(var3, var1);
         GlStateManager.KE();
         GlStateManager.KH();
         if (this.kp != null) {
            net.minecraft.item.a var7 = this.kp.aeU();
            int var8 = var3.acs();
            boolean var9 = var8 > 0;
            Event_fx var10 = new Event_fx(var7, var9, var2, var1, var4, this.kp);
            hackclient.rise.a.a.e().d(var10);
            var7 = var10.dF();
            var9 = var10.dc();
            var2 = var10.dG();
            var4 = var10.dH();
            if (this.kp.bP() instanceof bo) {
               this.a(var3, var5, var2, var4);
            } else if (var9) {
               if (!var10.isCancelled()) {
                  switch (var7) {
                     case cXM:
                        this.n(var2, 0.0F);
                        break;
                     case cXN:
                     case cXO:
                        this.a(var3, var1);
                        this.n(var2, 0.0F);
                        break;
                     case cXP:
                        this.n(var2, 0.0F);
                        this.KX();
                        break;
                     case cXQ:
                        this.n(var2, 0.0F);
                        this.a(var1, var3);
                  }
               }
            } else if (!var10.isCancelled()) {
               this.ax(var4);
               this.n(var2, var4);
            }

            ItemCameraTransforms$TransformType var11 = ItemCameraTransforms$TransformType.bUL;
            if (this.bPJ) {
               var11 = this.O(this.kp) ? ItemCameraTransforms$TransformType.bUL : ItemCameraTransforms$TransformType.bUJ;
               this.bPJ = false;
            }

            this.a(var3, this.kp, var11);
         } else if (!var3.isInvisible()) {
            this.a(var3, var2, var4);
         }

         GlStateManager.KI();
         GlStateManager.KF();
         RenderHelper.LR();
      }
   }

   public void az(float var1) {
   }

   private void a(float var1, TextureAtlasSprite var2) {
      this.bPE.Cc().a(TextureMap.cdc);
      Tessellator var3 = Tessellator.LU();
      WorldRenderer var4 = var3.LV();
      float var5 = 0.1F;
      GlStateManager.e(0.1F, 0.1F, 0.1F, 0.5F);
      GlStateManager.KH();
      float var6 = -1.0F;
      float var7 = 1.0F;
      float var8 = -1.0F;
      float var9 = 1.0F;
      float var10 = -0.5F;
      float var11 = var2.OK();
      float var12 = var2.OL();
      float var13 = var2.OM();
      float var14 = var2.ON();
      var4.a(7, DefaultVertexFormats.cfe);
      var4.H(-1.0, -1.0, -0.5).s((double)var12, (double)var14).Mj();
      var4.H(1.0, -1.0, -0.5).s((double)var11, (double)var14).Mj();
      var4.H(1.0, 1.0, -0.5).s((double)var11, (double)var13).Mj();
      var4.H(-1.0, 1.0, -0.5).s((double)var12, (double)var13).Mj();
      var3.qu();
      GlStateManager.KI();
      GlStateManager.e(1.0F, 1.0F, 1.0F, 1.0F);
   }

   private void aA(float var1) {
      if (!a.aps() || ah.aFY()) {
         this.bPE.Cc().a(bPD);
         Tessellator var2 = Tessellator.LU();
         WorldRenderer var3 = var2.LV();
         float var4 = this.bPE.bki.ag(var1);
         GlStateManager.e(var4, var4, var4, 0.5F);
         GlStateManager.uk();
         GlStateManager.h(770, 771, 1, 0);
         GlStateManager.KH();
         float var5 = 4.0F;
         float var6 = -1.0F;
         float var7 = 1.0F;
         float var8 = -1.0F;
         float var9 = 1.0F;
         float var10 = -0.5F;
         float var11 = -this.bPE.bki.pn / 64.0F;
         float var12 = this.bPE.bki.po / 64.0F;
         var3.a(7, DefaultVertexFormats.cfe);
         var3.H(-1.0, -1.0, -0.5).s((double)(4.0F + var11), (double)(4.0F + var12)).Mj();
         var3.H(1.0, -1.0, -0.5).s((double)(0.0F + var11), (double)(4.0F + var12)).Mj();
         var3.H(1.0, 1.0, -0.5).s((double)(0.0F + var11), (double)(0.0F + var12)).Mj();
         var3.H(-1.0, 1.0, -0.5).s((double)(4.0F + var11), (double)(0.0F + var12)).Mj();
         var2.qu();
         GlStateManager.KI();
         GlStateManager.e(1.0F, 1.0F, 1.0F, 1.0F);
         GlStateManager.ul();
      }
   }

   private void aB(float var1) {
      Tessellator var2 = Tessellator.LU();
      WorldRenderer var3 = var2.LV();
      GlStateManager.e(1.0F, 1.0F, 1.0F, 0.9F);
      GlStateManager.cJ(519);
      GlStateManager.ao(false);
      GlStateManager.uk();
      GlStateManager.h(770, 771, 1, 0);
      float var4 = 1.0F;

      for (int var5 = 0; var5 < 2; var5++) {
         GlStateManager.KH();
         TextureAtlasSprite var6 = this.bPE.Cg().dt("minecraft:blocks/fire_layer_1");
         this.bPE.Cc().a(TextureMap.cdc);
         float var7 = var6.OK();
         float var8 = var6.OL();
         float var9 = var6.OM();
         float var10 = var6.ON();
         float var11 = -0.5F;
         float var12 = 0.5F;
         float var13 = -0.5F;
         float var14 = 0.5F;
         float var15 = -0.5F;
         GlStateManager.j((float)(-(var5 * 2 - 1)) * 0.24F, -0.3F, 0.0F);
         GlStateManager.d((float)(var5 * 2 - 1) * 10.0F, 0.0F, 1.0F, 0.0F);
         var3.a(7, DefaultVertexFormats.cfe);
         var3.c(var6);
         var3.H(-0.5, -0.5, -0.5).s((double)var8, (double)var10).Mj();
         var3.H(0.5, -0.5, -0.5).s((double)var7, (double)var10).Mj();
         var3.H(0.5, 0.5, -0.5).s((double)var7, (double)var9).Mj();
         var3.H(-0.5, 0.5, -0.5).s((double)var8, (double)var9).Mj();
         var2.qu();
         GlStateManager.KI();
      }

      GlStateManager.e(1.0F, 1.0F, 1.0F, 1.0F);
      GlStateManager.ul();
      GlStateManager.ao(true);
      GlStateManager.cJ(515);
   }

   public void KZ() {
      this.bPG = this.bPF;
      c var1 = this.bPE.bki;
      ItemStack var2 = var1.cLn.cMS[var1.cLn.cMU];
      boolean var3 = false;
      if (this.kp != null && var2 != null) {
         if (!this.kp.aL(var2)) {
            if (g.esM.aEm()) {
               boolean var4 = g.b(this.kp.bP(), g.esM, this.kp, var2, this.bPK != var1.cLn.cMU);
               if (!var4) {
                  this.kp = var2;
                  this.bPK = var1.cLn.cMU;
                  return;
               }
            }

            var3 = true;
         }
      } else {
         var3 = this.kp != null || var2 != null;
      }

      float var7 = 0.4F;
      float var5 = var3 ? 0.0F : 1.0F;
      float var6 = bt.I(var5 - this.bPF, -0.4F, 0.4F);
      this.bPF += var6;
      if (this.bPF < 0.1F) {
         this.kp = var2;
         this.bPK = var1.cLn.cMU;
         if (a.aps()) {
            ah.bd(var2);
         }
      }
   }

   public void La() {
      this.bPF = 0.0F;
   }

   public void Lb() {
      this.bPF = 0.0F;
   }
}
