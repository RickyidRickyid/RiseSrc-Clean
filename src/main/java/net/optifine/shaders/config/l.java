package net.optifine.shaders.config;

public class l {
   private final String eKg;
   private final String eKh;

   public l(String var1, String var2) {
      this.eKg = var1;
      this.eKh = var2;
   }

   public String getName() {
      return this.eKg;
   }

   public String Tz() {
      return this.eKh;
   }

   public String aIH() {
      return "#define " + this.eKg + " " + this.eKh;
   }

   @Override
   public String toString() {
      return this.aIH();
   }
}
