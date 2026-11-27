package net.minecraft.client.gui;

import io.netty.buffer.Unpooled;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.resources.I18n;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraft.village.b;
import net.minecraft.world.World;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ao extends net.minecraft.client.gui.inventory.i {
   private static final Logger bsT = LogManager.getLogger();
   static final ResourceLocation bsU = new ResourceLocation("textures/gui/container/villager.png");
   private final net.minecraft.entity.ae bsV;
   private ap bsW;
   private ap bsX;
   private int bsY;
   private final net.minecraft.util.ba bsZ;

   public ao(net.minecraft.entity.player.g var1, net.minecraft.entity.ae var2, World var3) {
      super(new net.minecraft.inventory.s(var1, var2, var3));
      this.bsV = var2;
      this.bsZ = var2.yJ();
   }

   @Override
   public void initGui() {
      super.initGui();
      int var1 = (this.width - this.bzE) / 2;
      int var2 = (this.height - this.bzF) / 2;
      this.buttonList.add(this.bsW = new ap(1, var1 + 120 + 27, var2 + 24 - 1, true));
      this.buttonList.add(this.bsX = new ap(2, var1 + 36 - 19, var2 + 24 - 1, false));
      this.bsW.enabled = false;
      this.bsX.enabled = false;
   }

   @Override
   protected void u(int var1, int var2) {
      String var3 = this.bsZ.asc();
      this.fontRendererObj.a(var3, (double)(this.bzE / 2 - this.fontRendererObj.bQ(var3) / 2), 6.0, 4210752);
      this.fontRendererObj.a(I18n.b("container.inventory"), 8.0, (double)(this.bzF - 96 + 2), 4210752);
   }

   @Override
   public void updateScreen() {
      super.updateScreen();
      b var1 = this.bsV.t(aHu.bki);
      if (var1 != null) {
         this.bsW.enabled = this.bsY < var1.size() - 1;
         this.bsX.enabled = this.bsY > 0;
      }
   }

   @Override
   protected void actionPerformed(GuiButton var1) {
      boolean var2 = false;
      if (var1 == this.bsW) {
         this.bsY++;
         b var3 = this.bsV.t(aHu.bki);
         if (var3 != null && this.bsY >= var3.size()) {
            this.bsY = var3.size() - 1;
         }

         var2 = true;
      } else if (var1 == this.bsX) {
         this.bsY--;
         if (this.bsY < 0) {
            this.bsY = 0;
         }

         var2 = true;
      }

      if (var2) {
         ((net.minecraft.inventory.s)this.bzG).fP(this.bsY);
         net.minecraft.network.ak var4 = new net.minecraft.network.ak(Unpooled.buffer());
         var4.writeInt(this.bsY);
         aHu.BG().u(new net.minecraft.network.play.client.ab("MC|TrSel", var4));
      }
   }

   @Override
   protected void b(float var1, int var2, int var3) {
      GlStateManager.e(1.0F, 1.0F, 1.0F, 1.0F);
      aHu.Cc().a(bsU);
      int var4 = (this.width - this.bzE) / 2;
      int var5 = (this.height - this.bzF) / 2;
      this.drawTexturedModalRect((float)var4, var5, 0, 0, this.bzE, this.bzF);
      b var6 = this.bsV.t(aHu.bki);
      if (var6 != null && !var6.isEmpty()) {
         int var7 = this.bsY;
         if (var7 < 0 || var7 >= var6.size()) {
            return;
         }

         net.minecraft.village.a var8 = var6.get(var7);
         if (var8.auR()) {
            aHu.Cc().a(bsU);
            GlStateManager.e(1.0F, 1.0F, 1.0F, 1.0F);
            GlStateManager.Km();
            this.drawTexturedModalRect((float)(this.bzH + 83), this.bzI + 21, 212, 0, 28, 21);
            this.drawTexturedModalRect((float)(this.bzH + 83), this.bzI + 51, 212, 0, 28, 21);
         }
      }
   }

   @Override
   public void drawScreen(int var1, int var2, float var3) {
      super.drawScreen(var1, var2, var3);
      b var4 = this.bsV.t(aHu.bki);
      if (var4 != null && !var4.isEmpty()) {
         int var5 = (this.width - this.bzE) / 2;
         int var6 = (this.height - this.bzF) / 2;
         int var7 = this.bsY;
         net.minecraft.village.a var8 = var4.get(var7);
         ItemStack var9 = var8.auK();
         ItemStack var10 = var8.auL();
         ItemStack var11 = var8.auN();
         GlStateManager.KH();
         RenderHelper.LT();
         GlStateManager.Km();
         GlStateManager.KE();
         GlStateManager.Kn();
         GlStateManager.Kl();
         this.itemRender.zLevel = 100.0F;
         this.itemRender.b(var9, (double)(var5 + 36), (double)(var6 + 24));
         this.itemRender.a(this.fontRendererObj, var9, var5 + 36, var6 + 24);
         if (var10 != null) {
            this.itemRender.b(var10, (double)(var5 + 62), (double)(var6 + 24));
            this.itemRender.a(this.fontRendererObj, var10, var5 + 62, var6 + 24);
         }

         this.itemRender.b(var11, (double)(var5 + 120), (double)(var6 + 24));
         this.itemRender.a(this.fontRendererObj, var11, var5 + 120, var6 + 24);
         this.itemRender.zLevel = 0.0F;
         GlStateManager.Km();
         if (this.c(36, 24, 16, 16, var1, var2) && var9 != null) {
            this.renderToolTip(var9, var1, var2);
         } else if (var10 != null && this.c(62, 24, 16, 16, var1, var2) && var10 != null) {
            this.renderToolTip(var10, var1, var2);
         } else if (var11 != null && this.c(120, 24, 16, 16, var1, var2) && var11 != null) {
            this.renderToolTip(var11, var1, var2);
         } else if (var8.auR() && (this.c(83, 21, 28, 21, var1, var2) || this.c(83, 51, 28, 21, var1, var2))) {
            this.drawCreativeTabHoveringText(I18n.b("merchant.deprecated"), var1, var2);
         }

         GlStateManager.KI();
         GlStateManager.Kl();
         GlStateManager.Kq();
         RenderHelper.LS();
      }
   }

   public net.minecraft.entity.ae Fx() {
      return this.bsV;
   }
}
