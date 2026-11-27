package hackclient.rise;

import java.awt.Color;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderSkeleton;
import net.minecraft.entity.Entity;
import net.minecraft.util.ResourceLocation;

public final class TargetInfo_NovolineMode extends aks<TargetInfoModule> {
   private TargetInfoModule aym;
   private final afq ayn = new afq(afr.aJN, 500L);
   private final afq ayo = new afq(afr.aJO, 300L);
   private Entity ayp = null;
   private double ayq = 0.0;
   @EventLink
   private final dk<ft> ayr = var1x -> {
      if (this.aym == null) {
         this.aym = this.e(TargetInfoModule.class);
      }

      Entity var2x = this.aym.by;
      boolean var3 = !this.aym.atc || this.aym.rI.T(1000L);
      if (var2x != null && !var3) {
         double var4 = this.aym.atb.x;
         double var6 = this.aym.atb.y;
         net.minecraft.client.entity.a var8 = (net.minecraft.client.entity.a)var2x;
         HealthBypassModule var9 = this.e(HealthBypassModule.class);
         float var10 = var9 != null && var9.isEnabled() ? HealthBypassModule.B(var8) : var8.getHealth();
         double var11 = Math.min(!this.aym.atc ? 0.0 : ahr.a((double)var10, 1), (double)var8.getMaxHealth());
         double var13 = (double)var8.getMaxHealth();
         double var15 = var11 / var13 * 100.0;
         String var17 = var2x.yH();
         String var18 = bf.c(var17, var17);
         double var19 = (double)aHu.fontRendererObj.bQ(var18);
         double var21 = 74.0;
         double var23 = var21 + var19;
         if (this.ayp != var2x) {
            this.ayo.aX();
            this.ayo.V(this.ayq);
            this.ayo.S(var23);
            this.ayp = var2x;
         } else {
            this.ayo.S(var23);
         }

         double var25 = this.ayo.tp();
         double var27 = 42.0;
         RenderUtil.d(var4, var6, var25, var27, new Color(40, 40, 40, 255));
         aHu.fontRendererObj.b(var18, var4 + 44.0, var6 + 10.0, Color.WHITE.getRGB());
         double var29 = 26.0 + var19;
         RenderUtil.d(var4 + 44.0, var6 + 22.0, var29, 11.0, new Color(21, 21, 21, 150));
         double var31 = var29 * (var11 / var13);
         this.ayn.S(var31);
         double var33 = this.ayn.tp();
         RenderUtil.d(var4 + 44.0, var6 + 22.0, var33, 11.0, ajd.a(this.sj().sl(), 0.5F));
         RenderUtil.d(var4 + 44.0, var6 + 22.0, var31, 11.0, this.sj().sk());
         String var37 = String.format("%.1f%%", var15);
         double var38 = (double)aHu.fontRendererObj.bQ(var37);
         aHu.fontRendererObj.b(var37, var4 + 44.0 + var29 / 2.0 - var38 / 2.0, var6 + 24.5, Color.WHITE.getRGB());
         if (this.oq()) {
            this.b(gh.kV).c(() -> {
               RenderUtil.d(var4 + 44.0, var6 + 22.0, var31, 11.0, this.sj().sk());
               RenderUtil.d(var4 + 44.0, var6 + 22.0, var33, 11.0, ajd.a(this.sj().sl(), 0.5F));
            });
         }

         if (var2x instanceof net.minecraft.client.entity.a) {
            this.a(var8, var4 + 1.0, var6 + 1.0, 40.0);
         }

         this.ayq = var25;
      } else {
         this.ayn.aX();
         this.ayo.aX();
         this.ayp = null;
      }
   };

   public TargetInfo_NovolineMode(String var1, TargetInfoModule var2) {
      super(var1, var2);
   }

   private void a(net.minecraft.client.entity.a var1, double var2, double var4, double var6) {
      if (this.aym == null) {
         this.aym = this.e(TargetInfoModule.class);
      }

      Entity var8 = this.aym.by;
      boolean var9 = !this.aym.atc || this.aym.rI.T(1000L);
      if (var8 != null && !var9) {
         GlStateManager.uk();
         GlStateManager.R(770, 771);
         GlStateManager.e(516, 0.0F);
         GlStateManager.Kz();
         HealthBypassModule var10 = this.e(HealthBypassModule.class);
         float var11 = var10 != null && var10.isEnabled() ? HealthBypassModule.B(var1) : var1.getHealth();
         ResourceLocation var12 = this.aym.atc && var11 > 0.0F ? var1.DP() : RenderSkeleton.Om();
         aHu.Cc().a(var12);
         Gui.drawScaledCustomSizeModalRect(
            (double)((int)var2), (double)((int)var4), 8.0F, 8.0F, 8.0F, 8.0F, (double)((int)var6), (double)((int)var6), 64.0F, 64.0F
         );
         Gui.drawScaledCustomSizeModalRect(
            (double)((int)var2), (double)((int)var4), 40.0F, 8.0F, 8.0F, 8.0F, (double)((int)var6), (double)((int)var6), 64.0F, 64.0F
         );
         GlStateManager.ul();
      }
   }

   private Color op() {
      return this.sj().sk();
   }

   private boolean oq() {
      return true;
   }
}
