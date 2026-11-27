package hackclient.rise;

import java.awt.Color;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;

public class ci extends am {
   private static final float hy = 150.0F;
   private static final float hz = 10.0F;
   private static final afq hA = new afq(afr.aJz, 50L);
   private static final afq hB = new afq(afr.aJQ, 900L);
   public static boolean dj;
   private static boolean fY = true;
   private static boolean hC;
   private static float hD;
   private static float hE = 1.0F;
   private static boolean hF = true;
   private static boolean hG = true;
   private static int hH;
   @EventLink(
      cH = 4
   )
   public final dk<Event_ek> hI = var0 -> {
      hC = dj;
      dj = false;
      hH = 0;
   };
   @EventLink
   public final dk<ft> hJ = var1 -> {
      if (!fY) {
         ScaledResolution var2 = var1.dz();
         float var3 = 150.0F * hE;
         float var4 = 10.0F * hE;
         float var5 = (float)var2.getScaledWidth() * 0.5F - var3 * 0.5F;
         float var6 = (float)var2.getScaledHeight() * 0.5F + 15.0F;
         hB.S(!dj && hG ? 1.1 : 1.0);
         hB.h(900L);
         hB.a(afr.aJQ);
         double var7 = hB.tp();
         double var9 = 1.0 - 10.0 * Math.abs(1.0 - hB.tp());
         hA.S((double)hD);
         aef var11 = a.a.k().sj();
         this.b(gh.kX, 1)
            .c(
               () -> {
                  GlStateManager.KH();
                  GlStateManager.E((double)(var5 + var3 * 0.5F) * (1.0 - var7), (double)(var6 + var4 * 0.5F) * (1.0 - var7), 0.0);
                  GlStateManager.D(var7, var7, 0.0);
                  RenderUtil.c(
                     (double)var5, (double)var6, (double)var3, (double)var4, (double)var11.pW(), ajd.d(aef.su(), (int)((double)aef.su().getAlpha() * var9))
                  );
                  RenderUtil.a(
                     (double)var5,
                     (double)var6,
                     (double)var3 * hA.tp(),
                     (double)var4,
                     (double)var11.pW(),
                     ajd.d(var11.sk(), (int)(255.0 * var9)),
                     ajd.d(var11.sl(), (int)(255.0 * var9)),
                     false
                  );
                  if (hF) {
                     String var9x = ahr.a(hA.tp() * 100.0, 1) + "%";
                     int var10 = Math.max(12, Math.round(16.0F * hE));
                     gc.ku
                        .a(var10, ge.kI)
                        .b(
                           var9x,
                           (double)(var5 + var3 - (float)gc.ku.a(var10, ge.kI).bQ(var9x) - 2.0F * hE),
                           (double)(var6 + 3.0F * hE),
                           ajd.d(Color.WHITE, (int)(255.0 * var9)).getRGB()
                        );
                  }

                  GlStateManager.KI();
               }
            );
         this.b(gh.kV)
            .c(
               () -> {
                  GlStateManager.KH();
                  GlStateManager.E((double)(var5 + var3 * 0.5F) * (1.0 - var7), (double)(var6 + var4 * 0.5F) * (1.0 - var7), 0.0);
                  GlStateManager.D(var7, var7, 0.0);
                  RenderUtil.c(
                     (double)(var5 + 0.5F),
                     (double)(var6 + 0.5F),
                     (double)(var3 - 1.0F),
                     (double)(var4 - 1.0F),
                     (double)(var11.pW() + 1),
                     ajd.d(this.sj().so(), (int)((double)this.sj().so().getAlpha() * var9))
                  );
                  GlStateManager.KI();
               }
            );
         this.b(gh.kW).c(() -> {
            GlStateManager.KH();
            GlStateManager.E((double)(var5 + var3 * 0.5F) * (1.0 - var7), (double)(var6 + var4 * 0.5F) * (1.0 - var7), 0.0);
            GlStateManager.D(var7, var7, 0.0);
            RenderUtil.c((double)var5, (double)var6, (double)var3, (double)var4, (double)var11.pW(), ajd.d(Color.BLACK, (int)(255.0 * var9)));
            GlStateManager.KI();
         });
         if (!dj && hB.le()) {
            hA.V(0.0);
            fY = true;
         }
      }
   };

   public static void a(float var0) {
      a(var0, 1.0F, true, true);
   }

   public static void a(float var0, float var1) {
      a(var0, var1, true, true);
   }

   public static void a(float var0, float var1, boolean var2, boolean var3) {
      a(var0, var1, var2, var3, 0);
   }

   public static void cl() {
      hA.V(0.0);
      hA.T(0.0);
      hA.U(0.0);
      hA.j(System.currentTimeMillis());
   }

   public static void stop() {
      dj = false;
      hC = false;
      fY = true;
      hD = 0.0F;
      cl();
   }

   public static void a(float var0, float var1, boolean var2, boolean var3, int var4) {
      if (var4 >= hH) {
         var0 = net.minecraft.util.bt.I(var0, 0.0F, 1.0F);
         float var5 = net.minecraft.util.bt.I(var1, 0.5F, 1.0F);
         boolean var6 = !hC || fY || hE != var5 || hF != var2 || hG != var3;
         hD = var0;
         hE = var5;
         hF = var2;
         hG = var3;
         hH = var4;
         fY = false;
         dj = true;
         if (var6) {
            hB.V(0.95);
            hB.T(0.95);
            hB.U(0.95);
            hA.V(0.0);
            hA.T(0.0);
            hA.U(0.0);
            hA.j(System.currentTimeMillis());
         }
      }
   }
}
