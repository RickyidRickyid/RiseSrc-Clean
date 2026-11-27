package net.minecraft.client.gui.inventory;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.inventory.ab;
import net.minecraft.util.ResourceLocation;

public class r extends i {
   private static final ResourceLocation bAD = new ResourceLocation("textures/gui/container/horse.png");
   private static final net.minecraft.client.d bAE = net.minecraft.client.d.BL();
   private final ab bAF;
   private final ab bAG;
   private final net.minecraft.entity.passive.f bAH;
   private float bAI;
   private float bAJ;

   public r(ab var1, ab var2, net.minecraft.entity.passive.f var3) {
      super(new net.minecraft.inventory.p(var1, var2, var3, net.minecraft.client.d.BL().bki));
      this.bAF = var1;
      this.bAG = var2;
      this.bAH = var3;
      this.allowUserInput = false;
   }

   @Override
   protected void u(int var1, int var2) {
      this.fontRendererObj.a(this.bAG.yJ().asc(), 8.0, 6.0, 4210752);
      this.fontRendererObj.a(this.bAF.yJ().asc(), 8.0, (double)(this.bzF - 96 + 2), 4210752);
   }

   @Override
   protected void b(float var1, int var2, int var3) {
      GlStateManager.e(1.0F, 1.0F, 1.0F, 1.0F);
      bAE.Cc().a(bAD);
      int var4 = (this.width - this.bzE) / 2;
      int var5 = (this.height - this.bzF) / 2;
      this.drawTexturedModalRect((float)var4, var5, 0, 0, this.bzE, this.bzF);
      if (this.bAH.aaQ()) {
         this.drawTexturedModalRect((float)(var4 + 79), var5 + 17, 0, this.bzF, 90, 54);
      }

      if (this.bAH.abn()) {
         this.drawTexturedModalRect((float)(var4 + 7), var5 + 35, 0, this.bzF + 54, 18, 18);
      }

      q.a(var4 + 51, var5 + 60, 17, (float)(var4 + 51) - this.bAI, (float)(var5 + 75 - 50) - this.bAJ, this.bAH);
   }

   @Override
   public void drawScreen(int var1, int var2, float var3) {
      this.bAI = (float)var1;
      this.bAJ = (float)var2;
      super.drawScreen(var1, var2, var3);
   }
}
