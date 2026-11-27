package net.minecraft.client.gui;

import net.minecraft.client.gui.spectator.b;
import net.minecraft.client.gui.spectator.c;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.util.ResourceLocation;

public class cp extends Gui implements c {
   private static final ResourceLocation bwF = new ResourceLocation("textures/gui/widgets.png");
   public static final ResourceLocation bwG = new ResourceLocation("textures/gui/spectator_widgets.png");
   private final net.minecraft.client.d bwH;
   private long bwI;
   private net.minecraft.client.gui.spectator.f bwJ;

   public cp(net.minecraft.client.d var1) {
      this.bwH = var1;
   }

   public void bO(int var1) {
      this.bwI = net.minecraft.client.d.BV();
      if (this.bwJ != null) {
         this.bwJ.cj(var1);
      } else {
         this.bwJ = new net.minecraft.client.gui.spectator.f(this);
      }
   }

   private float GK() {
      long var1 = this.bwI - net.minecraft.client.d.BV() + 5000L;
      return net.minecraft.util.bt.I((float)var1 / 2000.0F, 0.0F, 1.0F);
   }

   public void a(ScaledResolution var1, float var2) {
      if (this.bwJ != null) {
         float var3 = this.GK();
         if (var3 <= 0.0F) {
            this.bwJ.HG();
         } else {
            int var4 = var1.getScaledWidth() / 2;
            float var5 = zLevel;
            zLevel = -90.0F;
            float var6 = (float)var1.getScaledHeight() - 22.0F * var3;
            net.minecraft.client.gui.spectator.categories.a var7 = this.bwJ.HI();
            this.a(var1, var3, var4, var6, var7);
            zLevel = var5;
         }
      }
   }

   protected void a(ScaledResolution var1, float var2, int var3, float var4, net.minecraft.client.gui.spectator.categories.a var5) {
      GlStateManager.KE();
      GlStateManager.uk();
      GlStateManager.h(770, 771, 1, 0);
      GlStateManager.e(1.0F, 1.0F, 1.0F, var2);
      this.bwH.Cc().a(bwF);
      this.drawTexturedModalRect((float)(var3 - 91), var4, 0, 0, 182, 22);
      if (var5.HJ() >= 0) {
         this.drawTexturedModalRect((float)(var3 - 91 - 1 + var5.HJ() * 20), var4 - 1.0F, 0, 22, 24, 22);
      }

      RenderHelper.LT();

      for (int var6 = 0; var6 < 9; var6++) {
         this.a(var6, var1.getScaledWidth() / 2 - 90 + var6 * 20 + 2, var4 + 3.0F, var2, var5.ck(var6));
      }

      RenderHelper.LR();
      GlStateManager.KF();
      GlStateManager.ul();
   }

   private void a(int var1, int var2, float var3, float var4, b var5) {
      this.bwH.Cc().a(bwG);
      if (var5 != net.minecraft.client.gui.spectator.f.bAR) {
         int var6 = (int)(var4 * 255.0F);
         GlStateManager.KH();
         GlStateManager.j((float)var2, var3, 0.0F);
         float var7 = var5.HC() ? 1.0F : 0.25F;
         GlStateManager.e(var7, var7, var7, var4);
         var5.a(var7, var6);
         GlStateManager.KI();
         String var8 = String.valueOf(net.minecraft.client.settings.a.dY(this.bwH.aLB.cli[var1].cO()));
         if (var6 > 3 && var5.HC()) {
            this.bwH
               .fontRendererObj
               .b(var8, (double)((float)(var2 + 19 - 2 - this.bwH.fontRendererObj.bQ(var8))), (double)(var3 + 6.0F + 3.0F), 16777215 + (var6 << 24));
         }
      }
   }

   public void k(ScaledResolution var1) {
      int var2 = (int)(this.GK() * 255.0F);
      if (var2 > 3 && this.bwJ != null) {
         b var3 = this.bwJ.HE();
         String var4 = var3 != net.minecraft.client.gui.spectator.f.bAR ? var3.HB().getFormattedText() : this.bwJ.HF().HA().getFormattedText();
         if (var4 != null) {
            int var5 = (var1.getScaledWidth() - this.bwH.fontRendererObj.bQ(var4)) / 2;
            int var6 = var1.getScaledHeight() - 35;
            GlStateManager.KH();
            GlStateManager.uk();
            GlStateManager.h(770, 771, 1, 0);
            this.bwH.fontRendererObj.b(var4, (double)((float)var5), (double)((float)var6), 16777215 + (var2 << 24));
            GlStateManager.ul();
            GlStateManager.KI();
         }
      }
   }

   @Override
   public void a(net.minecraft.client.gui.spectator.f var1) {
      this.bwJ = null;
      this.bwI = 0L;
   }

   public boolean GL() {
      return this.bwJ != null;
   }

   public void bP(int var1) {
      int var2 = this.bwJ.HH() + var1;

      while (var2 >= 0 && var2 <= 8 && (this.bwJ.ci(var2) == net.minecraft.client.gui.spectator.f.bAR || !this.bwJ.ci(var2).HC())) {
         var2 += var1;
      }

      if (var2 >= 0 && var2 <= 8) {
         this.bwJ.cj(var2);
         this.bwI = net.minecraft.client.d.BV();
      }
   }

   public void GM() {
      this.bwI = net.minecraft.client.d.BV();
      if (this.GL()) {
         int var1 = this.bwJ.HH();
         if (var1 != -1) {
            this.bwJ.cj(var1);
         }
      } else {
         this.bwJ = new net.minecraft.client.gui.spectator.f(this);
      }
   }
}
