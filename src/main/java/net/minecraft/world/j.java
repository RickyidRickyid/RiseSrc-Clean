package net.minecraft.world;

class j {
   private String dFF;
   private boolean dFG;
   private int dFH;
   private double dFI;
   private final k dFJ;

   public j(String var1, k var2) {
      this.dFJ = var2;
      this.cs(var1);
   }

   public void cs(String var1) {
      this.dFF = var1;
      if (var1 != null) {
         if (var1.equals("false")) {
            this.dFG = false;
            return;
         }

         if (var1.equals("true")) {
            this.dFG = true;
            return;
         }
      }

      this.dFG = Boolean.parseBoolean(var1);
      this.dFH = this.dFG ? 1 : 0;

      try {
         this.dFH = Integer.parseInt(var1);
      } catch (NumberFormatException var4) {
      }

      try {
         this.dFI = Double.parseDouble(var1);
      } catch (NumberFormatException var3) {
      }
   }

   public String avV() {
      return this.dFF;
   }

   public boolean avW() {
      return this.dFG;
   }

   public int afw() {
      return this.dFH;
   }

   public k avX() {
      return this.dFJ;
   }
}
