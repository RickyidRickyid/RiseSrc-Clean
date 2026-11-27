package hackclient.rise;

import java.awt.Color;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderSkeleton;
import net.minecraft.entity.Entity;
import net.minecraft.util.ResourceLocation;

public class TargetInfo_BMSMode extends aks<TargetInfoModule> {
   private final agm axs = gc.ku.a(22, ge.kG);
   private final agm axt = gc.ku.a(22, ge.kG);
   private TargetInfoModule axu;
   private int axv = 4;
   private int axw = 4;
   private int axx = 4;
   private afq axy = new afq(afr.aJW, 500L);
   private afq axz = new afq(afr.aJN, 500L);
   @EventLink
   public final dk<ft> axA = var1x -> {
      if (this.axu == null) {
         this.axu = this.e(TargetInfoModule.class);
      }

      Entity var2x = this.axu.by;
      if (var2x != null) {
         boolean var3 = !this.axu.atc || this.axu.rI.T(1000L);
         this.axy.h(var3 ? 400L : 850L);
         this.axy.a(var3 ? afr.aJX : afr.aJW);
         this.axy.S(var3 ? 0.0 : 1.0);
         if (!(this.axy.tp() <= 0.0)) {
            String var4 = var2x.yH();
            String var5 = bf.c(var4, var4);
            double var6 = this.axu.atb.x;
            double var8 = this.axu.atb.y;
            net.minecraft.client.entity.a var10 = (net.minecraft.client.entity.a)var2x;
            HealthBypassModule var11 = this.e(HealthBypassModule.class);
            float var12 = var11 != null && var11.isEnabled() ? HealthBypassModule.B(var10) : var10.getHealth();
            double var13 = Math.min(!this.axu.atc ? 0.0 : ahr.a((double)var12, 1), (double)var10.getMaxHealth());
            double var15 = (double)Math.max(0, 100);
            this.axz.S(var13 / (double)var10.getMaxHealth() * var15);
            this.axz.a(afr.aJK);
            this.axz.h(250L);
            double var17 = this.axz.tp();
            double var19 = (double)((var10.cxN == 0 ? 0.0F : (float)var10.cxN - aHu.bka.caw) * 0.0F);
            byte var21 = 32;
            double var22 = var13 / (double)var10.getMaxHealth() * 100.0;
            double var24 = (double)Math.round(var22);
            double var26 = var19 / 2.0;
            double var28 = (double)(this.axv + var21 + this.axv) + var15 + (double)this.axx + (double)this.axv;
            double var30 = (double)(var21 + this.axv * 2);
            this.axu.asZ.o(new Vector2d(var28, var30));
            double var32 = this.axy.tp();
            this.b(gh.kX, 1)
               .c(
                  () -> {
                     GlStateManager.KH();
                     GlStateManager.E((var6 + var28 / 2.0) * (1.0 - var32), (var8 + var30 / 2.0) * (1.0 - var32), 0.0);
                     GlStateManager.D(var32, var32, 0.0);
                     this.sj();
                     Color var24x = aef.su();
                     Color var25 = this.sj().sk();
                     RenderUtil.a(var6, var8, var28 - 4.0, var30, 6.0, var24x, var24x, true);
                     this.axt
                        .b(
                           var5,
                           var6 - 28.0 + (double)var21 + (double)this.axw + (double)this.axs.bQ(aho.cf("ui.targethud.name")) + 3.0,
                           var8 + (double)this.axv + (double)this.axx,
                           Color.white.getRGB()
                        );
                     GlStateManager.KI();
                     GlStateManager.KH();
                     GlStateManager.E((var6 + var28 / 2.0) * (1.0 - var32), (var8 + var30 / 2.0) * (1.0 - var32), 0.0);
                     GlStateManager.D(var32, var32, 0.0);
                     RenderUtil.e(ajd.a(Color.RED, Color.WHITE, var19 / 9.0));
                     RenderUtil.a(3, var6 + (double)this.axv + var26, var8 + (double)this.axv + var26, (double)var21 - var19, (double)var21 - var19, 20.0, 5.0);
                     this.a(var10, var6 + (double)this.axv + var26, var8 + (double)this.axv + var26, (double)var21 - var19);
                     RenderUtil.c(
                        var6 + (double)this.axv + (double)var21 + (double)this.axw,
                        var8 + (double)this.axv + (double)var21 - (double)this.axx - 10.0,
                        var15,
                        12.0,
                        2.0,
                        Color.darkGray.darker()
                     );
                     RenderUtil.a(
                        var6 + (double)this.axv + (double)var21 + (double)this.axw,
                        var8 + (double)this.axv + (double)var21 - (double)this.axx - 10.0,
                        var17,
                        12.0,
                        2.0,
                        ajd.d(var25, 100),
                        ajd.d(var25, 100),
                        false
                     );
                     this.axs
                        .c(
                           var24 + "%",
                           var6 + (double)this.axv + (double)var21 + (double)this.axw + var15 + (double)this.axx - 50.0,
                           var8 + (double)this.axv + (double)var21 - (double)this.axx - 8.0,
                           Color.WHITE.getRGB()
                        );
                     GlStateManager.KI();
                  }
               );
            this.b(gh.kW).c(() -> {
               GlStateManager.KH();
               GlStateManager.E((var6 + var28 / 2.0) * (1.0 - var32), (var8 + var30 / 2.0) * (1.0 - var32), 0.0);
               GlStateManager.D(var32, var32, 0.0);
               RenderUtil.c(var6, var8, var28 - 4.5, var30, 6.0, Color.BLACK);
               GlStateManager.KI();
            });
            this.b(gh.kV).c(() -> {
               GlStateManager.KH();
               GlStateManager.E((var6 + var28 / 2.0) * (1.0 - var32), (var8 + var30 / 2.0) * (1.0 - var32), 0.0);
               GlStateManager.D(var32, var32, 0.0);
               Color var12x = this.sj().so();
               Color var13x = this.sj().so();
               RenderUtil.a(var6 + 0.5, var8, var28 - 4.5, var30, 7.0, var12x, var13x, true);
               GlStateManager.KI();
            });
         }
      }
   };
   @EventLink
   public final dk<Event_ff> axB = var1x -> {
      if (this.axu != null) {
         Entity var2x = this.axu.by;
         if (var2x != null && !(this.axy.tp() <= 0.0)) {
            double var3 = (double)(
               (((net.minecraft.client.entity.a)var2x).cxN == 0 ? 0.0F : (float)((net.minecraft.client.entity.a)var2x).cxN - aHu.bka.caw) * 0.0F
            );
            if (var3 > 0.0) {
               for (int var5 = 0; (double)var5 < var3 * Math.random() / 2.0; var5++) {
                  ch.a(
                     new aji(
                        new Vector2f((float)(this.axu.atb.x + 20.0), (float)(this.axu.atb.y + 20.0)),
                        new Vector2f((float)(Math.random() - 0.5) * 1.7F, (float)(Math.random() - 0.5) * 1.7F)
                     )
                  );
               }
            }
         }
      }
   };

   public TargetInfo_BMSMode(String var1, TargetInfoModule var2) {
      super(var1, var2);
   }

   private void a(net.minecraft.client.entity.a var1, double var2, double var4, double var6) {
      ajh.wL();
      ajh.wM();
      this.sj();
      RenderUtil.c(var2, var4, var6, var6, 3.0, aef.su());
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
   }
}
