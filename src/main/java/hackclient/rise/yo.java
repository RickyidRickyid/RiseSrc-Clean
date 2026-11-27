package hackclient.rise;

import java.awt.image.BufferedImage;
import java.util.Arrays;

public class yo {
   private static final int auq = 300;
   private static final int aur = 200;
   private final String aus;
   private final int aut;
   private final int auu;
   private final long auv;
   private volatile BufferedImage[] auw;
   private volatile int[] auxx = new int[0];
   private volatile int[] auy = new int[]{100};
   private volatile int auz;
   private volatile int auA;
   private volatile boolean loaded;
   private volatile boolean auB;
   private volatile boolean auC;
   private volatile long auD = System.currentTimeMillis();

   public yo(String var1, int var2, int var3) {
      this.aus = var1;
      this.aut = var2;
      this.auu = var3;
      this.auv = System.currentTimeMillis();
   }

   public String nK() {
      return this.aus;
   }

   public int nL() {
      return this.aut;
   }

   public int nM() {
      return this.auu;
   }

   public long nN() {
      return this.auv;
   }

   public boolean isLoaded() {
      return this.loaded;
   }

   public boolean nO() {
      return this.auB;
   }

   public int[] nP() {
      return this.auxx;
   }

   public synchronized void b(BufferedImage var1) {
      this.a(new BufferedImage[]{var1}, new int[]{100});
   }

   public synchronized void a(BufferedImage[] var1, int[] var2) {
      this.auw = var1;
      this.auz = var1[0].getWidth();
      this.auA = var1[0].getHeight();
      this.loaded = true;
      this.auB = false;
      this.auC = true;
      this.auxx = new int[var1.length];
      Arrays.fill(this.auxx, -1);
      this.auy = var2 != null && var2.length == var1.length ? var2 : new int[var1.length];

      for (int var3 = 0; var3 < this.auy.length; var3++) {
         if (this.auy[var3] <= 0) {
            this.auy[var3] = 100;
         }
      }

      this.auD = System.currentTimeMillis();
   }

   public synchronized boolean nQ() {
      return this.auC && this.auw != null && this.auxx.length > 0 && this.auxx[0] < 0;
   }

   public synchronized BufferedImage[] nR() {
      return this.auw;
   }

   public synchronized void a(int[] var1) {
      this.auxx = var1;
      this.auC = false;
      this.auw = null;
   }

   public synchronized void nS() {
      this.auB = true;
      this.loaded = false;
      this.auC = false;
      this.auw = null;
      this.auxx = new int[0];
   }

   public int nT() {
      int[] var1 = this.auxx;
      if (var1 != null && var1.length != 0) {
         if (var1.length == 1) {
            return var1[0];
         } else {
            int[] var2 = this.auy;
            int var3 = 0;

            for (int var7 : var2) {
               var3 += Math.max(var7, 20);
            }

            if (var3 <= 0) {
               return var1[0];
            } else {
               long var8 = (System.currentTimeMillis() - this.auD) % (long)var3;

               for (int var9 = 0; var9 < var1.length; var9++) {
                  var8 -= (long)Math.max(var2[var9], 20);
                  if (var8 < 0L) {
                     return var1[var9];
                  }
               }

               return var1[0];
            }
         }
      } else {
         return -1;
      }
   }

   public int q(float var1) {
      if (this.auz > 0 && this.auA > 0) {
         float var2 = Math.min(var1, 300.0F);
         float var3 = (float)this.auz / (float)this.auA;
         int var4 = Math.min(this.auz, (int)var2);
         int var5 = Math.max(1, Math.round((float)var4 / var3));
         if (var5 > 200) {
            short var6 = 200;
            var4 = Math.max(1, Math.round((float)var6 * var3));
         }

         return Math.max(1, var4);
      } else {
         return Math.min((int)var1, 300);
      }
   }

   public int r(float var1) {
      if (this.auz > 0 && this.auA > 0) {
         float var2 = (float)this.auz / (float)this.auA;
         int var3 = Math.min(this.auz, Math.min((int)var1, 300));
         int var4 = Math.max(1, Math.round((float)var3 / var2));
         return Math.min(var4, 200);
      } else {
         return 0;
      }
   }
}
