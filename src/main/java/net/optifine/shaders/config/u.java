package net.optifine.shaders.config;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.optifine.util.aj;

public class u extends t {
   private static final Pattern eKY = Pattern.compile("^\\s*const\\s*bool\\s*([A-Za-z0-9_]+)\\s*=\\s*(true|false)\\s*;\\s*(//.*)?$");

   public u(String var1, String var2, String var3, String var4) {
      super(var1, var2, var3, var4);
   }

   @Override
   public String aIH() {
      return "const bool " + this.getName() + " = " + this.Tz() + "; // Shader option " + this.Tz();
   }

   public static o ao(String var0, String var1) {
      Matcher var2 = eKY.matcher(var0);
      if (!var2.matches()) {
         return null;
      } else {
         String var3 = var2.group(1);
         String var4 = var2.group(2);
         String var5 = var2.group(3);
         if (var3 != null && var3.length() > 0) {
            var1 = aj.ax(var1, "/shaders/");
            u var6 = new u(var3, var5, var4, var1);
            var6.N(false);
            return var6;
         } else {
            return null;
         }
      }
   }

   @Override
   public boolean jw(String var1) {
      Matcher var2 = eKY.matcher(var1);
      if (!var2.matches()) {
         return false;
      } else {
         String var3 = var2.group(1);
         return var3.matches(this.getName());
      }
   }

   @Override
   public boolean aIU() {
      return false;
   }
}
