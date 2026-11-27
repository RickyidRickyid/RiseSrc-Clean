package net.optifine.config;

public class n {
   private final int eiJ;
   private final int eiK;

   public n(int var1, int var2) {
      this.eiJ = Math.min(var1, var2);
      this.eiK = Math.max(var1, var2);
   }

   public boolean jt(int var1) {
      return var1 >= this.eiJ && var1 <= this.eiK;
   }

   public int aCK() {
      return this.eiJ;
   }

   public int aCL() {
      return this.eiK;
   }

   @Override
   public String toString() {
      return "min: " + this.eiJ + ", max: " + this.eiK;
   }
}
