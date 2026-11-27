package hackclient.rise;

import lombok.Generated;

public enum ge {
   kF(0, ""),
   kG(1, "Light", "light", "LIGHT"),
   kH(2, "Medium", "medium", "MEDIUM"),
   kI(3, "Regular", "regular", "REGULAR"),
   kJ(4, "Bold", "bold", "BOLD");

   private final int kK;
   private final String[] aliases;
   private static final ge[] kL = dU();

   private ge(int var3, String... var4) {
      this.kK = var3;
      this.aliases = var4;
   }

   @Generated
   public int dT() {
      return this.kK;
   }

   @Generated
   public String[] getAliases() {
      return this.aliases;
   }

   private static ge[] dU() {
      return new ge[]{kF, kG, kH, kI, kJ};
   }
}
