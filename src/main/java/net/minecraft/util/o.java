package net.minecraft.util;

public class o extends p {
   private final String dxC;

   public o(String var1) {
      this.dxC = var1;
   }

   public String arY() {
      return this.dxC;
   }

   @Override
   public String arV() {
      return this.dxC;
   }

   public o arZ() {
      o var1 = new o(this.dxC);
      var1.a(this.asb().ass());

      for (ba var3 : this.asa()) {
         var1.n(var3.arX());
      }

      return var1;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else {
         return !(var1 instanceof o var2) ? false : this.dxC.equals(var2.dxC) && super.equals(var1);
      }
   }

   @Override
   public String toString() {
      return "SelectorComponent{pattern='" + this.dxC + "', siblings=" + this.dxD + ", style=" + this.asb() + "}";
   }
}
