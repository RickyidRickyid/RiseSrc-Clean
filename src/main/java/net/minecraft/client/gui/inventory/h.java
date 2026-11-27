package net.minecraft.client.gui.inventory;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.inventory.ab;
import net.minecraft.util.ResourceLocation;

public class h extends i {
   private static final ResourceLocation bzz = new ResourceLocation("textures/gui/container/generic_54.png");
   private final ab bzA;
   private final ab bzB;
   private final int bzC;

   public h(ab var1, ab var2) {
      super(new net.minecraft.inventory.h(var1, var2, net.minecraft.client.d.BL().bki));
      this.bzA = var1;
      this.bzB = var2;
      this.allowUserInput = false;
      short var3 = 222;
      byte var4 = 114;
      this.bzC = var2.Zu() / 9;
      this.bzF = 114 + this.bzC * 18;
   }

   @Override
   protected void u(int var1, int var2) {
      this.fontRendererObj.a(this.bzB.yJ().asc(), 8.0, 6.0, 4210752);
      this.fontRendererObj.a(this.bzA.yJ().asc(), 8.0, (double)(this.bzF - 96 + 2), 4210752);
   }

   @Override
   protected void b(float var1, int var2, int var3) {
      GlStateManager.e(1.0F, 1.0F, 1.0F, 1.0F);
      aHu.Cc().a(bzz);
      int var4 = (this.width - this.bzE) / 2;
      int var5 = (this.height - this.bzF) / 2;
      this.drawTexturedModalRect((float)var4, var5, 0, 0, this.bzE, this.bzC * 18 + 17);
      this.drawTexturedModalRect((float)var4, var5 + this.bzC * 18 + 17, 0, 126, this.bzE, 96);
   }
}
