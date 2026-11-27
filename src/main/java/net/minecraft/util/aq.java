package net.minecraft.util;

public enum aq {
   dAe(1, "Towards positive"),
   dAf(-1, "Towards negative");

   private final int dAg;
   private final String dAh;

   private aq(int var3, String var4) {
      this.dAg = var3;
      this.dAh = var4;
   }

   public int atE() {
      return this.dAg;
   }

   @Override
   public String toString() {
      return this.dAh;
   }
}
