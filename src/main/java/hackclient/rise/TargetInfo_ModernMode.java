package hackclient.rise;

import java.awt.Color;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderSkeleton;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;

public class TargetInfo_ModernMode extends aks<TargetInfoModule> {
   private final BooleanValue axP = new BooleanValue("Particles", this, true);
   private final agm axQ = gc.ku.a(22, ge.kG);
   private final agm axR = gc.ku.a(22, ge.kH);
   private final BooleanModeValue axS = new aal(this, "Background Mode", this);
   private static final float axT = 0.01F;
   private static final float axU = 0.8F;
   private static final int axV = 256;
   private long axW = 0L;
   private float axX = 0.0F;
   private TargetInfoModule axu;
   private final int axY = 8;
   private final int axZ = 7;
   private final int aya = 4;
   private final afq ayb = new afq(afr.aJW, 500L);
   private final afq ayc = new afq(afr.aJN, 500L);
   @EventLink
   public final dk<ft> ayd = var1x -> {
      if (this.axu == null) {
         this.axu = this.e(TargetInfoModule.class);
      }

      this.b(gh.kV).c(ch::ci);
      this.b(gh.kX, 1).c(ch::cj);
      Entity var2x = this.axu.by;
      if (var2x != null) {
         boolean var3 = !this.axu.atc || this.axu.rI.T(1000L);
         this.ayb.h(var3 ? 400L : 850L);
         this.ayb.a(var3 ? afr.aJX : afr.aJW);
         this.ayb.S(var3 ? 0.0 : 1.0);
         if (!(this.ayb.tp() <= 0.0)) {
            String var4 = var2x.yH();
            String var5 = bf.c(var4, var4);
            float var6 = this.on();
            String var7 = var6 > 0.0F ? "Winning:" : "Losing:";
            double var8 = this.axu.atb.x;
            double var10 = this.axu.atb.y;
            double var12 = (double)this.axR.bQ(var5);
            double var14 = (double)this.axQ.bQ(var7);
            net.minecraft.client.entity.a var16 = (net.minecraft.client.entity.a)var2x;
            HealthBypassModule var17 = this.e(HealthBypassModule.class);
            float var18 = var17 != null && var17.isEnabled() ? HealthBypassModule.B(var16) : var16.getHealth();
            double var19 = Math.min(!this.axu.atc ? 0.0 : ahr.a((double)var18, 1), (double)var16.getMaxHealth());
            double var21 = (double)this.axR.bQ(String.valueOf(var19));
            double var23 = Math.max(var14 + var12 + 35.0 - var21, 65.0);
            this.ayc.S(var19 / (double)var16.getMaxHealth() * var23);
            this.ayc.a(afr.aJK);
            this.ayc.h(250L);
            double var25 = this.ayc.tp();
            double var27 = (double)(var16.cxN == 0 ? 0.0F : (float)var16.cxN - aHu.bka.caw) * 0.5;
            byte var29 = 32;
            double var30 = var27 / 2.0;
            double var32 = (double)(8 + var29 + 8) + var23 + 4.0 + var21 + 8.0;
            double var34 = (double)(var29 + 16);
            this.axu.asZ.o(new Vector2d(var32, var34));
            double var36 = this.ayb.tp();
            this.b(gh.kX).c(() -> {
               GlStateManager.KH();
               GlStateManager.E((var8 + var32 / 2.0) * (1.0 - var36), (var10 + var34 / 2.0) * (1.0 - var36), 0.0);
               GlStateManager.D(var36, var36, 0.0);
               Color var22 = aef.su();
               Color var23x = aef.su();
               Color var24 = this.sj().sk();
               Color var25x = this.sj().sl();
               if (this.axS.xq().getName().equals("Tint")) {
                  Color var26 = this.sj().k(new Vector2d(var8, var10));
                  Color var27x = this.sj().k(new Vector2d(var8, var10 + var34));
                  var22 = new Color(var26.getRed() / 5, var26.getGreen() / 5, var26.getBlue() / 5, 128);
                  var23x = new Color(var27x.getRed() / 5, var27x.getGreen() / 5, var27x.getBlue() / 5, 128);
               } else if (this.axS.xq().getName().equals("Solid")) {
                  Color var28 = this.sj().sk();
                  Color var29x = this.sj().sl();
                  var22 = new Color(var28.getRed(), var28.getGreen(), var28.getBlue(), 128);
                  var23x = new Color(var29x.getRed(), var29x.getGreen(), var29x.getBlue(), 128);
                  var24 = new Color(255, 255, 255);
                  var25x = new Color(164, 164, 164);
               }

               RenderUtil.a(var8, var10, var32 - 1.0, var34, 16.0, var22, var23x, true);
               this.axQ.b(var7, var8 + 8.0 + (double)var29 + 7.0, var10 + 8.0 + 4.0 + 2.0, Color.WHITE.hashCode());
               this.axR.b(var5, var8 + 8.0 + (double)var29 + 7.0 + var14 + 3.0, var10 + 8.0 + 4.0 + 2.5, var24.hashCode());
               GlStateManager.KI();
               GlStateManager.KH();
               GlStateManager.E((var8 + var32 / 2.0) * (1.0 - var36), (var10 + var34 / 2.0) * (1.0 - var36), 0.0);
               GlStateManager.D(var36, var36, 0.0);
               double var10000 = var8 + 8.0 + (double)var29 + 7.0;
               double var10001 = var10 + 8.0 + (double)var29 - 4.0 - 7.0;
               Color var10005 = ajd.d(aef.su(), (int)((float)aef.su().getAlpha() / 1.7F));
               this.sj();
               RenderUtil.a(var10000, var10001, var23, 6.0, 3.0, var10005, aef.su(), true);
               RenderUtil.a(var8 + 8.0 + (double)var29 + 7.0, var10 + 8.0 + (double)var29 - 4.0 - 7.0, var25, 6.0, 3.0, var25x, var24, true);
               this.axR.b(String.valueOf(var19), var8 + 8.0 + (double)var29 + 7.0 + var23 + 4.0, var10 + 8.0 + (double)var29 - 4.0 - 8.0, var24.hashCode());
               GlStateManager.KI();
            });
            this.b(gh.kX, 1).c(() -> {
               GlStateManager.KH();
               GlStateManager.E((var8 + var32 / 2.0) * (1.0 - var36), (var10 + var34 / 2.0) * (1.0 - var36), 0.0);
               GlStateManager.D(var36, var36, 0.0);
               RenderUtil.e(ajd.a(Color.RED, Color.WHITE, var27 / 9.0));
               RenderUtil.a(3, var8 + 8.0 + var30, var10 + 8.0 + var30, (double)var29 - var27, (double)var29 - var27, 20.0, (double)(this.sj().pW() * 2));
               this.a((net.minecraft.client.entity.a)var2x, var8 + 8.0 + var30, var10 + 8.0 + var30, (double)var29 - var27);
               GlStateManager.KI();
            });
            this.b(gh.kW).c(() -> {
               GlStateManager.KH();
               GlStateManager.E((var8 + var32 / 2.0) * (1.0 - var36), (var10 + var34 / 2.0) * (1.0 - var36), 0.0);
               GlStateManager.D(var36, var36, 0.0);
               RenderUtil.c(var8, var10, var32 - 1.0, var34, 16.0, Color.BLACK);
               GlStateManager.KI();
            });
            this.b(gh.kV).c(() -> {
               GlStateManager.KH();
               GlStateManager.E((var8 + var32 / 2.0) * (1.0 - var36), (var10 + var34 / 2.0) * (1.0 - var36), 0.0);
               GlStateManager.D(var36, var36, 0.0);
               RenderUtil.c(var8 + 0.5, var10 + 0.5, var32 - 2.0, var34 - 1.0, 17.0, this.sj().so());
               GlStateManager.KI();
            });
         }
      }
   };
   @EventLink
   public final dk<Event_ff> aye = var1x -> {
      if (this.axu != null) {
         Entity var2x = this.axu.by;
         if (var2x != null && !(this.ayb.tp() <= 0.0) && this.axP.xq()) {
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

   public TargetInfo_ModernMode(String var1, TargetInfoModule var2) {
      super(var1, var2);
   }

   private float a(ItemStack var1, Entity var2, Entity var3) {
      float var4 = 1.0F;
      if (var1 != null) {
         Item var5 = var1.bP();
         if (var5 instanceof net.minecraft.item.cp) {
            var4 = ((net.minecraft.item.cp)var5).daB;
         } else if (var5 instanceof net.minecraft.item.cq) {
            var4 = ((net.minecraft.item.cq)var5).daE;
         }

         int var6 = net.minecraft.enchantment.l.d(net.minecraft.enchantment.a.ctE.ctU, var1);
         if (var6 > 0) {
            var4 += (float)var6 * 1.25F;
         }
      }

      if (var2 instanceof EntityLivingBase var12) {
         int var14 = var12.b(net.minecraft.potion.a.djQ) != null ? var12.b(net.minecraft.potion.a.djQ).ajR() + 1 : 0;
         if (var14 > 0) {
            var4 += (float)var14 * 3.0F;
         }
      }

      if (var3 instanceof EntityLivingBase var13) {
         float var15 = (float)var13.WC();
         float var7 = Math.min(var15 * 0.04F, 0.8F);
         var4 *= 1.0F - var7;
         int var8 = this.C(var13);
         int var9 = Math.min(20, (int)Math.ceil((double)((float)Math.min(25, var8) * 0.75F)));
         if (var9 > 0) {
            var4 *= 1.0F - (float)var9 * 0.04F;
         }

         int var10 = var13.b(net.minecraft.potion.a.djW) != null ? var13.b(net.minecraft.potion.a.djW).ajR() + 1 : 0;
         if (var10 > 0) {
            float var11 = Math.min((float)var10 * 0.2F, 0.8F);
            var4 *= 1.0F - var11;
         }
      }

      if (!Float.isFinite(var4)) {
         var4 = 1.0F;
      }

      return Math.max(0.01F, var4);
   }

   private int C(EntityLivingBase var1) {
      int var2 = 0;

      for (int var3 = 0; var3 < 4; var3++) {
         ItemStack var4 = var1.eH(var3);
         int var5 = var4 != null ? net.minecraft.enchantment.l.d(net.minecraft.enchantment.a.ctv.ctU, var4) : 0;
         if (var5 > 0) {
            var2 += this.T(var5);
         }
      }

      return var2;
   }

   private int T(int var1) {
      float var2 = (float)(6 + var1 * var1) * 0.75F / 3.0F;
      return (int)Math.floor((double)var2);
   }

   private float on() {
      long var1 = System.currentTimeMillis();
      if (var1 - this.axW > 200L) {
         this.axX = this.oo();
         this.axW = var1;
      }

      return this.axX;
   }

   private float oo() {
      Entity var1 = this.axu.by;
      if (!(var1 instanceof net.minecraft.client.entity.a)) {
         return 0.0F;
      } else {
         float var2 = Math.max(0.1F, aHu.bki.getHealth());
         net.minecraft.client.entity.a var3 = (net.minecraft.client.entity.a)var1;
         HealthBypassModule var4 = this.e(HealthBypassModule.class);
         float var5 = var4 != null && var4.isEnabled() ? HealthBypassModule.B(var3) : var3.getHealth();
         float var6 = Math.max(0.1F, var5);
         float var7 = this.a(aHu.bki.VW(), aHu.bki, var1);
         float var8 = this.a(((net.minecraft.client.entity.a)var1).VW(), var1, aHu.bki);
         if (var7 <= 0.01F && var8 <= 0.01F) {
            return 0.0F;
         } else {
            int var9;
            for (var9 = 0; var2 > 0.0F && var6 > 0.0F && var9 < 256; var9++) {
               var6 -= var7;
               var2 -= var8;
            }

            return var9 >= 256 ? var7 - var8 : var2 - var6;
         }
      }
   }

   private void a(net.minecraft.client.entity.a var1, double var2, double var4, double var6) {
      ajh.wL();
      ajh.wM();
      RenderUtil.c(var2, var4, var6, var6, (double)(this.sj().pW() * 2), aef.su());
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
