package net.minecraft.command;

public enum ad {
   crD(0, "SuccessCount"),
   crE(1, "AffectedBlocks"),
   crF(2, "AffectedEntities"),
   crG(3, "AffectedItems"),
   crH(4, "QueryResult");

   final int crI;
   final String crJ;

   private ad(int var3, String var4) {
      this.crI = var3;
      this.crJ = var4;
   }

   public int SY() {
      return this.crI;
   }

   public String SZ() {
      return this.crJ;
   }

   public static String[] Ta() {
      String[] var0 = new String[values().length];
      int var1 = 0;

      for (ad var5 : values()) {
         var0[var1++] = var5.SZ();
      }

      return var0;
   }

   public static ad dV(String var0) {
      for (ad var4 : values()) {
         if (var4.SZ().equals(var0)) {
            return var4;
         }
      }

      return null;
   }
}
