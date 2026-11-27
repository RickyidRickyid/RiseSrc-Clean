package net.optifine.shaders.config;

import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.optifine.shaders.ah;
import net.optifine.util.aj;

public class v extends o {
   private static final Pattern eKZ = Pattern.compile("^\\s*#define\\s+(\\w+)\\s+(-?[0-9\\.Ff]+|\\w+)\\s*(//.*)?$");

   public v(String var1, String var2, String var3, String[] var4, String var5) {
      super(var1, var2, var3, var4, var3, var5);
      this.N(this.aIV().length > 1);
   }

   @Override
   public String aIH() {
      return "#define " + this.getName() + " " + this.Tz() + " // Shader option " + this.Tz();
   }

   @Override
   public String ju(String var1) {
      String var2 = ah.ak("prefix." + this.getName(), "");
      String var3 = super.ju(var1);
      String var4 = ah.ak("suffix." + this.getName(), "");
      return var2 + var3 + var4;
   }

   @Override
   public String jv(String var1) {
      String var2 = var1.toLowerCase();
      return !var2.equals("false") && !var2.equals("off") ? "§a" : "§c";
   }

   @Override
   public boolean jw(String var1) {
      Matcher var2 = eKZ.matcher(var1);
      if (!var2.matches()) {
         return false;
      } else {
         String var3 = var2.group(1);
         return var3.matches(this.getName());
      }
   }

   public static o ao(String var0, String var1) {
      Matcher var2 = eKZ.matcher(var0);
      if (!var2.matches()) {
         return null;
      } else {
         String var3 = var2.group(1);
         String var4 = var2.group(2);
         String var5 = var2.group(3);
         String var6 = aj.k(var5, "[", "]");
         if (var6 != null && var6.length() > 0) {
            var5 = var5.replace(var6, "").trim();
         }

         String[] var7 = ap(var4, var6);
         if (var3 != null && var3.length() > 0) {
            var1 = aj.ax(var1, "/shaders/");
            return new v(var3, var5, var4, var7, var1);
         } else {
            return null;
         }
      }
   }

   public static String[] ap(String var0, String var1) {
      String[] var2 = new String[]{var0};
      if (var1 == null) {
         return var2;
      } else {
         var1 = var1.trim();
         var1 = aj.ax(var1, "[");
         var1 = aj.ay(var1, "]");
         var1 = var1.trim();
         if (var1.length() <= 0) {
            return var2;
         } else {
            String[] var3 = net.minecraft.src.a.V(var1, " ");
            if (var3.length <= 0) {
               return var2;
            } else {
               if (!Arrays.asList(var3).contains(var0)) {
                  var3 = (String[])net.minecraft.src.a.a(var3, var0, 0);
               }

               return var3;
            }
         }
      }
   }
}
