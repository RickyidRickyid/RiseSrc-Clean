package net.optifine.shaders;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public abstract class w {
   private static final Logger ezn = LogManager.getLogger();
   private static final String ezo = "[Shaders] ";

   public static void iI(String var0) {
      ezn.error("[Shaders] " + var0);
   }

   public static void iJ(String var0) {
      ezn.warn("[Shaders] " + var0);
   }

   public static void info(String var0) {
      ezn.info("[Shaders] " + var0);
   }

   public static void iK(String var0) {
      ezn.debug("[Shaders] " + var0);
   }

   public static void f(String var0, Object... var1) {
      String var2 = String.format(var0, var1);
      ezn.error("[Shaders] " + var2);
   }

   public static void g(String var0, Object... var1) {
      String var2 = String.format(var0, var1);
      ezn.warn("[Shaders] " + var2);
   }

   public static void info(String var0, Object... var1) {
      String var2 = String.format(var0, var1);
      ezn.info("[Shaders] " + var2);
   }

   public static void h(String var0, Object... var1) {
      String var2 = String.format(var0, var1);
      ezn.debug("[Shaders] " + var2);
   }
}
