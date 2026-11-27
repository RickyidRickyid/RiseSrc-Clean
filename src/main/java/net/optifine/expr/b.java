package net.optifine.expr;

public class b implements n, p {
   private final p ekY;
   private boolean ekZ;
   private float[] ela;

   public b(p var1) {
      this.ekY = var1;
   }

   @Override
   public float[] aDi() {
      if (!this.ekZ) {
         this.ela = this.ekY.aDi();
         this.ekZ = true;
      }

      return this.ela;
   }

   @Override
   public void aX() {
      this.ekZ = false;
   }

   @Override
   public f aDc() {
      return f.ele;
   }

   @Override
   public String toString() {
      return "cached(" + this.ekY + ")";
   }
}
