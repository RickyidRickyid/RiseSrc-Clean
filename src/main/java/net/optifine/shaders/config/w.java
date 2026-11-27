package net.optifine.shaders.config;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.optifine.util.aj;

public class w extends v {
   private String aDx = null;
   private static final Pattern eLa = Pattern.compile("^\\s*const\\s*(float|int)\\s*([A-Za-z0-9_]+)\\s*=\\s*(-?[0-9\\.]+f?F?)\\s*;\\s*(//.*)?$");

   public w(String var1, String var2, String var3, String var4, String[] var5, String var6) {
      super(var1, var3, var4, var5, var6);
      this.aDx = var2;
   }

   @Override
   public String aIH() {
      return "const " + this.aDx + " " + this.getName() + " = " + this.Tz() + "; // Shader option " + this.Tz();
   }

   @Override
   public boolean jw(String var1) {
      Matcher var2 = eLa.matcher(var1);
      if (!var2.matches()) {
         return false;
      } else {
         String var3 = var2.group(2);
         return var3.matches(this.getName());
      }
   }

   public static o ao(String var0, String var1) {
      Matcher var2 = eLa.matcher(var0);
      if (!var2.matches()) {
         return null;
      } else {
         String var3 = var2.group(1);
         String var4 = var2.group(2);
         String var5 = var2.group(3);
         String var6 = var2.group(4);
         String var7 = aj.k(var6, "[", "]");
         if (var7 != null && var7.length() > 0) {
            var6 = var6.replace(var7, "").trim();
         }

         String[] var8 = ap(var5, var7);
         if (var4 != null && var4.length() > 0) {
            var1 = aj.ax(var1, "/shaders/");
            return new w(var4, var3, var6, var5, var8, var1);
         } else {
            return null;
         }
      }
   }
}
