package net.minecraft.client.gui;

import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.resources.I18n;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

class l extends cl {
   public int bpa;

   public l(k var1) {
      super(k.aHu, var1.width, var1.height, 43, var1.height - 60, 24);
      this.bpb = var1;
      this.bpa = -1;
   }

   private void a(int var1, int var2, ItemStack var3) {
      this.t(var1 + 1, var2 + 1);
      GlStateManager.KE();
      if (var3 != null && var3.bP() != null) {
         RenderHelper.LT();
         this.bpb.itemRender.a(var3, (double)(var1 + 2), (double)(var2 + 2));
         RenderHelper.LR();
      }

      GlStateManager.KF();
   }

   private void t(int var1, int var2) {
      this.b(var1, var2, 0, 0);
   }

   private void b(int var1, int var2, int var3, int var4) {
      GlStateManager.e(1.0F, 1.0F, 1.0F, 1.0F);
      this.mc.Cc().a(Gui.statIcons);
      float var5 = 0.0078125F;
      byte var6 = 18;
      Tessellator var7 = Tessellator.LU();
      WorldRenderer var8 = var7.LV();
      var8.a(7, DefaultVertexFormats.cfe);
      var8.H((double)var1, (double)(var2 + 18), (double)Gui.zLevel).s((double)((float)var3 * 0.0078125F), (double)((float)(var4 + 18) * 0.0078125F)).Mj();
      var8.H((double)(var1 + 18), (double)(var2 + 18), (double)Gui.zLevel)
         .s((double)((float)(var3 + 18) * 0.0078125F), (double)((float)(var4 + 18) * 0.0078125F))
         .Mj();
      var8.H((double)(var1 + 18), (double)var2, (double)Gui.zLevel).s((double)((float)(var3 + 18) * 0.0078125F), (double)((float)var4 * 0.0078125F)).Mj();
      var8.H((double)var1, (double)var2, (double)Gui.zLevel).s((double)((float)var3 * 0.0078125F), (double)((float)var4 * 0.0078125F)).Mj();
      var7.qu();
   }

   @Override
   protected int getSize() {
      return this.bpb.boS.ayX().size();
   }

   @Override
   protected void elementClicked(int var1, boolean var2, int var3, int var4) {
      this.bpa = var1;
      this.bpb.EO();
   }

   @Override
   protected boolean isSelected(int var1) {
      return var1 == this.bpa;
   }

   @Override
   protected void drawBackground() {
   }

   @Override
   protected void drawSlot(int var1, int var2, int var3, int var4, int var5, int var6) {
      net.minecraft.world.gen.k var7 = this.bpb.boS.ayX().get(this.bpb.boS.ayX().size() - var1 - 1);
      IBlockState var8 = var7.azb();
      Block var9 = var8.dg();
      Item var10 = Item.I(var9);
      ItemStack var11 = var9 != Blocks.cOs && var10 != null ? new ItemStack(var10, 1, var9.c(var8)) : null;
      String var12 = var11 == null ? "Air" : var10.at(var11);
      if (var10 == null) {
         if (var9 == Blocks.cOB || var9 == Blocks.cOA) {
            var10 = Items.cTR;
         } else if (var9 == Blocks.cOD || var9 == Blocks.cOC) {
            var10 = Items.cTS;
         }

         if (var10 != null) {
            var11 = new ItemStack(var10, 1, var9.c(var8));
            var12 = var9.yn();
         }
      }

      this.a(var2, var3, var11);
      this.bpb.fontRendererObj.a(var12, (double)(var2 + 18 + 5), (double)(var3 + 3), 16777215);
      String var13;
      if (var1 == 0) {
         var13 = I18n.b("createWorld.customize.flat.layer.top", var7.aza());
      } else if (var1 == this.bpb.boS.ayX().size() - 1) {
         var13 = I18n.b("createWorld.customize.flat.layer.bottom", var7.aza());
      } else {
         var13 = I18n.b("createWorld.customize.flat.layer", var7.aza());
      }

      this.bpb.fontRendererObj.a(var13, (double)(var2 + 2 + 213 - this.bpb.fontRendererObj.bQ(var13)), (double)(var3 + 3), 16777215);
   }

   @Override
   protected int getScrollBarX() {
      return this.width - 70;
   }
}
