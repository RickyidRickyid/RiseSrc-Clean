package net.minecraft.util;

public class l {
   public static final char[] dxz = new char[]{'/', '\n', '\r', '\t', '\u0000', '\f', '`', '?', '*', '\\', '<', '>', '|', '"', ':'};

   public static boolean o(char var0) {
      return var0 != 167 && var0 >= ' ' && var0 != 127;
   }

   public static String gb(String var0) {
      StringBuilder var1 = new StringBuilder();

      for (char var5 : var0.toCharArray()) {
         if (o(var5)) {
            var1.append(var5);
         }
      }

      return var1.toString();
   }
}
