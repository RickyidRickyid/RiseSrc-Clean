package net.minecraft.util;

public enum av {
   dBl("Solid"),
   dBm("Mipped Cutout"),
   dBn("Cutout"),
   dBo("Translucent");

   private final String dBp;

   private av(String var3) {
      this.dBp = var3;
   }

   @Override
   public String toString() {
      return this.dBp;
   }
}
