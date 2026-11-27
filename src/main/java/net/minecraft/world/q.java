package net.minecraft.world;

public class q {
   public static final q dFO = new q("");
   private final String dFP;

   public q(String var1) {
      this.dFP = var1;
   }

   public boolean isEmpty() {
      return this.dFP == null || this.dFP.isEmpty();
   }

   public String avZ() {
      return this.dFP;
   }

   public void K(net.minecraft.nbt.n var1) {
      var1.R("Lock", this.dFP);
   }

   public static q L(net.minecraft.nbt.n var0) {
      if (var0.C("Lock", 8)) {
         String var1 = var0.eN("Lock");
         return new q(var1);
      } else {
         return dFO;
      }
   }
}
