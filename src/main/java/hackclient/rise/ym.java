package hackclient.rise;

public class ym {
   public final int atF;
   public final float atG;

   public ym(int var1, float var2) {
      this.atF = var1;
      this.atG = var2;
   }

   public float mY() {
      return (float)this.atF * this.atG * 2.0F;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else {
         return !(var1 instanceof ym var2) ? false : this.atF == var2.atF && Float.compare(var2.atG, this.atG) == 0;
      }
   }

   @Override
   public int hashCode() {
      int var1 = this.atF;
      return 31 * var1 + (this.atG != 0.0F ? Float.floatToIntBits(this.atG) : 0);
   }
}
