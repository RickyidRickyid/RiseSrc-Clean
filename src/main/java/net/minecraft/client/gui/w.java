package net.minecraft.client.gui;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

class w extends cl {
   public int bqM;

   public w(u var1) {
      super(u.aHu, var1.width, var1.height, 80, var1.height - 37, 24);
      this.bqN = var1;
      this.bqM = -1;
   }

   private void a(int var1, int var2, Item var3, int var4) {
      this.v(var1 + 1, var2 + 1);
      GlStateManager.KE();
      RenderHelper.LT();
      this.bqN.itemRender.a(new ItemStack(var3, 1, var4), (double)(var1 + 2), (double)(var2 + 2));
      RenderHelper.LR();
      GlStateManager.KF();
   }

   private void v(int var1, int var2) {
      this.c(var1, var2, 0, 0);
   }

   private void c(int var1, int var2, int var3, int var4) {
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
      return u.bqA.size();
   }

   @Override
   protected void elementClicked(int var1, boolean var2, int var3, int var4) {
      this.bqM = var1;
      this.bqN.Fe();
      this.bqN.bqH.bX(u.bqA.get(this.bqN.bqF.bqM).bqL);
   }

   @Override
   protected boolean isSelected(int var1) {
      return var1 == this.bqM;
   }

   @Override
   protected void drawBackground() {
   }

   @Override
   protected void drawSlot(int var1, int var2, int var3, int var4, int var5, int var6) {
      v var7 = u.bqA.get(var1);
      this.a(var2, var3, var7.bqI, var7.bqJ);
      this.bqN.fontRendererObj.a(var7.bqK, (double)(var2 + 18 + 5), (double)(var3 + 6), 16777215);
   }
}
