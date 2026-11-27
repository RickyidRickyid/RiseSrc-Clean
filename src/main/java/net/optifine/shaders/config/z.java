package net.optifine.shaders.config;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class z {
   public static Pattern eLg = Pattern.compile("\\s*uniform\\s+\\w+\\s+(\\w+).*");
   public static Pattern eLh = Pattern.compile("\\s*attribute\\s+\\w+\\s+(\\w+).*");
   public static Pattern eLi = Pattern.compile("\\s*const\\s+int\\s+(\\w+)\\s*=\\s*([-+.\\w]+)\\s*;.*");
   public static Pattern eLj = Pattern.compile("\\s*const\\s+float\\s+(\\w+)\\s*=\\s*([-+.\\w]+)\\s*;.*");
   public static Pattern eLk = Pattern.compile("\\s*const\\s+vec4\\s+(\\w+)\\s*=\\s*(.+)\\s*;.*");
   public static Pattern eLl = Pattern.compile("\\s*const\\s+bool\\s+(\\w+)\\s*=\\s*(\\w+)\\s*;.*");
   public static Pattern eLm = Pattern.compile("\\s*(/\\*|//)?\\s*([A-Z]+):\\s*(\\w+)\\s*(\\*/.*|\\s*)");
   public static Pattern eLn = Pattern.compile("\\s*#\\s*extension\\s+(\\w+)\\s*:\\s*(\\w+).*");
   public static Pattern eLo = Pattern.compile(".*deferred[0-9]*\\.fsh");
   public static Pattern eLp = Pattern.compile(".*composite[0-9]*\\.fsh");
   public static Pattern eLq = Pattern.compile(".*final\\.fsh");
   public static Pattern eLr = Pattern.compile("[0-7N]*");

   public static k jE(String var0) {
      Matcher var1 = eLg.matcher(var0);
      if (var1.matches()) {
         return new k(1, var1.group(1), "", var0);
      } else {
         Matcher var2 = eLh.matcher(var0);
         if (var2.matches()) {
            return new k(2, var2.group(1), "", var0);
         } else {
            Matcher var3 = eLm.matcher(var0);
            if (var3.matches()) {
               return new k(6, var3.group(2), var3.group(3), var0);
            } else {
               Matcher var4 = eLi.matcher(var0);
               if (var4.matches()) {
                  return new k(3, var4.group(1), var4.group(2), var0);
               } else {
                  Matcher var5 = eLj.matcher(var0);
                  if (var5.matches()) {
                     return new k(4, var5.group(1), var5.group(2), var0);
                  } else {
                     Matcher var6 = eLl.matcher(var0);
                     if (var6.matches()) {
                        return new k(5, var6.group(1), var6.group(2), var0);
                     } else {
                        Matcher var7 = eLn.matcher(var0);
                        if (var7.matches()) {
                           return new k(7, var7.group(1), var7.group(2), var0);
                        } else {
                           Matcher var8 = eLk.matcher(var0);
                           return var8.matches() ? new k(8, var8.group(1), var8.group(2), var0) : null;
                        }
                     }
                  }
               }
            }
         }
      }
   }

   public static int a(String var0, String var1, int var2, int var3) {
      if (var0.length() != var1.length() + 1) {
         return -1;
      } else if (!var0.startsWith(var1)) {
         return -1;
      } else {
         int var4 = var0.charAt(var1.length()) - '0';
         return var4 >= var2 && var4 <= var3 ? var4 : -1;
      }
   }

   public static int jF(String var0) {
      return var0.equals("shadow") ? 0 : (var0.equals("watershadow") ? 1 : a(var0, "shadowtex", 0, 1));
   }

   public static int jG(String var0) {
      return var0.equals("shadowcolor") ? 0 : a(var0, "shadowcolor", 0, 1);
   }

   public static int jH(String var0) {
      return a(var0, "depthtex", 0, 2);
   }

   public static int jI(String var0) {
      int var1 = a(var0, "gaux", 1, 4);
      return var1 > 0 ? var1 + 3 : a(var0, "colortex", 4, 7);
   }

   public static boolean jJ(String var0) {
      return eLo.matcher(var0).matches();
   }

   public static boolean jK(String var0) {
      return eLp.matcher(var0).matches();
   }

   public static boolean jL(String var0) {
      return eLq.matcher(var0).matches();
   }

   public static boolean jM(String var0) {
      return eLr.matcher(var0).matches();
   }
}
