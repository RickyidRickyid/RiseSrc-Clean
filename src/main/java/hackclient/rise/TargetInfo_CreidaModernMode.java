package hackclient.rise;

import java.awt.Color;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderSkeleton;
import net.minecraft.entity.Entity;
import net.minecraft.util.ResourceLocation;

public class TargetInfo_CreidaModernMode extends aks<TargetInfoModule> {
   private final BooleanValue axC = new BooleanValue("Particles", this, true);
   private final agm axD = gc.ku.a(22, ge.kG);
   private final agm axE = gc.ku.a(22, ge.kH);
   private final BooleanModeValue axF = new aai(this, "Background Mode", this);
   private TargetInfoModule axu;
   private final int axG = 10;
   private final int axH = 6;
   private final int axI = 4;
   private final afq axJ = new afq(afr.aJW, 500L);
   private final afq axK = new afq(afr.aJN, 500L);
   private final afq axL = new afq(afr.aJF, 300L);
   @EventLink
   public final dk<ft> axM = var1x -> {
      if (this.axu == null) {
         this.axu = this.e(TargetInfoModule.class);
      }

      this.b(gh.kV).c(ch::ci);
      this.b(gh.kX, 1).c(ch::cj);
      Entity var2x = this.axu.by;
      if (var2x != null) {
         boolean var3 = !this.axu.atc || this.axu.rI.T(1000L);
         this.axJ.h(var3 ? 400L : 850L);
         this.axJ.a(var3 ? afr.aJX : afr.aJW);
         this.axJ.S(var3 ? 0.0 : 1.0);
         if (!(this.axJ.tp() <= 0.0)) {
            String var4 = var2x.yH();
            String var5 = bf.c(var4, var4);
            double var6 = this.axu.atb.x;
            double var8 = this.axu.atb.y;
            net.minecraft.client.entity.a var10 = (net.minecraft.client.entity.a)var2x;
            HealthBypassModule var11 = this.e(HealthBypassModule.class);
            float var12 = var11 != null && var11.isEnabled() ? HealthBypassModule.B(var10) : var10.getHealth();
            double var13 = (double)this.axE.bQ(var5);
            double var15 = Math.min(!this.axu.atc ? 0.0 : ahr.a((double)var12, 1), (double)var10.getMaxHealth());
            double var17 = (double)this.axE.bQ(String.valueOf(var15));
            double var19 = Math.max(var13 + 35.0 - var17, 75.0);
            this.axK.S(var15 / (double)var10.getMaxHealth() * var19);
            this.axK.a(afr.aJK);
            this.axK.h(250L);
            double var21 = this.axK.tp();
            double var23 = (double)(var10.cxN == 0 ? 0.0F : (float)var10.cxN - aHu.bka.caw) * 0.5;
            byte var25 = 32;
            this.axL.S(var23 / 2.0);
            double var26 = this.axL.tp();
            double var28 = (double)(10 + var25 + 10) + var19 + 4.0 + var17 + 10.0;
            double var30 = (double)(var25 + 10);
            this.axu.asZ.o(new Vector2d(var28, var30));
            double var32 = this.axJ.tp();
            this.b(gh.kX)
               .c(
                  () -> {
                     GlStateManager.KH();
                     GlStateManager.E((var6 + var28 / 2.0) * (1.0 - var32), (var8 + var30 / 2.0) * (1.0 - var32), 0.0);
                     GlStateManager.D(var32, var32, 0.0);
                     this.sj();
                     Color var19x = aef.su();
                     this.sj();
                     Color var20 = aef.su();
                     Color var21x = this.sj().sk();
                     Color var22 = this.sj().sl();
                     if (this.axF.xq().getName().equals("Tint")) {
                        Color var23x = this.sj().k(new Vector2d(var6, var8));
                        Color var24 = this.sj().k(new Vector2d(var6, var8 + var30));
                        var19x = new Color(var23x.getRed() / 5, var23x.getGreen() / 5, var23x.getBlue() / 5, 128);
                        var20 = new Color(var24.getRed() / 5, var24.getGreen() / 5, var24.getBlue() / 5, 128);
                     } else if (this.axF.xq().getName().equals("Solid")) {
                        Color var25x = this.sj().sk();
                        Color var26x = this.sj().sl();
                        var19x = new Color(var25x.getRed(), var25x.getGreen(), var25x.getBlue(), 128);
                        var20 = new Color(var26x.getRed(), var26x.getGreen(), var26x.getBlue(), 128);
                        var21x = new Color(255, 255, 255);
                        var22 = new Color(164, 164, 164);
                     }

                     RenderUtil.a(var6 + 3.0, var8 + 5.0, var28 - 1.0, var30, 11.0, var19x, var20, true);
                     this.axD.b(aho.cf("ui.targethud.name"), var6 + 10.0 + (double)var25 + 6.0, var8 + 10.0 + 4.0 + 2.0, Color.WHITE.hashCode());
                     this.axE
                        .b(
                           var5,
                           var6 + 10.0 + (double)var25 + 6.0 + (double)this.axD.bQ(aho.cf("ui.targethud.name")) + 3.0,
                           var8 + 10.0 + 4.0 + 2.5,
                           var21x.hashCode()
                        );
                     GlStateManager.KI();
                     GlStateManager.KH();
                     GlStateManager.E((var6 + var28 / 2.0) * (1.0 - var32), (var8 + var30 / 2.0) * (1.0 - var32), 0.0);
                     GlStateManager.D(var32, var32, 0.0);
                     double var10000 = var6 + 10.0 + (double)var25 + 6.0;
                     double var10001 = var8 + 10.0 + (double)var25 - 4.0 - 7.0;
                     this.sj();
                     Color var10005 = aef.su();
                     this.sj();
                     var10005 = ajd.d(var10005, (int)((float)aef.su().getAlpha() / 1.7F));
                     this.sj();
                     RenderUtil.a(var10000, var10001, var19, 6.5, 3.5, var10005, aef.su(), true);
                     RenderUtil.b(var6 + 10.0 + (double)var25 + 6.0, var8 + 10.0 + (double)var25 - 4.0 - 7.0, var21, 6.5, 3.5, var22, var21x, false);
                     this.axE
                        .b(String.valueOf(var15), var6 + 10.0 + (double)var25 + 6.0 + var19 + 4.0, var8 + 10.0 + (double)var25 - 4.0 - 8.0, var21x.hashCode());
                     GlStateManager.KI();
                  }
               );
            this.b(gh.kX, 1).c(() -> {
               GlStateManager.KH();
               GlStateManager.E((var6 + var28 / 2.0) * (1.0 - var32), (var8 + var30 / 2.0) * (1.0 - var32), 0.0);
               GlStateManager.D(var32, var32, 0.0);
               RenderUtil.e(ajd.a(Color.RED, Color.WHITE, var23 / 9.0));
               RenderUtil.a(3, var6 + 10.0 + var26, var8 + 10.0 + var26, (double)var25 - var23, (double)var25 - var23, 20.0, (double)(this.sj().pW() * 2));
               this.axL.S(var23 / 2.0);
               double var17x = this.axL.tp() == 0.0 ? 1.0 : this.axL.tp();
               System.out.println(this.axL.tp());
               this.a(var10, var6 + 10.0 + var17x / 2.0, var8 + 10.0 + var17x / 2.0, (double)var25 - var23 / 2.0);
               GlStateManager.KI();
            });
            this.b(gh.kW).c(() -> {
               GlStateManager.KH();
               GlStateManager.E((var6 + var28 / 2.0) * (1.0 - var32), (var8 + var30 / 2.0) * (1.0 - var32), 0.0);
               GlStateManager.D(var32, var32, 0.0);
               RenderUtil.c(var6 + 3.0, var8 + 5.0, var28 - 1.0, var30, 11.0, Color.BLACK);
               GlStateManager.KI();
            });
            this.b(gh.kV)
               .c(
                  () -> {
                     GlStateManager.KH();
                     GlStateManager.E((var6 + var28 / 2.0) * (1.0 - var32), (var8 + var30 / 2.0) * (1.0 - var32), 0.0);
                     GlStateManager.D(var32, var32, 0.0);
                     RenderUtil.c(var6 + 3.5, var8 + 5.5, var28 - 2.0, var30 - 1.0, 12.0, this.sj().so());
                     Color var14 = this.sj().sk();
                     Color var15x = this.sj().sl();
                     RenderUtil.b(
                        var6 + 10.0 + (double)var25 + 6.0,
                        var8 + 10.0 + (double)var25 - 4.0 - 7.0,
                        var21,
                        6.0,
                        3.0,
                        ajd.d(var15x, 255),
                        ajd.d(var14, 255),
                        false
                     );
                     GlStateManager.KI();
                  }
               );
         }
      }
   };
   @EventLink
   public final dk<Event_ff> axN = var1x -> {
      if (this.axu != null) {
         Entity var2x = this.axu.by;
         if (var2x != null && !(this.axJ.tp() <= 0.0) && this.axC.xq()) {
            double var3 = (double)(((net.minecraft.client.entity.a)var2x).cxN == 0 ? 0.0F : (float)((net.minecraft.client.entity.a)var2x).cxN - aHu.bka.caw)
               * 0.5;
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

   public TargetInfo_CreidaModernMode(String var1, TargetInfoModule var2) {
      super(var1, var2);
   }

   private void a(net.minecraft.client.entity.a var1, double var2, double var4, double var6) {
      ajh.wL();
      ajh.wM();
      this.sj();
      RenderUtil.c(var2, var4, var6, var6, 7.0, aef.su());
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
