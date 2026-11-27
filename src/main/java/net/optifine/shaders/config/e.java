package net.optifine.shaders.config;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.StringTokenizer;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class e {
   private boolean dj = true;
   private final Deque<Boolean> eJr = new ArrayDeque<>();
   private final Deque<Boolean> eJs = new ArrayDeque<>();
   private final Map<String, String> eJt = new HashMap<>();
   private static final Pattern eJu = Pattern.compile("\\s*#\\s*(\\w+)\\s*(.*)");
   private static final Pattern eJv = Pattern.compile("defined\\s+(\\w+)");
   private static final Pattern eJw = Pattern.compile("defined\\s*\\(\\s*(\\w+)\\s*\\)");
   private static final Pattern eJx = Pattern.compile("(\\w+)");
   private static final String eJy = "define";
   private static final String eJz = "undef";
   private static final String eJA = "ifdef";
   private static final String eJB = "ifndef";
   private static final String eJC = "if";
   private static final String eJD = "else";
   private static final String eJE = "elif";
   private static final String eJF = "endif";
   private static final List<String> eJG = Arrays.asList("define", "undef", "ifdef", "ifndef", "if", "else", "elif", "endif");

   public boolean jd(String var1) {
      Matcher var2 = eJu.matcher(var1);
      if (!var2.matches()) {
         return this.dj;
      } else {
         String var3 = var2.group(1);
         String var4 = var2.group(2);
         int var5 = var4.indexOf("//");
         if (var5 >= 0) {
            var4 = var4.substring(0, var5);
         }

         boolean var6 = this.dj;
         this.al(var3, var4);
         this.dj = !this.eJr.contains(Boolean.FALSE);
         return this.dj || var6;
      }
   }

   public static boolean je(String var0) {
      Matcher var1 = eJu.matcher(var0);
      if (!var1.matches()) {
         return false;
      } else {
         String var2 = var1.group(1);
         return eJG.contains(var2);
      }
   }

   private void al(String var1, String var2) {
      StringTokenizer var3 = new StringTokenizer(var2, " \t");
      String var4 = var3.hasMoreTokens() ? var3.nextToken() : "";
      String var5 = var3.hasMoreTokens() ? var3.nextToken("").trim() : "";
      if (var1.equals("define")) {
         this.eJt.put(var4, var5);
      } else if (var1.equals("undef")) {
         this.eJt.remove(var4);
      } else if (var1.equals("ifdef")) {
         boolean var6 = this.eJt.containsKey(var4);
         this.eJr.add(var6);
         this.eJs.add(var6);
      } else if (var1.equals("ifndef")) {
         boolean var9 = !this.eJt.containsKey(var4);
         this.eJr.add(var9);
         this.eJs.add(var9);
      } else if (var1.equals("if")) {
         boolean var10 = this.jf(var2);
         this.eJr.add(var10);
         this.eJs.add(var10);
      } else if (!this.eJr.isEmpty()) {
         if (var1.equals("elif")) {
            boolean var11 = this.eJr.removeLast();
            boolean var7 = this.eJs.removeLast();
            if (var7) {
               this.eJr.add(false);
               this.eJs.add(var7);
            } else {
               boolean var8 = this.jf(var2);
               this.eJr.add(var8);
               this.eJs.add(var8);
            }
         } else if (var1.equals("else")) {
            boolean var12 = this.eJr.removeLast();
            boolean var13 = this.eJs.removeLast();
            boolean var14 = !var13;
            this.eJr.add(var14);
            this.eJs.add(true);
         } else if (var1.equals("endif")) {
            this.eJr.removeLast();
            this.eJs.removeLast();
         }
      }
   }

   private boolean jf(String var1) {
      Matcher var2 = eJv.matcher(var1);
      var1 = var2.replaceAll("defined_$1");
      Matcher var3 = eJw.matcher(var1);
      var1 = var3.replaceAll("defined_$1");
      boolean var4 = false;
      int var5 = 0;

      do {
         var4 = false;
         Matcher var6 = eJx.matcher(var1);

         while (var6.find()) {
            String var7 = var6.group();
            if (var7.length() > 0) {
               char var8 = var7.charAt(0);
               if ((Character.isLetter(var8) || var8 == '_') && this.eJt.containsKey(var7)) {
                  String var9 = this.eJt.get(var7);
                  if (var9 == null) {
                     var9 = "1";
                  }

                  int var10 = var6.start();
                  int var11 = var6.end();
                  var1 = var1.substring(0, var10) + " " + var9 + " " + var1.substring(var11);
                  var4 = true;
                  var5++;
                  break;
               }
            }
         }
      } while (var4 && var5 < 100);

      if (var5 >= 100) {
         net.minecraft.src.a.warn("Too many iterations: " + var5 + ", when resolving: " + var1);
         return true;
      } else {
         try {
            c var16 = new c(this.eJt);
            net.optifine.expr.d var17 = new net.optifine.expr.d(var16);
            net.optifine.expr.l var18 = var17.ij(var1);
            if (var18.aDc() == net.optifine.expr.f.elg) {
               net.optifine.expr.m var20 = (net.optifine.expr.m)var18;
               return var20.aDf();
            } else if (var18.aDc() == net.optifine.expr.f.ele) {
               net.optifine.expr.o var19 = (net.optifine.expr.o)var18;
               float var21 = var19.aDd();
               return var21 != 0.0F;
            } else {
               throw new net.optifine.expr.u("Not a boolean or float expression: " + var18.aDc());
            }
         } catch (net.optifine.expr.u var12) {
            net.minecraft.src.a.warn("Invalid macro expression: " + var1);
            net.minecraft.src.a.warn("Error: " + var12.getMessage());
            return false;
         }
      }
   }
}
