package net.minecraft.client.resources;

import java.util.Map;

public class I18n {
   private static Locale cgr;

   static void a(Locale var0) {
      cgr = var0;
   }

   public static String b(String var0, Object... var1) {
      return cgr.c(var0, var1);
   }

   public static Map PV() {
      return cgr.cgD;
   }
}
