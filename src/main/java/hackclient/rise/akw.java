package hackclient.rise;

class akw extends Number {
   final long aVg;
   final BoundsNumberValue aVh;

   akw(BoundsNumberValue var1, long var2) {
      this.aVh = var1;
      this.aVg = var2;
   }

   @Override
   public int intValue() {
      return Math.round((float)this.aVg);
   }

   @Override
   public long longValue() {
      return this.aVg;
   }

   @Override
   public float floatValue() {
      return (float)this.aVg;
   }

   @Override
   public double doubleValue() {
      return (double)this.aVg;
   }
}
