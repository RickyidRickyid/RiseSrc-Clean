package net.optifine.shaders.config;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.optifine.aw;
import net.optifine.util.aj;

public class t extends o {
   private static final Pattern eKW = Pattern.compile("^\\s*(//)?\\s*#define\\s+([A-Za-z0-9_]+)\\s*(//.*)?$");
   private static final Pattern eKX = Pattern.compile("^\\s*#if(n)?def\\s+([A-Za-z0-9_]+)(\\s*)?$");

   public t(String var1, String var2, String var3, String var4) {
      super(var1, var2, var3, new String[]{"false", "true"}, var3, var4);
   }

   @Override
   public String aIH() {
      return jA(this.Tz()) ? "#define " + this.getName() + " // Shader option ON" : "//#define " + this.getName() + " // Shader option OFF";
   }

   @Override
   public String ju(String var1) {
      String var2 = super.ju(var1);
      return var2 != var1 ? var2 : (jA(var1) ? aw.aCn() : aw.aCo());
   }

   @Override
   public String jv(String var1) {
      return jA(var1) ? "§a" : "§c";
   }

   public static o ao(String var0, String var1) {
      Matcher var2 = eKW.matcher(var0);
      if (!var2.matches()) {
         return null;
      } else {
         String var3 = var2.group(1);
         String var4 = var2.group(2);
         String var5 = var2.group(3);
         if (var4 != null && var4.length() > 0) {
            boolean var6 = net.minecraft.src.a.a(var3, "//");
            boolean var7 = !var6;
            var1 = aj.ax(var1, "/shaders/");
            return new t(var4, var5, String.valueOf(var7), var1);
         } else {
            return null;
         }
      }
   }

   @Override
   public boolean jw(String var1) {
      Matcher var2 = eKW.matcher(var1);
      if (!var2.matches()) {
         return false;
      } else {
         String var3 = var2.group(2);
         return var3.matches(this.getName());
      }
   }

   @Override
   public boolean aIU() {
      return true;
   }

   @Override
   public boolean jx(String var1) {
      Matcher var2 = eKX.matcher(var1);
      if (var2.matches()) {
         String var3 = var2.group(2);
         return var3.equals(this.getName());
      } else {
         return false;
      }
   }

   public static boolean jA(String var0) {
      return Boolean.valueOf(var0);
   }
}
