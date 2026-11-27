package net.minecraft.util;

import rip.vantage.commons.util.time.a;

public class cv {
   float dDD;
   private double dDE;
   public int Kw;
   public float caw;
   public float dDF = 1.0F;
   public float dDG;
   private long dDH;
   private long dDI;
   private long dDJ;
   private double dDK = 1.0;
   private a dDL = new a();

   public void cancel() {
      this.dDL.aX();
   }

   public cv(float var1) {
      this.dDD = var1;
      this.dDH = net.minecraft.client.d.BV();
      this.dDI = System.nanoTime() / 1000000L;
   }

   public void auy() {
      long var1 = net.minecraft.client.d.BV();
      long var3 = var1 - this.dDH;
      long var5 = System.nanoTime() / 1000000L;
      double var7 = (double)var5 / 1000.0;
      if (var3 <= 1000L && var3 >= 0L) {
         this.dDJ += var3;
         if (this.dDJ > 1000L) {
            long var9 = var5 - this.dDI;
            double var11 = (double)this.dDJ / (double)var9;
            this.dDK = this.dDK + (var11 - this.dDK) * 0.2F;
            this.dDI = var5;
            this.dDJ = 0L;
         }

         if (this.dDJ < 0L) {
            this.dDI = var5;
         }
      } else {
         this.dDE = var7;
      }

      this.dDH = var1;
      double var13 = (var7 - this.dDE) * this.dDK;
      this.dDE = var7;
      var13 = bt.aj(var13, 0.0, 1.0);
      this.dDG = (float)((double)this.dDG + var13 * (double)this.dDF * (double)this.dDD);
      this.Kw = (int)this.dDG;
      this.dDG = this.dDG - (float)this.Kw;
      if (this.Kw > 10) {
         this.Kw = 10;
      }

      if (this.dDL.T(50L)) {
         this.caw = this.dDG;
      }
   }
}
