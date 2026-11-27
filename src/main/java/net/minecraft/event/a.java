package net.minecraft.event;

public class a {
   private final b cNW;
   private final String cNX;

   public a(b var1, String var2) {
      this.cNW = var1;
      this.cNX = var2;
   }

   public b adE() {
      return this.cNW;
   }

   public String Tz() {
      return this.cNX;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         a var2 = (a)var1;
         if (this.cNW != var2.cNW) {
            return false;
         } else {
            return this.cNX != null ? this.cNX.equals(var2.cNX) : var2.cNX == null;
         }
      } else {
         return false;
      }
   }

   @Override
   public String toString() {
      return "ClickEvent{action=" + this.cNW + ", value='" + this.cNX + "'}";
   }

   @Override
   public int hashCode() {
      int var1 = this.cNW.hashCode();
      return 31 * var1 + (this.cNX != null ? this.cNX.hashCode() : 0);
   }
}
