package net.minecraft.crash;

class o {
   private final String csS;
   private final String csT;

   public o(String var1, Object var2) {
      this.csS = var1;
      if (var2 == null) {
         this.csT = "~~NULL~~";
      } else if (var2 instanceof Throwable var3) {
         this.csT = "~~ERROR~~ " + var3.getClass().getSimpleName() + ": " + var3.getMessage();
      } else {
         this.csT = var2.toString();
      }
   }

   public String Ty() {
      return this.csS;
   }

   public String Tz() {
      return this.csT;
   }
}
