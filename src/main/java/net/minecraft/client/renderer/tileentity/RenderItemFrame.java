package net.minecraft.client.renderer.tileentity;

import hackclient.rise.RiseFontRenderer;
import net.minecraft.client.d;
import net.minecraft.client.entity.c;
import net.minecraft.client.renderer.BlockRendererDispatcher;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms$TransformType;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderItem;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureCompass;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.resources.model.IBakedModel;
import net.minecraft.client.resources.model.ModelManager;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.i;
import net.minecraft.entity.item.j;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.bo;
import net.minecraft.item.ci;
import net.minecraft.src.a;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.b;
import net.minecraft.util.bt;
import net.minecraft.world.storage.f;
import net.optifine.reflect.g;
import net.optifine.shaders.ah;
import org.lwjgl.opengl.GL11;

public class RenderItemFrame extends Render<j> {
   private static final ResourceLocation cdG = new ResourceLocation("textures/map/map_background.png");
   private final d cdH = d.BL();
   private final ModelResourceLocation cdI = new ModelResourceLocation("item_frame", "normal");
   private final ModelResourceLocation cdJ = new ModelResourceLocation("item_frame", "map");
   private final RenderItem cdK;
   private static double cdL = 4096.0;

   public RenderItemFrame(RenderManager var1, RenderItem var2) {
      super(var1);
      this.cdK = var2;
   }

   public void a(j var1, double var2, double var4, double var6, float var8, float var9) {
      GlStateManager.KH();
      b var10 = var1.Vz();
      double var11 = (double)var10.xf() - var1.gW + var2;
      double var13 = (double)var10.xg() - var1.gX + var4;
      double var15 = (double)var10.xj() - var1.gY + var6;
      GlStateManager.E(var11 + 0.5, var13 + 0.5, var15 + 0.5);
      GlStateManager.d(180.0F - var1.pn, 0.0F, 1.0F, 0.0F);
      this.bXJ.aLn.a(TextureMap.cdc);
      BlockRendererDispatcher var17 = this.cdH.Cq();
      ModelManager var18 = var17.JK().JH();
      IBakedModel var19;
      if (var1.Zf() != null && var1.Zf().bP() == Items.cUx) {
         var19 = var18.a(this.cdJ);
      } else {
         var19 = var18.a(this.cdI);
      }

      GlStateManager.KH();
      GlStateManager.j(-0.5F, -0.5F, -0.5F);
      var17.JL().a(var19, 1.0F, 1.0F, 1.0F, 1.0F);
      GlStateManager.KI();
      GlStateManager.j(0.0F, 0.0F, 0.4375F);
      this.b(var1);
      GlStateManager.KI();
      this.a(var1, var2 + (double)((float)var1.cwT.att() * 0.3F), var4 - 0.25, var6 + (double)((float)var1.cwT.atv() * 0.3F));
   }

   protected ResourceLocation a(j var1) {
      return null;
   }

   private void b(j var1) {
      ItemStack var2 = var1.Zf();
      if (var2 != null) {
         if (!this.c(var1)) {
            return;
         }

         if (!a.drx) {
            c var3 = this.cdH.bki;
            double var4 = var1.O(var3.gW, var3.gX, var3.gY);
            if (var4 > 4096.0) {
               return;
            }
         }

         i var12 = new i(var1.bes, 0.0, 0.0, 0.0, var2);
         Item var13 = var12.YW().bP();
         var12.YW().dap = 1;
         var12.cFM = 0.0F;
         GlStateManager.KH();
         GlStateManager.Km();
         int var5 = var1.Zg();
         if (var13 instanceof bo) {
            var5 = var5 % 4 * 2;
         }

         GlStateManager.d((float)var5 * 360.0F / 8.0F, 0.0F, 0.0F, 1.0F);
         if (!g.a(g.etX, var1, this)) {
            if (var13 instanceof bo) {
               this.bXJ.aLn.a(cdG);
               GlStateManager.d(180.0F, 0.0F, 0.0F, 1.0F);
               float var14 = 0.0078125F;
               GlStateManager.i(0.0078125F, 0.0078125F, 0.0078125F);
               GlStateManager.j(-64.0F, -64.0F, 0.0F);
               f var15 = Items.cUx.a(var12.YW(), var1.bes);
               GlStateManager.j(0.0F, 0.0F, -1.0F);
               if (var15 != null) {
                  this.cdH.bkr.Kb().a(var15, true);
               }
            } else {
               TextureAtlasSprite var6 = null;
               if (var13 == Items.cUk) {
                  var6 = this.cdH.Cg().dt(TextureCompass.ccT);
                  this.cdH.Cc().a(TextureMap.cdc);
                  if (var6 instanceof TextureCompass var7) {
                     double var8 = var7.ccR;
                     double var10 = var7.ccS;
                     var7.ccR = 0.0;
                     var7.ccS = 0.0;
                     var7.a(var1.bes, var1.gW, var1.gY, (double)bt.bN((float)(180 + var1.cwT.atm() * 90)), false, true);
                     var7.ccR = var8;
                     var7.ccS = var10;
                  } else {
                     var6 = null;
                  }
               }

               GlStateManager.i(0.5F, 0.5F, 0.5F);
               if (!this.cdK.Q(var12.YW()) || var13 instanceof ci) {
                  GlStateManager.d(180.0F, 0.0F, 1.0F, 0.0F);
               }

               GlStateManager.Ki();
               RenderHelper.LS();
               this.cdK.a(var12.YW(), ItemCameraTransforms$TransformType.bUP);
               RenderHelper.LR();
               GlStateManager.Kj();
               if (var6 != null && var6.OR() > 0) {
                  var6.OP();
               }
            }
         }

         GlStateManager.Kl();
         GlStateManager.KI();
      }
   }

   protected void a(j var1, double var2, double var4, double var6) {
      if (d.BH() && var1.Zf() != null && var1.Zf().aeZ() && this.bXJ.bkk == var1) {
         float var8 = 1.6F;
         float var9 = 0.02666667F;
         double var10 = var1.U(this.bXJ.bZb);
         float var12 = var1.isSneaking() ? 32.0F : 64.0F;
         if (var10 < (double)(var12 * var12)) {
            String var13 = var1.Zf().getDisplayName();
            if (var1.isSneaking()) {
               RiseFontRenderer var14 = this.NZ();
               GlStateManager.KH();
               GlStateManager.j((float)var2 + 0.0F, (float)var4 + var1.height + 0.5F, (float)var6);
               GL11.glNormal3f(0.0F, 1.0F, 0.0F);
               GlStateManager.d(-this.bXJ.bZc, 0.0F, 1.0F, 0.0F);
               GlStateManager.d(this.bXJ.bZd, 1.0F, 0.0F, 0.0F);
               GlStateManager.i(-0.02666667F, -0.02666667F, 0.02666667F);
               GlStateManager.Km();
               GlStateManager.j(0.0F, 9.374999F, 0.0F);
               GlStateManager.ao(false);
               GlStateManager.uk();
               GlStateManager.R(770, 771);
               Tessellator var15 = Tessellator.LU();
               WorldRenderer var16 = var15.LV();
               int var17 = var14.bQ(var13) / 2;
               GlStateManager.KA();
               var16.a(7, DefaultVertexFormats.cfd);
               var16.H((double)(-var17 - 1), -1.0, 0.0).g(0.0F, 0.0F, 0.0F, 0.25F).Mj();
               var16.H((double)(-var17 - 1), 8.0, 0.0).g(0.0F, 0.0F, 0.0F, 0.25F).Mj();
               var16.H((double)(var17 + 1), 8.0, 0.0).g(0.0F, 0.0F, 0.0F, 0.25F).Mj();
               var16.H((double)(var17 + 1), -1.0, 0.0).g(0.0F, 0.0F, 0.0F, 0.25F).Mj();
               var15.qu();
               GlStateManager.Kz();
               GlStateManager.ao(true);
               var14.a(var13, (double)(-var14.bQ(var13) / 2), 0.0, 553648127);
               GlStateManager.Kl();
               GlStateManager.ul();
               GlStateManager.e(1.0F, 1.0F, 1.0F, 1.0F);
               GlStateManager.KI();
            } else {
               this.a(var1, var13, var2, var4, var6);
            }
         }
      }
   }

   private boolean c(j var1) {
      if (ah.eBu) {
         return false;
      } else if (!a.drx) {
         Entity var2 = this.cdH.Co();
         double var3 = var1.O(var2.gW, var2.gX, var2.gY);
         return !(var3 > cdL);
      } else {
         return true;
      }
   }

   public static void Pp() {
      d var0 = a.BL();
      double var1 = (double)a.F(var0.aLB.clt, 1.0F, 120.0F);
      double var3 = Math.max(6.0 * (double)var0.bjY / var1, 16.0);
      cdL = var3 * var3;
   }
}
