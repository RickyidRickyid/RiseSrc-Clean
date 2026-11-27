package hackclient.rise;

import java.awt.Color;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderSkeleton;
import net.minecraft.entity.Entity;
import net.minecraft.util.ResourceLocation;

public class TargetInfo_GodlyMode extends aks<TargetInfoModule> {
   private final agm ays = gc.ku.a(18, ge.kI);
   private TargetInfoModule axu;
   private final int ayt = 6;
   private final int ayu = 7;
   private final int ayv = 4;
   private final afq ayw = new afq(afr.aJW, 500L);
   private final afq ayx = new afq(afr.aJN, 500L);
   @EventLink
   public final dk<ft> ayy = var1x -> {
      if (this.axu == null) {
         this.axu = this.e(TargetInfoModule.class);
      }

      this.b(gh.kV).c(ch::ci);
      this.b(gh.kX, 1).c(ch::cj);
      Entity var2x = this.axu.by;
      if (var2x != null) {
         boolean var3 = !this.axu.atc || this.axu.rI.T(1000L);
         this.ayw.h(var3 ? 400L : 850L);
         this.ayw.a(var3 ? afr.aJX : afr.aJW);
         this.ayw.S(var3 ? 0.0 : 1.0);
         if (!(this.ayw.tp() <= 0.0)) {
            String var4 = var2x.yH();
            String var5 = bf.c(var4, var4);
            double var6 = this.axu.atb.x;
            double var8 = this.axu.atb.y;
            net.minecraft.client.entity.a var10 = (net.minecraft.client.entity.a)var2x;
            HealthBypassModule var11 = this.e(HealthBypassModule.class);
            float var12 = var11 != null && var11.isEnabled() ? HealthBypassModule.B(var10) : var10.getHealth();
            double var13 = (double)this.ays.bQ(var5);
            double var15 = Math.min(!this.axu.atc ? 0.0 : ahr.a((double)var12, 1), (double)var10.getMaxHealth());
            double var17 = Math.max(var13 + 15.0, 70.0);
            this.ayx.S(var15 / (double)var10.getMaxHealth() * var17);
            this.ayx.a(afr.aJK);
            this.ayx.h(250L);
            double var19 = this.ayx.tp();
            double var21 = (double)(var10.cxN == 0 ? 0.0F : (float)var10.cxN - aHu.bka.caw) * 0.5;
            byte var23 = 32;
            double var24 = var21 / 2.0;
            double var26 = (double)(6 + var23 + 6) + var17 + 4.0 + 6.0;
            double var28 = (double)(var23 + 12);
            this.axu.asZ.o(new Vector2d(var26, var28));
            double var30 = this.ayw.tp();
            this.b(gh.kX).c(() -> {
               GlStateManager.KH();
               GlStateManager.E((var6 + var26 / 2.0) * (1.0 - var30), (var8 + var28 / 2.0) * (1.0 - var30), 0.0);
               GlStateManager.D(var30, var30, 0.0);
               Color var18 = this.sj().sk();
               Color var19x = this.sj().sl();
               if (!this.e(InterfaceModule.class).arp.xq()) {
                  double var10002 = var26 - 3.5;
                  double var10003 = var28 - 4.0;
                  this.sj();
                  RenderUtil.c(var6, var8, var10002, var10003, 8.0, aef.su());
               }

               double var21x = var26 - 3.5;
               double var22 = var28 - 4.0;
               this.sj();
               RenderUtil.c(var6, var8, var21x, var22, 8.0, aef.su());
               String var20 = String.valueOf(Math.round(var12));
               GlStateManager.KH();
               this.ays.b(var5, var6 + 6.0 + (double)var23 + 7.0 - 2.5, var8 + 6.0 + 4.0 - 2.0, var18.hashCode());
               this.ays.b(var20, var6 + (double)var23 + (double)aHu.fontRendererObj.bQ("❤️") + 2.0, var8 + 6.0 + 4.0 + 8.0, -1);
               aHu.fontRendererObj.b("§4❤", var6 + (double)var23 + 11.0, var8 + 6.0 + 4.0 + 7.5, -1);
               GlStateManager.KI();
               GlStateManager.KI();
               GlStateManager.KH();
               GlStateManager.E((var6 + var26 / 2.0) * (1.0 - var30), (var8 + var28 / 2.0) * (1.0 - var30), 0.0);
               GlStateManager.D(var30, var30, 0.0);
               double var10000 = var6 + 6.0 + (double)var23 + 7.0 - 2.5;
               double var10001 = var8 + 6.0 + (double)var23 - 4.0 - 6.0;
               this.sj();
               Color var10005 = aef.su();
               this.sj();
               var10005 = ajd.d(var10005, (int)((float)aef.su().getAlpha() / 1.7F));
               this.sj();
               RenderUtil.a(var10000, var10001, var17, 6.0, 3.0, var10005, aef.su(), true);
               RenderUtil.a(var6 + 6.0 + (double)var23 + 7.0 - 2.5, var8 + 6.0 + (double)var23 - 4.0 - 6.0, var19, 6.0, 3.0, var19x, var18, false);
               GlStateManager.KI();
            });
            this.b(gh.kX, 1)
               .c(
                  () -> {
                     GlStateManager.KH();
                     GlStateManager.E((var6 + var26 / 2.0) * (1.0 - var30), (var8 + var28 / 2.0) * (1.0 - var30), 0.0);
                     GlStateManager.D(var30, var30, 0.0);
                     RenderUtil.e(ajd.a(Color.RED, Color.WHITE, var21 / 9.0));
                     RenderUtil.a(
                        3, var6 + 6.0 + var24 - 2.0, var8 + 6.0 + var24 - 2.0, (double)var23 - var21, (double)var23 - var21, 20.0, (double)(this.sj().pW() * 2)
                     );
                     this.a(var10, var6 + 6.0 + var24 - 2.0, var8 + 6.0 + var24 - 2.0, (double)var23 - var21);
                     GlStateManager.KI();
                  }
               );
            this.b(gh.kW).c(() -> {
               GlStateManager.KH();
               GlStateManager.E((var6 + var26 / 2.0) * (1.0 - var30), (var8 + var28 / 2.0) * (1.0 - var30), 0.0);
               GlStateManager.D(var30, var30, 0.0);
               RenderUtil.c(var6, var8, var26 - 3.5, var28 - 4.0, 8.0, Color.BLACK);
               GlStateManager.KI();
            });
            this.b(gh.kV).c(() -> {
               GlStateManager.KH();
               GlStateManager.E((var6 + var26 / 2.0) * (1.0 - var30), (var8 + var28 / 2.0) * (1.0 - var30), 0.0);
               GlStateManager.D(var30, var30, 0.0);
               GlStateManager.KI();
            });
         }
      }
   };

   public TargetInfo_GodlyMode(String var1, TargetInfoModule var2) {
      super(var1, var2);
   }

   private void a(net.minecraft.client.entity.a var1, double var2, double var4, double var6) {
      ajh.wL();
      ajh.wM();
      double var10004 = (double)(this.sj().pW() * 2);
      this.sj();
      RenderUtil.c(var2, var4, var6, var6, var10004, aef.su());
      ajh.aD(1);
      GlStateManager.uk();
      GlStateManager.R(770, 771);
      GlStateManager.e(516, 0.0F);
      GlStateManager.Kz();
      HealthBypassModule var8 = this.e(HealthBypassModule.class);
      float var9 = var8 != null && var8.isEnabled() ? HealthBypassModule.B(var1) : var1.getHealth();
      ResourceLocation var10 = this.axu.atc && var9 > 0.0F ? var1.DP() : RenderSkeleton.Om();
      aHu.Cc().a(var10);
      Gui.drawScaledCustomSizeModalRect(var2, var4, 4.0F, 4.0F, 4.0F, 4.0F, var6, var6, 32.0F, 32.0F);
      GlStateManager.ul();
      ajh.wN();
      float var11 = 0.5F;
      RenderUtil.a(
         var2 - (double)var11,
         var4 - (double)var11,
         var6 + (double)(var11 * 2.0F),
         var6 + (double)(var11 * 2.0F),
         (double)(this.sj().pW() * 2),
         0.5,
         ajd.d(Color.BLACK, 40)
      );
   }
}
