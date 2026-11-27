package net.minecraft.client.gui.inventory;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.inventory.ab;
import net.minecraft.tileentity.y;
import net.minecraft.util.ResourceLocation;

public class p extends i {
   private static final ResourceLocation bAy = new ResourceLocation("textures/gui/container/furnace.png");
   private final net.minecraft.entity.player.g bAz;
   private final ab bAA;

   public p(net.minecraft.entity.player.g var1, ab var2) {
      super(new net.minecraft.inventory.n(var1, var2));
      this.bAz = var1;
      this.bAA = var2;
   }

   @Override
   protected void u(int var1, int var2) {
      String var3 = this.bAA.yJ().asc();
      this.fontRendererObj.a(var3, (double)(this.bzE / 2 - this.fontRendererObj.bQ(var3) / 2), 6.0, 4210752);
      this.fontRendererObj.a(this.bAz.yJ().asc(), 8.0, (double)(this.bzF - 96 + 2), 4210752);
   }

   @Override
   protected void b(float var1, int var2, int var3) {
      GlStateManager.e(1.0F, 1.0F, 1.0F, 1.0F);
      aHu.Cc().a(bAy);
      int var4 = (this.width - this.bzE) / 2;
      int var5 = (this.height - this.bzF) / 2;
      this.drawTexturedModalRect((float)var4, var5, 0, 0, this.bzE, this.bzF);
      if (y.e(this.bAA)) {
         int var6 = this.ch(13);
         this.drawTexturedModalRect((float)(var4 + 56), var5 + 36 + 12 - var6, 176, 12 - var6, 14, var6 + 1);
      }

      int var7 = this.cg(24);
      this.drawTexturedModalRect((float)(var4 + 79), var5 + 34, 176, 14, var7 + 1, 16);
   }

   private int cg(int var1) {
      int var2 = this.bAA.cx(2);
      int var3 = this.bAA.cx(3);
      return var3 != 0 && var2 != 0 ? var2 * var1 / var3 : 0;
   }

   private int ch(int var1) {
      int var2 = this.bAA.cx(1);
      if (var2 == 0) {
         var2 = 200;
      }

      return this.bAA.cx(0) * var1 / var2;
   }
}
