package net.optifine.config;

public class o {
   private n[] eiL = new n[0];

   public o() {
   }

   public o(n var1) {
      this.a(var1);
   }

   public void a(n var1) {
      this.eiL = (n[])net.minecraft.src.a.a(this.eiL, var1);
   }

   public boolean jt(int var1) {
      for (int var2 = 0; var2 < this.eiL.length; var2++) {
         n var3 = this.eiL[var2];
         if (var3.jt(var1)) {
            return true;
         }
      }

      return false;
   }

   public int aCM() {
      return this.eiL.length;
   }

   public n ju(int var1) {
      return this.eiL[var1];
   }

   @Override
   public String toString() {
      StringBuffer var1 = new StringBuffer();
      var1.append("[");

      for (int var2 = 0; var2 < this.eiL.length; var2++) {
         n var3 = this.eiL[var2];
         if (var2 > 0) {
            var1.append(", ");
         }

         var1.append(var3.toString());
      }

      var1.append("]");
      return var1.toString();
   }
}
