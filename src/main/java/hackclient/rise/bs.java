package hackclient.rise;

import java.util.function.Function;
import lombok.Generated;

public final class bs extends am {
   private static boolean dj;
   private static boolean fj;
   public static Vector2f fk;
   public static Vector2f fl = new Vector2f(0.0F, 0.0F);
   public static Vector2f fm;
   public static Vector2f fn;
   private static double fo;
   private static cb fp;
   private static Function<Vector2f, Boolean> fq;
   private static boolean fr = true;
   private static boolean fs = true;
   private static float ft;
   private static final Vector2f fu = new Vector2f(0.0F, 0.0F);
   @EventLink(
      cH = 0
   )
   public final dk<Event_ek> fv = var0 -> {
      if (!dj || fk == null || fl == null || fm == null || fn == null) {
         fk = fl = fm = fn = new Vector2f(aHu.bki.pn, aHu.bki.po);
      }

      if (dj) {
         bJ();
      }

      if (fp == cb.gJ && dj && Math.abs((double)(fk.x % 360.0F) - Math.toDegrees(ait.direction()) % 360.0) > 45.0) {
         aHu.aLB.ckQ.az(false);
         aHu.bki.setSprinting(false);
      }
   };
   @EventLink(
      cH = 1
   )
   public final dk<Event_ea> fw = var0 -> {
      if (dj && fp == cb.gH && fk != null) {
         float var1 = fk.x;
         ait.a(var0, var1);
      }
   };
   @EventLink(
      cH = 0
   )
   public final dk<Event_fq> fx = var0 -> {
      if (dj && fk != null && fs) {
         var0.a(fk);
      }
   };
   @EventLink(
      cH = 0
   )
   public final dk<Event_ep> fy = var0 -> {
      if (dj && (fp == cb.gH || fp == cb.gI) && fk != null) {
         var0.setYaw(fk.x);
      }
   };
   @EventLink(
      cH = 0
   )
   public final dk<Event_ee> fz = var0 -> {
      if (dj && (fp == cb.gH || fp == cb.gI || fp == cb.gJ) && fk != null) {
         var0.setYaw(fk.x);
      }
   };
   @EventLink(
      cH = 0
   )
   public final dk<ej> fA = var1 -> {
      if (dj && fk != null) {
         float var2 = fk.x;
         float var3 = fk.y;
         var1.setYaw(var2);
         var1.setPitch(var3);
         aHu.bki.pp = var2;
         aHu.bki.pq = var3;
         if (!fr) {
            aHu.bki.pn = var2;
            aHu.bki.po = var3;
         }

         fn = new Vector2f(var2, var3);
         boolean var4 = Math.abs((fk.x - aHu.bki.pn) % 360.0F) < 1.0F && Math.abs(fk.y - aHu.bki.po) < 1.0F;
         if (var4) {
            dj = false;
            if (fr) {
               this.bI();
            }
         }

         fl = fk;
      } else {
         fl = new Vector2f(aHu.bki.pn, aHu.bki.po);
      }

      fm = new Vector2f(aHu.bki.pn, aHu.bki.po);
      fj = false;
   };

   public static void a(Vector2f var0, double var1, cb var3) {
      a(var0, var1, var3, null, true);
   }

   public static void a(Vector2f var0, double var1, cb var3, Function<Vector2f, Boolean> var4) {
      a(var0, var1, var3, var4, true);
   }

   public static void a(Vector2f var0, double var1, cb var3, Function<Vector2f, Boolean> var4, boolean var5) {
      a(var0, var1, var3, var4, var5, true);
   }

   public static void a(Vector2f var0, double var1, cb var3, Function<Vector2f, Boolean> var4, boolean var5, boolean var6) {
      fm = var0;
      fo = var1 * 36.0;
      fp = var3;
      fq = var4;
      fr = var5;
      fs = var6;
      dj = true;
      bJ();
   }

   public static Vector2f bH() {
      return dj && fl != null ? fl : new Vector2f(aHu.bki.pn, aHu.bki.po);
   }

   private void bI() {
      Vector2f var1 = new Vector2f(aHu.bki.pn, aHu.bki.po);
      Vector2f var2 = ajj.o(ajj.b(var1, fl));
      aHu.bki.pn = var2.x;
      aHu.bki.po = var2.y;
   }

   public static void bJ() {
      if (!fj) {
         float var0 = fm.x;
         float var1 = fm.y;
         if (fq != null && (Math.abs(var0 - fk.x) > 5.0F || Math.abs(var1 - fk.y) > 5.0F)) {
            Vector2f var2 = new Vector2f(fm.getX(), fm.getY());
            double var3 = Math.random() * Math.random() * Math.random() * 20.0;
            ft = ft
               + (float)((20.0 + (Math.random() - 0.5) * Math.random() * Math.random() * Math.random() * 360.0) * (double)(aHu.bki.aUE / 10 % 2 == 0 ? -1 : 1));
            fu.setX((float)((double)fu.getX() + (double)(-net.minecraft.util.bt.bx((float)Math.toRadians((double)ft))) * var3));
            fu.setY((float)((double)fu.getY() + (double)net.minecraft.util.bt.bB((float)Math.toRadians((double)ft)) * var3));
            float var5 = var0 + fu.getX();
            float var6 = var1 + fu.getY();
            if (!fq.apply(new Vector2f(var5, var6))) {
               ft = (float)Math.toDegrees(Math.atan2((double)(var2.getX() - var5), (double)(var6 - var2.getY()))) - 180.0F;
               fu.setX((float)((double)fu.getX() + (double)(-net.minecraft.util.bt.bx((float)Math.toRadians((double)ft))) * var3));
               fu.setY((float)((double)fu.getY() + (double)net.minecraft.util.bt.bB((float)Math.toRadians((double)ft)) * var3));
               var5 = var0 + fu.getX();
               var6 = var1 + fu.getY();
            }

            if (!fq.apply(new Vector2f(var5, var6))) {
               fu.setX(0.0F);
               fu.setY(0.0F);
               var5 = (float)((double)fm.x + Math.random() * 2.0);
               var6 = (float)((double)fm.y + Math.random() * 2.0);
            }

            var0 = var5;
            var1 = var6;
         }

         fk = ajj.e(new Vector2f(var0, var1), fo + Math.random());
         if (fp == cb.gH || fp == cb.gI) {
            aHu.bki.pr = fk.x;
         }

         aHu.bki.ps = fk.x;
      }

      fj = true;
      if (fs) {
         aHu.bkr.al(1.0F);
      }
   }

   @Generated
   public static void c(boolean var0) {
      dj = var0;
   }

   @Generated
   public static void d(boolean var0) {
      fj = var0;
   }

   @Generated
   public static boolean bd() {
      return dj;
   }

   @Generated
   public static boolean bK() {
      return fj;
   }
}
