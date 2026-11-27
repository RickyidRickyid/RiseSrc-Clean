package net.optifine.config;

public class e {
   private final int eip;
   private final int eiq;
   private final int eir;
   private final String eis;

   public e(int var1, int var2) {
      this(var1, var2, 0);
   }

   public e(int var1, int var2, int var3) {
      this(var1, var2, var3, null);
   }

   public e(int var1, int var2, int var3, String var4) {
      this.eip = var1;
      this.eiq = var2;
      this.eir = var3;
      this.eis = var4;
   }

   public int aCF() {
      return this.eip;
   }

   public int aCG() {
      return this.eiq;
   }

   public int aCH() {
      return this.eir;
   }

   public int aCI() {
      return this.eiq > 9 ? this.eip * 100 + this.eiq : (this.eir > 9 ? this.eip * 100 + this.eiq * 10 + 9 : this.eip * 100 + this.eiq * 10 + this.eir);
   }

   @Override
   public String toString() {
      return this.eis == null ? this.eip + "." + this.eiq + "." + this.eir : this.eip + "." + this.eiq + "." + this.eir + this.eis;
   }
}
