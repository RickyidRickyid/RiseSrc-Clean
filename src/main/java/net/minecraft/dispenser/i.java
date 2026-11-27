package net.minecraft.dispenser;

public class i implements h {
   protected final double ctp;
   protected final double ctq;
   protected final double ctr;

   public i(double var1, double var3, double var5) {
      this.ctp = var1;
      this.ctq = var3;
      this.ctr = var5;
   }

   @Override
   public double getX() {
      return this.ctp;
   }

   @Override
   public double getY() {
      return this.ctq;
   }

   @Override
   public double getZ() {
      return this.ctr;
   }
}
