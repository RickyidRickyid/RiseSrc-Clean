package net.minecraft.client.gui;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.ResourceLocation;

public class y extends net.minecraft.client.gui.inventory.i {
   private static final ResourceLocation bqP = new ResourceLocation("textures/gui/container/hopper.png");
   private final net.minecraft.inventory.ab bqQ;
   private final net.minecraft.inventory.ab bqR;

   public y(net.minecraft.entity.player.g var1, net.minecraft.inventory.ab var2) {
      super(new net.minecraft.inventory.o(var1, var2, net.minecraft.client.d.BL().bki));
      this.bqQ = var1;
      this.bqR = var2;
      this.allowUserInput = false;
      this.bzF = 133;
   }

   @Override
   protected void u(int var1, int var2) {
      this.fontRendererObj.a(this.bqR.yJ().asc(), 8.0, 6.0, 4210752);
      this.fontRendererObj.a(this.bqQ.yJ().asc(), 8.0, (double)(this.bzF - 96 + 2), 4210752);
   }

   @Override
   protected void b(float var1, int var2, int var3) {
      GlStateManager.e(1.0F, 1.0F, 1.0F, 1.0F);
      aHu.Cc().a(bqP);
      int var4 = (this.width - this.bzE) / 2;
      int var5 = (this.height - this.bzF) / 2;
      this.drawTexturedModalRect((float)var4, var5, 0, 0, this.bzE, this.bzF);
   }
}
