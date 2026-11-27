package net.minecraft.client.gui.inventory;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.inventory.ab;
import net.minecraft.util.ResourceLocation;

public class g extends i {
   private static final ResourceLocation bzw = new ResourceLocation("textures/gui/container/brewing_stand.png");
   private final net.minecraft.entity.player.g bzx;
   private final ab bzy;

   public g(net.minecraft.entity.player.g var1, ab var2) {
      super(new net.minecraft.inventory.e(var1, var2));
      this.bzx = var1;
      this.bzy = var2;
   }

   @Override
   protected void u(int var1, int var2) {
      String var3 = this.bzy.yJ().asc();
      this.fontRendererObj.a(var3, (double)(this.bzE / 2 - this.fontRendererObj.bQ(var3) / 2), 6.0, 4210752);
      this.fontRendererObj.a(this.bzx.yJ().asc(), 8.0, (double)(this.bzF - 96 + 2), 4210752);
   }

   @Override
   protected void b(float var1, int var2, int var3) {
      GlStateManager.e(1.0F, 1.0F, 1.0F, 1.0F);
      aHu.Cc().a(bzw);
      int var4 = (this.width - this.bzE) / 2;
      int var5 = (this.height - this.bzF) / 2;
      this.drawTexturedModalRect((float)var4, var5, 0, 0, this.bzE, this.bzF);
      int var6 = this.bzy.cx(0);
      if (var6 > 0) {
         int var7 = (int)(28.0F * (1.0F - (float)var6 / 400.0F));
         if (var7 > 0) {
            this.drawTexturedModalRect((float)(var4 + 97), var5 + 16, 176, 0, 9, var7);
         }

         int var8 = var6 / 2 % 7;
         switch (var8) {
            case 0:
               var7 = 29;
               break;
            case 1:
               var7 = 24;
               break;
            case 2:
               var7 = 20;
               break;
            case 3:
               var7 = 16;
               break;
            case 4:
               var7 = 11;
               break;
            case 5:
               var7 = 6;
               break;
            case 6:
               var7 = 0;
         }

         if (var7 > 0) {
            this.drawTexturedModalRect((float)(var4 + 65), var5 + 14 + 29 - var7, 185, 29 - var7, 12, var7);
         }
      }
   }
}
