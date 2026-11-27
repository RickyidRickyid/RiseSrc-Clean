package hackclient.rise;

import java.awt.Color;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.af;

public final class bu extends am {
   private static final afq fW = new afq(afr.aJQ, 900L);
   private static boolean fX = true;
   public static boolean fY = true;
   public static boolean dj;
   private static boolean fZ = false;
   private static ItemStack ga = null;
   private static boolean gb = false;
   private static String gc = "0";
   private static double gd = 38.0;
   private final agm ge = hackclient.rise.gc.ku.a(18, hackclient.rise.ge.kG);
   private final agm gf = hackclient.rise.gc.ku.a(18, hackclient.rise.ge.kH);
   @EventLink(
      cH = 4
   )
   public final dk<Event_ec> gg = var0 -> {
      net.minecraft.entity.player.g var1 = aHu.bki.cLn;
      var0.setSlot(var1.cMW ? var1.cMV : var1.cMU);
   };
   @EventLink(
      cH = 4
   )
   public final dk<Event_ek> gh = var0 -> {
      net.minecraft.entity.player.g var1 = aHu.bki.cLn;
      var1.cMW = false;
      var1.cMV = var1.cMU;
   };
   @EventLink(
      cH = 4
   )
   public final dk<ft> gi = var1 -> {
      if (!fY && aHu.bki != null && fX) {
         ItemStack var2 = bO();
         ItemStack var3 = var2 != null && aHu.bki.cLn.cMW ? var2 : null;
         boolean var4 = var3 != null
            && var3.dap > 0
            && aHu.bki.cLn.cMW
            && (aHu.bki.cLn.cMV != aHu.bki.cLn.cMU || bO() == null || bO() != null && bO().bP() instanceof af)
            && aHu.bkp == null;
         if (var4 != fZ) {
            fW.V(var4 ? 1.1 : 1.0);
         }

         fZ = var4;
         if (var4 && var3 != null) {
            ga = var3;
            gb = var3.bP() instanceof af;
            gc = gb ? String.valueOf(bN()) : String.valueOf(var3.dap);
            gd = this.a(gb, gc);
         }

         fW.h(900L);
         fW.S(var4 ? 1.0 : 1.1);
         double var5 = fW.tp();
         double var7Raw = 1.0 - 10.0 * Math.abs(1.0 - var5);
         double var7 = Math.max(0.0, Math.min(1.0, var7Raw));
         boolean var9 = var4 ? var3.bP() instanceof af : gb;
         String var10 = var4 ? (var9 ? String.valueOf(bN()) : String.valueOf(var3.dap)) : gc;
         ItemStack var11 = var4 ? var3 : ga;
         double var12 = var4 ? this.a(var9, var10) : gd;
         ScaledResolution var14 = var1.dz();
         double var18 = (double)var14.getScaledWidth() / 2.0 - var12 / 2.0;
         double var20 = (double)(var14.getScaledHeight() - 90);
         double var22 = var20 + 11.0 - (double)this.ge.tZ() / 2.0 + 3.0;
         if (var7 > 0.01 && var11 != null) {
            if (var7 > 0.15) {
               this.b(hackclient.rise.gh.kW).c(() -> {
                  GlStateManager.KH();
                  GlStateManager.E((var18 + var12 * 0.5) * (1.0 - var5), (var20 + 11.0) * (1.0 - var5), 0.0);
                  GlStateManager.D(var5, var5, var5);
                  RenderUtil.c(var18, var20, var12, 22.0, (double)this.sj().pW(), Color.BLACK);
                  GlStateManager.KI();
               });
            }

            this.b(hackclient.rise.gh.kX, 1).c(() -> {
               GlStateManager.KH();
               GlStateManager.E((var18 + var12 * 0.5) * (1.0 - var5), (var20 + 11.0) * (1.0 - var5), 0.0);
               GlStateManager.D(var5, var5, var5);
               double var10004 = (double)this.sj().pW();
               this.sj();
               Color var10005 = aef.su();
               this.sj();
               RenderUtil.c(var18, var20, var12, 22.0, var10004, ajd.d(var10005, (int)((double)aef.su().getAlpha() * var7)));
               if (var9) {
                  float var16 = (float)(this.ge.bQ("Amount:") + 2);
                  this.ge.b("Amount:", var18 + 6.0 + 16.0, var22, ajd.d(Color.WHITE, (int)(255.0 * var7)).getRGB());
                  this.gf.b(var10, var18 + 6.0 + 16.0 + (double)var16, var22, ajd.d(this.sj().sk(), (int)(255.0 * var7)).getRGB());
               }

               RenderUtil.a(var18 + 3.0, var20 + 3.0, ajd.d(Color.WHITE, (int)(255.0 * var7)).getRGB(), var11);
               GlStateManager.KI();
            });
            this.b(hackclient.rise.gh.kV)
               .c(
                  () -> {
                     GlStateManager.KH();
                     GlStateManager.E((var18 + var12 * 0.5) * (1.0 - var5), (var20 + 11.0) * (1.0 - var5), 0.0);
                     GlStateManager.D(var5, var5, 0.0);
                     RenderUtil.c(
                        var18 + 0.5,
                        var20 + 0.5,
                        var12 - 1.0,
                        21.0,
                        (double)(this.sj().pW() + 1),
                        ajd.d(this.sj().so(), (int)((double)this.sj().so().getAlpha() * var7))
                     );
                     GlStateManager.KI();
                  }
               );
         }

         if (!var4 && fW.le() && var5 >= 1.099) {
            fY = true;
         }
      }
   };

   public static void setSlot(int var0) {
      b(var0, true);
   }

   public static void b(int var0, boolean var1) {
      if (var0 >= 0 && var0 < 9) {
         dj = true;
         net.minecraft.entity.player.g var2 = aHu.bki.cLn;
         var2.cMV = var0;
         var2.cMW = true;
         fX = var1;
         fY = false;
         fW.V(1.1);
         aHu.bjS.If();
         dj = false;
      }
   }

   public static void c(int var0, boolean var1) {
      a(var0, var1, true);
   }

   public static void a(int var0, boolean var1, boolean var2) {
      if (!(Math.random() * Math.random() > 0.25) && !var1) {
         b(var0, var2);
      } else {
         b(aHu.bjS.bHa, var2);
      }
   }

   private double a(boolean var1, String var2) {
      float var4 = (float)(this.ge.bQ("Amount:") + 2);
      return (double)(22.0F + (var1 ? var4 + (float)this.gf.bQ(var2) + 2.0F + 3.0F : 0.0F));
   }

   private static int bN() {
      if (aHu.bki == null) {
         return 0;
      } else {
         int var0 = 0;
         net.minecraft.entity.player.g var1 = aHu.bki.cLn;

         for (int var2 = 0; var2 < 9; var2++) {
            ItemStack var3 = var1.cMS[var2];
            if (var3 != null && var3.bP() instanceof af) {
               var0 += var3.dap;
            }
         }

         return var0;
      }
   }

   public static ItemStack bO() {
      return aHu.bki != null && aHu.bki.cLp != null ? aHu.bki.cLp.fM(bQ() + 36).lN() : null;
   }

   public static Item bP() {
      ItemStack var0 = bO();
      return var0 == null ? null : var0.bP();
   }

   public static int bQ() {
      net.minecraft.entity.player.g var0 = aHu.bki.cLn;
      return var0.cMW ? var0.cMV : var0.cMU;
   }
}
