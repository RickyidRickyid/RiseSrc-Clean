package net.minecraft.util;

public class dc {
   private final byte dEa;
   private final byte dEb;
   private final byte dEc;
   private final byte dEd;

   public dc(byte var1, byte var2, byte var3, byte var4) {
      this.dEa = var1;
      this.dEb = var2;
      this.dEc = var3;
      this.dEd = var4;
   }

   public dc(dc var1) {
      this.dEa = var1.dEa;
      this.dEb = var1.dEb;
      this.dEc = var1.dEc;
      this.dEd = var1.dEd;
   }

   public byte auF() {
      return this.dEa;
   }

   public byte auG() {
      return this.dEb;
   }

   public byte auH() {
      return this.dEc;
   }

   public byte auI() {
      return this.dEd;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else {
         return !(var1 instanceof dc var2) ? false : this.dEa == var2.dEa && this.dEd == var2.dEd && this.dEb == var2.dEb && this.dEc == var2.dEc;
      }
   }

   @Override
   public int hashCode() {
      int var1 = this.dEa;
      var1 = 31 * var1 + this.dEb;
      var1 = 31 * var1 + this.dEc;
      return 31 * var1 + this.dEd;
   }
}
