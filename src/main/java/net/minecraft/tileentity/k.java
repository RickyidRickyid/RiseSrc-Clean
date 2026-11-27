package net.minecraft.tileentity;

public class k {
   private final float[] dvG;
   private int height;

   public k(float[] var1) {
      this.dvG = var1;
      this.height = 1;
   }

   protected void ara() {
      this.height++;
   }

   public float[] arb() {
      return this.dvG;
   }

   public int getHeight() {
      return this.height;
   }
}
