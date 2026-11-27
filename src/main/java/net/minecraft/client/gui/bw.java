package net.minecraft.client.gui;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.util.ResourceLocation;

class bw extends cl {
   public int bvq;

   public bw(bu var1) {
      super(bu.aHu, var1.width, var1.height, 80, var1.height - 32, 38);
      this.bvr = var1;
      this.bvq = -1;
   }

   @Override
   protected int getSize() {
      return bu.bvf.size();
   }

   @Override
   protected void elementClicked(int var1, boolean var2, int var3, int var4) {
      this.bvq = var1;
      this.bvr.Gr();
      this.bvr.bvi.bX(bu.bvf.get(this.bvr.bvg.bvq).bvp.toString());
   }

   @Override
   protected boolean isSelected(int var1) {
      return var1 == this.bvq;
   }

   @Override
   protected void drawBackground() {
   }

   private void a(int var1, int var2, ResourceLocation var3) {
      int var4 = var1 + 5;
      this.bvr.drawHorizontalLine(var4 - 1, var4 + 32, var2 - 1, -2039584);
      this.bvr.drawHorizontalLine(var4 - 1, var4 + 32, var2 + 32, -6250336);
      this.bvr.drawVerticalLine(var4 - 1, var2 - 1, var2 + 32, -2039584);
      this.bvr.drawVerticalLine(var4 + 32, var2 - 1, var2 + 32, -6250336);
      GlStateManager.e(1.0F, 1.0F, 1.0F, 1.0F);
      this.mc.Cc().a(var3);
      byte var5 = 32;
      byte var6 = 32;
      Tessellator var7 = Tessellator.LU();
      WorldRenderer var8 = var7.LV();
      var8.a(7, DefaultVertexFormats.cfe);
      var8.H((double)(var4 + 0), (double)(var2 + 32), 0.0).s(0.0, 1.0).Mj();
      var8.H((double)(var4 + 32), (double)(var2 + 32), 0.0).s(1.0, 1.0).Mj();
      var8.H((double)(var4 + 32), (double)(var2 + 0), 0.0).s(1.0, 0.0).Mj();
      var8.H((double)(var4 + 0), (double)(var2 + 0), 0.0).s(0.0, 0.0).Mj();
      var7.qu();
   }

   @Override
   protected void drawSlot(int var1, int var2, int var3, int var4, int var5, int var6) {
      bv var7 = bu.bvf.get(var1);
      this.a(var2, var3, var7.bvo);
      this.bvr.fontRendererObj.a(var7.bvn, (double)(var2 + 32 + 10), (double)(var3 + 14), 16777215);
   }
}
