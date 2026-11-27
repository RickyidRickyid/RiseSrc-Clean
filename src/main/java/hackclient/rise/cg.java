package hackclient.rise;

import java.awt.Color;
import net.minecraft.client.renderer.GlStateManager;

public class cg extends am {
   private static final aej<aki<String, String, Integer>> hi = new aej<>(5);
   private static final rip.vantage.commons.util.time.a hj = new rip.vantage.commons.util.time.a();
   private static aki<String, String, Integer> hk;
   private static final afq hl = new afq(afr.aJQ, 900L);
   private static final Vector2d hm = new Vector2d(140.0, 30.0);
   private static final Vector2d hn = new Vector2d(20.0, 20.0);
   private static final Vector2d ho = new Vector2d(5.0, 126.0);
   private static final double hp = (hm.y - hn.y) / 2.0;
   private static final agm hq = gc.ku.a(15, ge.kJ);
   private static final agm hr = gc.ku.a(15, ge.kG);
   @EventLink(
      cH = 4
   )
   public final dk<ft> hs = var1 -> {
      if (hk != null) {
         boolean var2 = hj.T((long)hk.wW().intValue());
         hl.S(var2 ? 1.1 : 1.0);
         hl.h(500L);
         hl.a(afr.aJQ);
         double var3 = hl.tp();
         double var5 = 1.0 - 10.0 * Math.abs(1.0 - hl.tp());
         if (!hl.le() || !var2) {
            this.b(gh.kX, 1).c(() -> {
               GlStateManager.KH();
               GlStateManager.E((ho.x + hm.x / 2.0) * (1.0 - var3), (ho.y + hm.y / 2.0) * (1.0 - var3), 0.0);
               GlStateManager.D(var3, var3, 0.0);
               double var10000 = ho.x;
               double var10001 = ho.y;
               double var10002 = hm.x;
               double var10003 = hm.y;
               this.sj();
               Color var10005 = aef.su();
               this.sj();
               RenderUtil.c(var10000, var10001, var10002, var10003, 10.0, ajd.d(var10005, (int)((double)aef.su().getAlpha() * var5)));
               RenderUtil.c(ho.x + hp, ho.y + hp, hn.x, hn.y, 6.0, ajd.d(Color.WHITE, (int)(255.0 * var5)));
               hq.b(hk.wU(), ho.x + hp + hn.x + hp, ho.y + hp + 3.0, ajd.d(this.sj().sk(), (int)(255.0 * var5)).getRGB());
               hr.b(hk.wV(), ho.x + hp + hn.x + hp, ho.y + hp + 0.5 + hp * 0.7 + (double)hq.tZ(), ajd.d(Color.WHITE, (int)(255.0 * var5)).getRGB());
               GlStateManager.KI();
            });
            this.b(gh.kV).c(() -> {
               GlStateManager.KH();
               GlStateManager.E((ho.x + hm.x / 2.0) * (1.0 - var3), (ho.y + hm.y / 2.0) * (1.0 - var3), 0.0);
               GlStateManager.D(var3, var3, 0.0);
               RenderUtil.c(ho.x + 0.5, ho.y + 0.5, hm.x - 1.0, hm.y - 1.0, 11.0, ajd.d(this.sj().so(), (int)((double)this.sj().so().getAlpha() * var5)));
               GlStateManager.KI();
            });
            this.b(gh.kW).c(() -> {
               if (!(Math.abs(hl.tp() - 1.0) > 0.045)) {
                  GlStateManager.KH();
                  GlStateManager.E((ho.x + hm.x / 2.0) * (1.0 - var3), (ho.y + hm.y / 2.0) * (1.0 - var3), 0.0);
                  GlStateManager.D(var3, var3, 0.0);
                  RenderUtil.c(ho.x, ho.y, hm.x, hm.y, 10.0, ajd.d(Color.BLACK, (int)(255.0 * var5)));
                  GlStateManager.KI();
               }
            });
         }
      }
   };
   @EventLink(
      cH = 4
   )
   public final dk<ej> ht = var0 -> {
      if (aHu.bki.aUE % 5 == 0) {
         if (!hi.isEmpty() && (hk == null || hj.T((long)(hk.wW() + 200)))) {
            if (hk != null) {
               hi.remove(hk);
            }

            if (!hi.isEmpty()) {
               hk = hi.get(0);
               hj.aX();
            }

            hm.x = Math.max(140.0, (double)hr.bQ(hk.wV()) + hp * 3.0 + hn.x + 2.0);
         }
      }
   };

   public static void e(String var0, String var1) {
      a(var0, var1, 3000);
   }

   public static void a(String var0, String var1, Integer var2) {
      hi.add(new aki<>(var0, var1, var2));
   }
}
