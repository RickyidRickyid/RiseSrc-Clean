package net.minecraft.event;

import net.minecraft.util.ba;

public class c {
   private final d cOi;
   private final ba cOj;

   public c(d var1, ba var2) {
      this.cOi = var1;
      this.cOj = var2;
   }

   public d adI() {
      return this.cOi;
   }

   public ba adJ() {
      return this.cOj;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         c var2 = (c)var1;
         if (this.cOi != var2.cOi) {
            return false;
         } else {
            return this.cOj != null ? this.cOj.equals(var2.cOj) : var2.cOj == null;
         }
      } else {
         return false;
      }
   }

   @Override
   public String toString() {
      return "HoverEvent{action=" + this.cOi + ", value='" + this.cOj + "'}";
   }

   @Override
   public int hashCode() {
      int var1 = this.cOi.hashCode();
      return 31 * var1 + (this.cOj != null ? this.cOj.hashCode() : 0);
   }
}
