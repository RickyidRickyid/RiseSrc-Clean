package net.minecraft.util;

public class s extends p {
   public String aaw;

   public s(String var1) {
      this.aaw = var1;
   }

   public String asd() {
      return this.aaw;
   }

   @Override
   public String arV() {
      return this.aaw;
   }

   public s ase() {
      s var1 = new s(this.aaw);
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
         return !(var1 instanceof s var2) ? false : this.aaw.equals(var2.asd()) && super.equals(var1);
      }
   }

   @Override
   public String toString() {
      return "TextComponent{text='" + this.aaw + "', siblings=" + this.dxD + ", style=" + this.asb() + "}";
   }
}
