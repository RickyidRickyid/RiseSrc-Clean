package net.minecraft.client.renderer.entity.layers;

import net.minecraft.client.d;
import net.minecraft.client.model.ae;
import net.minecraft.client.model.ag;
import net.minecraft.client.renderer.BlockRendererDispatcher;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderMooshroom;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.entity.passive.i;
import net.minecraft.init.Blocks;
import net.minecraft.src.a;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.bt;

public class LayerMooshroomMushroom implements LayerRenderer<i> {
   private final RenderMooshroom cbh;
   private final ag cbi;
   private static final ResourceLocation cbj = new ResourceLocation("textures/entity/cow/mushroom_red.png");
   private static boolean cbk = false;

   public static void jR() {
      cbk = a.F(cbj);
   }

   public LayerMooshroomMushroom(RenderMooshroom var1) {
      this.cbh = var1;
      this.cbi = new ag(this.cbh.caj);
      this.cbi.F(16, 16);
      this.cbi.bFa = -6.0F;
      this.cbi.bFc = -8.0F;
      this.cbi.bFe = bt.dCj / 4.0F;
      int[][] var2 = new int[][]{null, null, {16, 16, 0, 0}, {16, 16, 0, 0}, null, null};
      this.cbi.a(var2, 0.0F, 0.0F, 10.0F, 20.0F, 16.0F, 0.0F, 0.0F);
      int[][] var3 = new int[][]{null, null, null, null, {16, 16, 0, 0}, {16, 16, 0, 0}};
      this.cbi.a(var3, 10.0F, 0.0F, 0.0F, 0.0F, 16.0F, 20.0F, 0.0F);
   }

   public void a(i var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      if (!var1.Vl() && !var1.isInvisible()) {
         BlockRendererDispatcher var9 = d.BL().Cq();
         if (cbk) {
            this.cbh.a(cbj);
         } else {
            this.cbh.a(TextureMap.cdc);
         }

         GlStateManager.Kt();
         GlStateManager.cL(1028);
         GlStateManager.KH();
         GlStateManager.i(1.0F, -1.0F, 1.0F);
         GlStateManager.j(0.2F, 0.35F, 0.5F);
         GlStateManager.d(42.0F, 0.0F, 1.0F, 0.0F);
         GlStateManager.KH();
         GlStateManager.j(-0.5F, -0.5F, 0.5F);
         if (cbk) {
            this.cbi.aa(0.0625F);
         } else {
            var9.a(Blocks.cPi.yz(), 1.0F);
         }

         GlStateManager.KI();
         GlStateManager.KH();
         GlStateManager.j(0.1F, 0.0F, -0.6F);
         GlStateManager.d(42.0F, 0.0F, 1.0F, 0.0F);
         GlStateManager.j(-0.5F, -0.5F, 0.5F);
         if (cbk) {
            this.cbi.aa(0.0625F);
         } else {
            var9.a(Blocks.cPi.yz(), 1.0F);
         }

         GlStateManager.KI();
         GlStateManager.KI();
         GlStateManager.KH();
         ((ae)this.cbh.NW()).bCE.ac(0.0625F);
         GlStateManager.i(1.0F, -1.0F, 1.0F);
         GlStateManager.j(0.0F, 0.7F, -0.2F);
         GlStateManager.d(12.0F, 0.0F, 1.0F, 0.0F);
         GlStateManager.j(-0.5F, -0.5F, 0.5F);
         if (cbk) {
            this.cbi.aa(0.0625F);
         } else {
            var9.a(Blocks.cPi.yz(), 1.0F);
         }

         GlStateManager.KI();
         GlStateManager.cL(1029);
         GlStateManager.Ku();
      }
   }

   @Override
   public boolean Ot() {
      return true;
   }
}
