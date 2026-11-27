package net.minecraft.entity.ai.attributes;

public abstract class b implements d {
   private final d cDW;
   private final String cDX;
   private final double cDY;
   private boolean cDZ;

   protected b(d var1, String var2, double var3) {
      this.cDW = var1;
      this.cDX = var2;
      this.cDY = var3;
      if (var2 == null) {
         throw new IllegalArgumentException("Name cannot be null!");
      }
   }

   @Override
   public String Ye() {
      return this.cDX;
   }

   @Override
   public double Yf() {
      return this.cDY;
   }

   @Override
   public boolean Yg() {
      return this.cDZ;
   }

   public b aO(boolean var1) {
      this.cDZ = var1;
      return this;
   }

   @Override
   public d Yh() {
      return this.cDW;
   }

   @Override
   public int hashCode() {
      return this.cDX.hashCode();
   }

   @Override
   public boolean equals(Object var1) {
      return var1 instanceof d && this.cDX.equals(((d)var1).Ye());
   }
}
