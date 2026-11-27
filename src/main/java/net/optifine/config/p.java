package net.optifine.config;

public class p {
   private final int eiM;
   private int[] eiN;

   public p(int var1) {
      this(var1, null);
   }

   public p(int var1, int var2) {
      this(var1, new int[]{var2});
   }

   public p(int var1, int[] var2) {
      this.eiM = var1;
      this.eiN = var2;
   }

   public boolean bJ(int var1, int var2) {
      return this.eiM == var1 && (this.eiN == null || net.minecraft.src.a.d(var2, this.eiN));
   }

   private boolean jv(int var1) {
      return this.eiN != null && net.minecraft.src.a.d(var1, this.eiN);
   }

   public boolean jw(int var1) {
      if (this.eiN == null) {
         this.eiN = new int[]{var1};
         return true;
      } else if (this.jv(var1)) {
         return false;
      } else {
         this.eiN = net.minecraft.src.a.b(this.eiN, var1);
         return true;
      }
   }

   public int acc() {
      return this.eiM;
   }

   public int[] aCN() {
      return this.eiN;
   }

   @Override
   public String toString() {
      return this.eiN == null ? this.eiM + "" : this.eiM + ":" + net.minecraft.src.a.k(this.eiN);
   }
}
