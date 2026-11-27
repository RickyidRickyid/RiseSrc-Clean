package net.minecraft.client.renderer.entity;

import hackclient.rise.ItemPhysicsModule;
import hackclient.rise.a;
import java.util.Random;
import net.minecraft.client.d;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms$TransformType;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.resources.model.IBakedModel;
import net.minecraft.entity.item.i;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.bt;
import org.lwjgl.opengl.GL11;

public class RenderEntityItem extends Render<i> {
   private static final Random bYi = new Random();
   public static long bYj;
   private static double bYk = 0.0;
   private final RenderItem bYl;
   private final Random bYm = new Random();
   ItemPhysicsModule bYn;

   public RenderEntityItem(RenderManager var1, RenderItem var2) {
      super(var1);
      this.bYl = var2;
      this.bXK = 0.15F;
      this.bXL = 0.75F;
   }

   private int a(i var1, double var2, double var4, double var6, float var8, IBakedModel var9) {
      ItemStack var10 = var1.YW();
      Item var11 = var10.bP();
      if (var11 == null) {
         return 0;
      } else {
         boolean var12 = var9.Ne();
         int var13 = this.P(var10);
         float var14 = 0.25F;
         float var15 = bt.bx(((float)var1.Ws() + var8) / 10.0F + var1.cFM) * 0.1F + 0.1F;
         float var16 = var9.QZ().b(ItemCameraTransforms$TransformType.bUO).bVh.y;
         GlStateManager.j((float)var2, (float)var4 + var15 + 0.25F * var16, (float)var6);
         if (var12 || this.bXJ.bmY != null) {
            float var17 = (((float)var1.Ws() + var8) / 20.0F + var1.cFM) * (180.0F / (float)Math.PI);
            GlStateManager.d(var17, 0.0F, 1.0F, 0.0F);
         }

         if (!var12) {
            float var20 = -0.0F * (float)(var13 - 1) * 0.5F;
            float var18 = -0.0F * (float)(var13 - 1) * 0.5F;
            float var19 = -0.046875F * (float)(var13 - 1) * 0.5F;
            GlStateManager.j(var20, var18, var19);
         }

         GlStateManager.e(1.0F, 1.0F, 1.0F, 1.0F);
         return var13;
      }
   }

   private int P(ItemStack var1) {
      byte var2 = 1;
      if (var1.dap > 48) {
         var2 = 5;
      } else if (var1.dap > 32) {
         var2 = 4;
      } else if (var1.dap > 16) {
         var2 = 3;
      } else if (var1.dap > 1) {
         var2 = 2;
      }

      return var2;
   }

   public void a(i var1, double var2, double var4, double var6, float var8, float var9) {
      if (this.bYn == null) {
         this.bYn = a.a.g().c(ItemPhysicsModule.class);
      }

      if (this.bYn != null && this.bYn.isEnabled()) {
         if (!var1.aO) {
            bYk *= 1.005F;
            var1.po = (float)((double)var1.po + bYk);
         }

         d var21 = d.BL();
         bYk = 2.0;
         if (!var21.bkL) {
            bYk = 0.0;
         }

         ItemStack var22 = var1.YW();
         int var23 = var22 != null && var22.bP() != null ? Item.p(var22.bP()) + var22.yP() : 187;
         bYi.setSeed((long)var23);
         d.BL().Cc().a(this.b(var1));
         d.BL().Cc().k(this.b(var1)).f(false, false);
         GlStateManager.KE();
         GlStateManager.e(516, 0.1F);
         GlStateManager.uk();
         RenderHelper.LS();
         GlStateManager.h(770, 771, 1, 0);
         GlStateManager.KH();
         IBakedModel var24 = var21.Cs().Oe().M(var22);
         boolean var25 = var24.Ne();
         boolean var27 = var24.Ne();
         int var29 = this.P(var22);
         GlStateManager.j((float)var2, (float)var4, (float)var6);
         if (var24.Ne()) {
            GlStateManager.i(0.5F, 0.5F, 0.5F);
         }

         GL11.glRotatef(90.0F, 1.0F, 0.0F, 0.0F);
         GL11.glRotatef(var1.pn, 0.0F, 0.0F, 1.0F);
         GlStateManager.E(0.0, 0.0, var27 ? -0.08 : -0.04);
         if (var27 || var21.Cr().bmY != null) {
            if (var27) {
               if (!var1.aO) {
                  var1.po = (float)((double)var1.po + bYk);
               }
            } else if (!Double.isNaN(var1.gW) && !Double.isNaN(var1.gX) && !Double.isNaN(var1.gY) && var1.bes != null) {
               if (var1.aO) {
                  var1.po = 0.0F;
               } else {
                  var1.po = (float)((double)var1.po + bYk);
               }
            }

            GlStateManager.d(var1.po, 1.0F, 0.0F, 0.0F);
         }

         GlStateManager.e(1.0F, 1.0F, 1.0F, 1.0F);

         for (int var31 = 0; var31 < var29; var31++) {
            GlStateManager.KH();
            if (var25) {
               if (var31 > 0) {
                  float var18 = (bYi.nextFloat() * 2.0F - 1.0F) * 0.15F;
                  float var19 = (bYi.nextFloat() * 2.0F - 1.0F) * 0.15F;
                  float var20 = (bYi.nextFloat() * 2.0F - 1.0F) * 0.15F;
                  GlStateManager.j(var18, var19, var20);
               }

               var21.Cs().a(var22, var24);
               GlStateManager.KI();
            } else {
               var21.Cs().a(var22, var24);
               GlStateManager.KI();
               GlStateManager.j(0.0F, 0.0F, 0.05375F);
            }
         }

         GlStateManager.KI();
         GlStateManager.KF();
         GlStateManager.ul();
         d.BL().Cc().a(this.b(var1));
         d.BL().Cc().k(this.b(var1)).Ou();
      } else {
         ItemStack var10 = var1.YW();
         this.bYm.setSeed(187L);
         boolean var11 = false;
         if (this.O(var1)) {
            this.bXJ.aLn.k(this.b(var1)).f(false, false);
            var11 = true;
         }

         GlStateManager.KE();
         GlStateManager.e(516, 0.1F);
         GlStateManager.uk();
         GlStateManager.h(770, 771, 1, 0);
         GlStateManager.KH();
         IBakedModel var12 = this.bYl.Oe().M(var10);
         int var13 = this.a(var1, var2, var4, var6, var9, var12);

         for (int var14 = 0; var14 < var13; var14++) {
            if (var12.Ne()) {
               GlStateManager.KH();
               if (var14 > 0) {
                  float var15 = (this.bYm.nextFloat() * 2.0F - 1.0F) * 0.15F;
                  float var16 = (this.bYm.nextFloat() * 2.0F - 1.0F) * 0.15F;
                  float var17 = (this.bYm.nextFloat() * 2.0F - 1.0F) * 0.15F;
                  GlStateManager.j(var15, var16, var17);
               }

               GlStateManager.i(0.5F, 0.5F, 0.5F);
               var12.QZ().a(ItemCameraTransforms$TransformType.bUO);
               this.bYl.a(var10, var12);
               GlStateManager.KI();
            } else {
               GlStateManager.KH();
               var12.QZ().a(ItemCameraTransforms$TransformType.bUO);
               this.bYl.a(var10, var12);
               GlStateManager.KI();
               float var26 = var12.QZ().bUH.bVh.x;
               float var28 = var12.QZ().bUH.bVh.y;
               float var30 = var12.QZ().bUH.bVh.z;
               GlStateManager.j(0.0F * var26, 0.0F * var28, 0.046875F * var30);
            }
         }

         GlStateManager.KI();
         GlStateManager.KF();
         GlStateManager.ul();
         this.O(var1);
         if (var11) {
            this.bXJ.aLn.k(this.b(var1)).Ou();
         }

         super.a(var1, var2, var4, var6, var8, var9);
      }
   }

   protected ResourceLocation b(i var1) {
      return TextureMap.cdc;
   }
}
