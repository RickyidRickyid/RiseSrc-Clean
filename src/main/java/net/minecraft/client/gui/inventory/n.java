package net.minecraft.client.gui.inventory;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.inventory.ab;
import net.minecraft.util.ResourceLocation;

public class n extends i {
   private static final ResourceLocation bAt = new ResourceLocation("textures/gui/container/dispenser.png");
   private final net.minecraft.entity.player.g bAu;
   public ab bAv;

   public n(net.minecraft.entity.player.g var1, ab var2) {
      super(new net.minecraft.inventory.i(var1, var2));
      this.bAu = var1;
      this.bAv = var2;
   }

   @Override
   protected void u(int var1, int var2) {
      String var3 = this.bAv.yJ().asc();
      this.fontRendererObj.a(var3, (double)(this.bzE / 2 - this.fontRendererObj.bQ(var3) / 2), 6.0, 4210752);
      this.fontRendererObj.a(this.bAu.yJ().asc(), 8.0, (double)(this.bzF - 96 + 2), 4210752);
   }

   @Override
   protected void b(float var1, int var2, int var3) {
      GlStateManager.e(1.0F, 1.0F, 1.0F, 1.0F);
      aHu.Cc().a(bAt);
      int var4 = (this.width - this.bzE) / 2;
      int var5 = (this.height - this.bzF) / 2;
      this.drawTexturedModalRect((float)var4, var5, 0, 0, this.bzE, this.bzF);
   }
}
