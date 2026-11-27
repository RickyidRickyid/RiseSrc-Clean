package hackclient.rise;

import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.AxisAlignedBB;

public final class aje {
   private static Entity jN;
   private static long aTg;
   private static double aTh;
   private static double aTi;
   private static double aTj;
   private static double aTk;
   private static double aTl;
   private static double aTm;
   private static double anC;
   private static double aTn;
   private static double anB;
   private static double aTo;
   private static boolean aTp;
   private static double gW;
   private static double gX;
   private static double gY;
   private static double aTq;
   private static double aTr;
   private static double aTs;
   private static double at;
   private static double au;
   private static double av;
   private static float aTt;
   private static float aTu;
   private static float aTv;
   private static float aTw;
   private static AxisAlignedBB aTx;
   private static int aTy;
   private static double aTz;
   private static double aTA;
   private static double aTB;

   private aje() {
   }

   private static void co(String var0) {
      System.out.println("[FrozenCamera] " + System.currentTimeMillis() + " " + var0);
   }

   public static int wB() {
      int var0 = aTy;
      aTy = 0;
      return var0;
   }

   public static String wC() {
      return String.format(
         "frozen=(%.3f, %.3f, %.3f) prev=(%.3f, %.3f, %.3f) lastFrame=(%.3f, %.3f, %.3f) smoothing=%.1f", aTh, aTi, aTj, aTk, aTl, aTm, aTz, aTA, aTB, aTo
      );
   }

   public static void x(Entity var0) {
      co(String.format("freeze at (%.3f, %.3f, %.3f)", var0.gW, var0.gX, var0.gY));
      jN = var0;
      aTg++;
      aTh = var0.gW;
      aTi = var0.gX;
      aTj = var0.gY;
      aTk = aTh;
      aTl = aTi;
      aTm = aTj;
      anC = aTh;
      aTn = aTi;
      anB = aTj;
   }

   public static void ai(double var0) {
      aTo = Math.max(0.0, var0);
   }

   public static void s(double var0, double var2, double var4) {
      if (jN != null) {
         anC = var0;
         aTn = var2;
         anB = var4;
         if (!(aTo > 0.0)) {
            aTk = aTh;
            aTl = aTi;
            aTm = aTj;
            aTh = var0;
            aTi = var2;
            aTj = var4;
         }
      }
   }

   public static void tick() {
      aTk = aTh;
      aTl = aTi;
      aTm = aTj;
      if (jN != null) {
         if (aTo <= 0.0) {
            aTh = anC;
            aTi = aTn;
            aTj = anB;
         } else {
            double var0 = 1.0 - Math.exp(-aTo / 20.0);
            aTh = aTh + (anC - aTh) * var0;
            aTi = aTi + (aTn - aTi) * var0;
            aTj = aTj + (anB - aTj) * var0;
         }
      }
   }

   public static void qp() {
      if (jN != null) {
         co("release; " + wC());
      }

      jN = null;
   }

   public static boolean hI() {
      return jN != null;
   }

   public static long wD() {
      return aTg;
   }

   public static double wE() {
      return aTh;
   }

   public static double wF() {
      return aTj;
   }

   public static void wG() {
      Entity var0 = net.minecraft.client.d.BL().Co();
      if (jN != null && var0 == jN && !jN.cvw) {
         float var1 = net.minecraft.client.d.BL().bka.caw;
         aTz = aTk + (aTh - aTk) * (double)var1;
         aTA = aTl + (aTi - aTl) * (double)var1;
         aTB = aTm + (aTj - aTm) * (double)var1;
         aTy++;
         gW = jN.gW;
         gX = jN.gX;
         gY = jN.gY;
         aTq = jN.aTq;
         aTr = jN.aTr;
         aTs = jN.aTs;
         at = jN.cvC;
         au = jN.cvD;
         av = jN.cvE;
         aTx = jN.Ve();
         jN.gW = aTh;
         jN.gX = aTi;
         jN.gY = aTj;
         jN.aTq = jN.cvC = aTk;
         jN.aTr = jN.cvD = aTl;
         jN.aTs = jN.cvE = aTm;
         jN.n(aTx.ag(aTh - gW, aTi - gX, aTj - gY));
         if (jN instanceof EntityPlayer var2) {
            aTt = var2.aTt;
            aTu = var2.aTu;
            aTv = var2.aTv;
            aTw = var2.aTw;
            var2.aTt = var2.aTu = var2.aTv = var2.aTw = 0.0F;
         }

         aTp = true;
      } else {
         if (jN != null) {
            co("DROPPED by render pass: " + (jN.cvw ? "entity is dead" : "render view entity changed") + "; " + wC());
         }

         jN = null;
      }
   }

   public static void wH() {
      if (aTp) {
         aTp = false;
         Entity var0 = jN != null ? jN : net.minecraft.client.d.BL().Co();
         if (var0 != null) {
            var0.gW = gW;
            var0.gX = gX;
            var0.gY = gY;
            var0.aTq = aTq;
            var0.aTr = aTr;
            var0.aTs = aTs;
            var0.cvC = at;
            var0.cvD = au;
            var0.cvE = av;
            var0.n(aTx);
            if (var0 instanceof EntityPlayer var1) {
               var1.aTt = aTt;
               var1.aTu = aTu;
               var1.aTv = aTv;
               var1.aTw = aTw;
            }
         }
      }
   }
}
