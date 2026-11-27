package net.minecraft.network.play.server;

public enum cb {
   diW,
   diX,
   diY,
   diZ,
   dja;

   public static cb eY(String var0) {
      for (cb var4 : values()) {
         if (var4.name().equalsIgnoreCase(var0)) {
            return var4;
         }
      }

      return diW;
   }

   public static String[] ajd() {
      String[] var0 = new String[values().length];
      int var1 = 0;

      for (cb var5 : values()) {
         var0[var1++] = var5.name().toLowerCase();
      }

      return var0;
   }
}
