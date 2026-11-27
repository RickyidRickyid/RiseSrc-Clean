package net.minecraft.client.gui.achievement;

import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.entity.RenderItem;
import net.minecraft.client.resources.I18n;
import net.minecraft.util.ResourceLocation;

public class a extends Gui {
   private static final ResourceLocation byi = new ResourceLocation("textures/gui/achievement/achievement_background.png");
   private final net.minecraft.client.d byj;
   private int width;
   private int height;
   private String byk;
   private String byl;
   private net.minecraft.stats.a bym;
   private long byn;
   private final RenderItem byo;
   private boolean byp;

   public a(net.minecraft.client.d var1) {
      this.byj = var1;
      this.byo = var1.Cs();
   }

   public void a(net.minecraft.stats.a var1) {
      this.byk = I18n.b("achievement.get");
      this.byl = var1.aqb().asc();
      this.byn = net.minecraft.client.d.BV();
      this.bym = var1;
      this.byp = false;
   }

   public void b(net.minecraft.stats.a var1) {
      this.byk = var1.aqb().asc();
      this.byl = var1.getDescription();
      this.byn = net.minecraft.client.d.BV() + 2500L;
      this.bym = var1;
      this.byp = true;
   }

   private void Hj() {
      GlStateManager.i(0, 0, this.byj.bjX, this.byj.bjY);
      GlStateManager.cR(5889);
      GlStateManager.KG();
      GlStateManager.cR(5888);
      GlStateManager.KG();
      this.width = this.byj.bjX;
      this.height = this.byj.bjY;
      ScaledResolution var1 = new ScaledResolution(this.byj);
      this.width = var1.getScaledWidth();
      this.height = var1.getScaledHeight();
      GlStateManager.cQ(256);
      GlStateManager.cR(5889);
      GlStateManager.KG();
      GlStateManager.e(0.0, (double)this.width, (double)this.height, 0.0, 1000.0, 3000.0);
      GlStateManager.cR(5888);
      GlStateManager.KG();
      GlStateManager.j(0.0F, 0.0F, -2000.0F);
   }

   public void Hk() {
      if (this.bym != null && this.byn != 0L && net.minecraft.client.d.BL().bki != null) {
         double var1 = (double)(net.minecraft.client.d.BV() - this.byn) / 3000.0;
         if (!this.byp) {
            if (var1 < 0.0 || var1 > 1.0) {
               this.byn = 0L;
               return;
            }
         } else if (var1 > 0.5) {
            var1 = 0.5;
         }

         this.Hj();
         GlStateManager.Kp();
         GlStateManager.ao(false);
         double var3 = var1 * 2.0;
         if (var3 > 1.0) {
            var3 = 2.0 - var3;
         }

         var3 *= 4.0;
         var3 = 1.0 - var3;
         if (var3 < 0.0) {
            var3 = 0.0;
         }

         var3 *= var3;
         var3 *= var3;
         int var5 = this.width - 160;
         int var6 = 0 - (int)(var3 * 36.0);
         GlStateManager.e(1.0F, 1.0F, 1.0F, 1.0F);
         GlStateManager.Kz();
         this.byj.Cc().a(byi);
         GlStateManager.Km();
         this.drawTexturedModalRect((float)var5, var6, 96, 202, 160, 32);
         if (this.byp) {
            this.byj.fontRendererObj.a(this.byl, var5 + 30, var6 + 7, 120, -1);
         } else {
            this.byj.fontRendererObj.a(this.byk, (double)(var5 + 30), (double)(var6 + 7), -256);
            this.byj.fontRendererObj.a(this.byl, (double)(var5 + 30), (double)(var6 + 18), -1);
         }

         RenderHelper.LT();
         GlStateManager.Km();
         GlStateManager.KE();
         GlStateManager.Kn();
         GlStateManager.Kl();
         this.byo.b(this.bym.drN, (double)(var5 + 8), (double)(var6 + 8));
         GlStateManager.Km();
         GlStateManager.ao(true);
         GlStateManager.Kq();
      }
   }

   public void Hl() {
      this.bym = null;
      this.byn = 0L;
   }
}
