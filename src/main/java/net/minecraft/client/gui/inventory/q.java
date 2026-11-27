package net.minecraft.client.gui.inventory;

import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.InventoryEffectRenderer;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.resources.I18n;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;

public class q extends InventoryEffectRenderer {
   private float bAB;
   private float bAC;

   public q(EntityPlayer var1) {
      super(var1.cLp);
      this.allowUserInput = true;
   }

   @Override
   public void updateScreen() {
      if (aHu.bjS.Ij()) {
         aHu.a(new j(aHu.bki));
      }

      this.Hq();
   }

   @Override
   public void initGui() {
      this.buttonList.clear();
      if (aHu.bjS.Ij()) {
         aHu.a(new j(aHu.bki));
      } else {
         super.initGui();
      }
   }

   @Override
   protected void u(int var1, int var2) {
      this.fontRendererObj.a(I18n.b("container.crafting"), 86.0, 16.0, 4210752);
   }

   @Override
   public void drawScreen(int var1, int var2, float var3) {
      super.drawScreen(var1, var2, var3);
      this.bAB = (float)var1;
      this.bAC = (float)var2;
   }

   @Override
   protected void b(float var1, int var2, int var3) {
      GlStateManager.e(1.0F, 1.0F, 1.0F, 1.0F);
      aHu.Cc().a(bzD);
      int var4 = this.bzH;
      int var5 = this.bzI;
      this.drawTexturedModalRect((float)var4, var5, 0, 0, this.bzE, this.bzF);
      a(var4 + 51, var5 + 75, 30, (float)(var4 + 51) - this.bAB, (float)(var5 + 75 - 50) - this.bAC, aHu.bki);
   }

   public static void a(int var0, int var1, int var2, float var3, float var4, EntityLivingBase var5) {
      GlStateManager.Kn();
      GlStateManager.KH();
      GlStateManager.j((float)var0, (float)var1, 50.0F);
      GlStateManager.i((float)(-var2), (float)var2, (float)var2);
      GlStateManager.d(180.0F, 0.0F, 0.0F, 1.0F);
      float var6 = var5.cxY;
      float var7 = var5.pn;
      float var8 = var5.po;
      float var9 = var5.cya;
      float var10 = var5.pp;
      GlStateManager.d(135.0F, 0.0F, 1.0F, 0.0F);
      RenderHelper.LS();
      GlStateManager.d(-135.0F, 0.0F, 1.0F, 0.0F);
      GlStateManager.d(-((float)Math.atan((double)(var4 / 40.0F))) * 20.0F, 1.0F, 0.0F, 0.0F);
      var5.cxY = (float)Math.atan((double)(var3 / 40.0F)) * 20.0F;
      var5.pn = (float)Math.atan((double)(var3 / 40.0F)) * 40.0F;
      var5.po = -((float)Math.atan((double)(var4 / 40.0F))) * 20.0F;
      var5.pp = var5.pn;
      var5.cya = var5.pn;
      GlStateManager.j(0.0F, 0.0F, 0.0F);
      RenderManager var11 = net.minecraft.client.d.BL().Cr();
      var11.aC(180.0F);
      var11.at(false);
      var11.e(var5, 0.0, 0.0, 0.0, 0.0F, 1.0F);
      var11.at(true);
      var5.cxY = var6;
      var5.pn = var7;
      var5.po = var8;
      var5.cya = var9;
      var5.pp = var10;
      GlStateManager.KI();
      RenderHelper.LR();
      GlStateManager.KF();
      GlStateManager.cN(OpenGlHelper.bQh);
      GlStateManager.KA();
      GlStateManager.cN(OpenGlHelper.bQg);
   }

   @Override
   protected void actionPerformed(GuiButton var1) {
      if (var1.id == 0) {
         aHu.a(new net.minecraft.client.gui.achievement.b(this, aHu.bki.Ej()));
      }

      if (var1.id == 1) {
         aHu.a(new net.minecraft.client.gui.achievement.c(this, aHu.bki.Ej()));
      }
   }
}
