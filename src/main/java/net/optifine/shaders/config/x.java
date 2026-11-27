package net.optifine.shaders.config;

import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.CharArrayReader;
import java.io.CharArrayWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.optifine.shaders.ag;
import net.optifine.shaders.ah;
import net.optifine.util.aj;

public class x {
   private static final Pattern eLb = Pattern.compile("^\\s*#version\\s+.*$");
   private static final Pattern eLc = Pattern.compile("^\\s*#include\\s+\"([A-Za-z0-9_/\\.]+)\".*$");
   private static final Set<String> eLd = aIZ();
   private static final Map<String, Integer> eLe = aJa();
   private static final Map<String, Integer> eLf = aJb();

   public static o[] a(net.optifine.shaders.m var0, String[] var1, List<Integer> var2) {
      if (var0 == null) {
         return new o[0];
      } else {
         HashMap var3 = new HashMap();
         a(var0, "/shaders", var1, var3);

         for (int var5 : var2) {
            String var6 = "/shaders/world" + var5;
            a(var0, var6, var1, var3);
         }

         Collection var8 = var3.values();
         o[] var9 = var8.toArray(new o[var8.size()]);
         y var7 = new y();
         Arrays.sort(var9, var7);
         return var9;
      }
   }

   private static void a(net.optifine.shaders.m var0, String var1, String[] var2, Map<String, o> var3) {
      for (int var4 = 0; var4 < var2.length; var4++) {
         String var5 = var2[var4];
         if (!var5.equals("")) {
            String var6 = var1 + "/" + var5 + ".vsh";
            String var7 = var1 + "/" + var5 + ".fsh";
            a(var0, var6, var3);
            a(var0, var7, var3);
         }
      }
   }

   private static void a(net.optifine.shaders.m var0, String var1, Map<String, o> var2) {
      String[] var3 = a(var0, var1);

      for (int var4 = 0; var4 < var3.length; var4++) {
         String var5 = var3[var4];
         o var6 = aq(var5, var1);
         if (var6 != null && !var6.getName().startsWith(m.aIL()) && (!var6.aIU() || a(var6, var3))) {
            String var7 = var6.getName();
            o var8 = (o)var2.get(var7);
            if (var8 != null) {
               if (!net.minecraft.src.a.a(var8.aIb(), var6.aIb())) {
                  net.minecraft.src.a.warn("Ambiguous shader option: " + var6.getName());
                  net.minecraft.src.a.warn(" - in " + net.minecraft.src.a.c(var8.aIR()) + ": " + var8.aIb());
                  net.minecraft.src.a.warn(" - in " + net.minecraft.src.a.c(var6.aIR()) + ": " + var6.aIb());
                  var8.setEnabled(false);
               }

               if (var8.getDescription() == null || var8.getDescription().length() <= 0) {
                  var8.jr(var6.getDescription());
               }

               var8.o(var6.aIR());
            } else {
               var2.put(var7, var6);
            }
         }
      }
   }

   private static boolean a(o var0, String[] var1) {
      for (int var2 = 0; var2 < var1.length; var2++) {
         String var3 = var1[var2];
         if (var0.jx(var3)) {
            return true;
         }
      }

      return false;
   }

   private static String[] a(net.optifine.shaders.m var0, String var1) {
      try {
         ArrayList var2 = new ArrayList();
         String var3 = a(var1, var0, 0, var2, 0);
         if (var3 == null) {
            return new String[0];
         } else {
            ByteArrayInputStream var4 = new ByteArrayInputStream(var3.getBytes());
            return net.minecraft.src.a.g(var4);
         }
      } catch (IOException var6) {
         net.minecraft.src.a.fQ(var6.getClass().getName() + ": " + var6.getMessage());
         return new String[0];
      }
   }

   private static o aq(String var0, String var1) {
      o var2 = null;
      if (var2 == null) {
         var2 = t.ao(var0, var1);
      }

      if (var2 == null) {
         var2 = v.ao(var0, var1);
      }

      if (var2 != null) {
         return var2;
      } else {
         if (var2 == null) {
            var2 = u.ao(var0, var1);
         }

         if (var2 == null) {
            var2 = w.ao(var0, var1);
         }

         return var2 != null && eLd.contains(var2.getName()) ? var2 : null;
      }
   }

   private static Set<String> aIZ() {
      HashSet var0 = new HashSet();
      var0.add("shadowMapResolution");
      var0.add("shadowMapFov");
      var0.add("shadowDistance");
      var0.add("shadowDistanceRenderMul");
      var0.add("shadowIntervalSize");
      var0.add("generateShadowMipmap");
      var0.add("generateShadowColorMipmap");
      var0.add("shadowHardwareFiltering");
      var0.add("shadowHardwareFiltering0");
      var0.add("shadowHardwareFiltering1");
      var0.add("shadowtex0Mipmap");
      var0.add("shadowtexMipmap");
      var0.add("shadowtex1Mipmap");
      var0.add("shadowcolor0Mipmap");
      var0.add("shadowColor0Mipmap");
      var0.add("shadowcolor1Mipmap");
      var0.add("shadowColor1Mipmap");
      var0.add("shadowtex0Nearest");
      var0.add("shadowtexNearest");
      var0.add("shadow0MinMagNearest");
      var0.add("shadowtex1Nearest");
      var0.add("shadow1MinMagNearest");
      var0.add("shadowcolor0Nearest");
      var0.add("shadowColor0Nearest");
      var0.add("shadowColor0MinMagNearest");
      var0.add("shadowcolor1Nearest");
      var0.add("shadowColor1Nearest");
      var0.add("shadowColor1MinMagNearest");
      var0.add("wetnessHalflife");
      var0.add("drynessHalflife");
      var0.add("eyeBrightnessHalflife");
      var0.add("centerDepthHalflife");
      var0.add("sunPathRotation");
      var0.add("ambientOcclusionLevel");
      var0.add("superSamplingLevel");
      var0.add("noiseTextureResolution");
      return var0;
   }

   public static aa[] a(Properties var0, o[] var1) {
      String var2 = "profile.";
      ArrayList var3 = new ArrayList();

      for (Object var5 : var0.keySet()) {
         String var6 = (String)var5;
         if (var6.startsWith("profile.")) {
            String var7 = var6.substring("profile.".length());
            var0.getProperty(var6);
            HashSet var8 = new HashSet();
            aa var9 = a(var7, var0, var8, var1);
            if (var9 != null) {
               var3.add(var9);
            }
         }
      }

      return var3.size() <= 0 ? null : var3.toArray(new aa[var3.size()]);
   }

   public static Map<String, net.optifine.expr.m> b(Properties var0, o[] var1) {
      String var2 = "program.";
      Pattern var3 = Pattern.compile("program\\.([^.]+)\\.enabled");
      HashMap var4 = new HashMap();

      for (Object var6 : var0.keySet()) {
         String var7 = (String)var6;
         Matcher var8 = var3.matcher(var7);
         if (var8.matches()) {
            String var9 = var8.group(1);
            String var10 = var0.getProperty(var7).trim();
            net.optifine.expr.m var11 = c(var10, var1);
            if (var11 == null) {
               net.optifine.shaders.w.iI("Error parsing program condition: " + var7);
            } else {
               var4.put(var9, var11);
            }
         }
      }

      return var4;
   }

   private static net.optifine.expr.m c(String var0, o[] var1) {
      try {
         q var2 = new q(var1);
         net.optifine.expr.d var3 = new net.optifine.expr.d(var2);
         return var3.ii(var0);
      } catch (net.optifine.expr.u var5) {
         net.optifine.shaders.w.iJ(var5.getClass().getName() + ": " + var5.getMessage());
         return null;
      }
   }

   public static Set<String> c(Properties var0, o[] var1) {
      HashSet var2 = new HashSet();
      String var3 = var0.getProperty("sliders");
      if (var3 == null) {
         return var2;
      } else {
         String[] var4 = net.minecraft.src.a.V(var3, " ");

         for (int var5 = 0; var5 < var4.length; var5++) {
            String var6 = var4[var5];
            o var7 = ag.a(var6, var1);
            if (var7 == null) {
               net.minecraft.src.a.warn("Invalid shader option: " + var6);
            } else {
               var2.add(var6);
            }
         }

         return var2;
      }
   }

   private static aa a(String var0, Properties var1, Set<String> var2, o[] var3) {
      String var4 = "profile.";
      String var5 = "profile." + var0;
      if (var2.contains(var5)) {
         net.minecraft.src.a.warn("[Shaders] Profile already parsed: " + var0);
         return null;
      } else {
         var2.add(var0);
         aa var6 = new aa(var0);
         String var7 = var1.getProperty(var5);
         String[] var8 = net.minecraft.src.a.V(var7, " ");

         for (int var9 = 0; var9 < var8.length; var9++) {
            String var10 = var8[var9];
            if (var10.startsWith("profile.")) {
               String var11 = var10.substring("profile.".length());
               aa var12 = a(var11, var1, var2, var3);
               if (var6 != null) {
                  var6.a(var12);
                  var6.j(var12.aJd());
               }
            } else {
               String[] var16 = net.minecraft.src.a.V(var10, ":=");
               if (var16.length == 1) {
                  String var17 = var16[0];
                  boolean var13 = true;
                  if (var17.startsWith("!")) {
                     var13 = false;
                     var17 = var17.substring(1);
                  }

                  String var14 = "program.";
                  if (var17.startsWith("program.")) {
                     String var15 = var17.substring("program.".length());
                     if (!ah.iZ(var15)) {
                        net.minecraft.src.a.warn("Invalid program: " + var15 + " in profile: " + var6.getName());
                     } else if (var13) {
                        var6.jP(var15);
                     } else {
                        var6.jO(var15);
                     }
                  } else {
                     o var21 = ag.a(var17, var3);
                     if (!(var21 instanceof t)) {
                        net.minecraft.src.a.warn("[Shaders] Invalid option: " + var17);
                     } else {
                        var6.ar(var17, String.valueOf(var13));
                        var21.N(true);
                     }
                  }
               } else if (var16.length != 2) {
                  net.minecraft.src.a.warn("[Shaders] Invalid option value: " + var10);
               } else {
                  String var18 = var16[0];
                  String var19 = var16[1];
                  o var20 = ag.a(var18, var3);
                  if (var20 == null) {
                     net.minecraft.src.a.warn("[Shaders] Invalid option: " + var10);
                  } else if (!var20.jt(var19)) {
                     net.minecraft.src.a.warn("[Shaders] Invalid value: " + var10);
                  } else {
                     var20.N(true);
                     var6.ar(var18, var19);
                  }
               }
            }
         }

         return var6;
      }
   }

   public static Map<String, j> a(Properties var0, aa[] var1, o[] var2) {
      HashMap var3 = new HashMap();
      a("screen", var0, var3, var1, var2);
      return var3.isEmpty() ? null : var3;
   }

   private static boolean a(String var0, Properties var1, Map<String, j> var2, aa[] var3, o[] var4) {
      String var5 = var1.getProperty(var0);
      if (var5 == null) {
         return false;
      } else {
         ArrayList var6 = new ArrayList();
         HashSet var7 = new HashSet();
         String[] var8 = net.minecraft.src.a.V(var5, " ");

         for (int var9 = 0; var9 < var8.length; var9++) {
            String var10 = var8[var9];
            if (var10.equals("<empty>")) {
               var6.add(null);
            } else if (var7.contains(var10)) {
               net.minecraft.src.a.warn("[Shaders] Duplicate option: " + var10 + ", key: " + var0);
            } else {
               var7.add(var10);
               if (var10.equals("<profile>")) {
                  if (var3 == null) {
                     net.minecraft.src.a.warn("[Shaders] Option profile can not be used, no profiles defined: " + var10 + ", key: " + var0);
                  } else {
                     p var11 = new p(var3, var4);
                     var6.add(var11);
                  }
               } else if (var10.equals("*")) {
                  r var15 = new r("<rest>");
                  var6.add(var15);
               } else if (var10.startsWith("[") && var10.endsWith("]")) {
                  String var17 = aj.j(var10, "[", "]");
                  if (!var17.matches("^[a-zA-Z0-9_]+$")) {
                     net.minecraft.src.a.warn("[Shaders] Invalid screen: " + var10 + ", key: " + var0);
                  } else if (!a("screen." + var17, var1, var2, var3, var4)) {
                     net.minecraft.src.a.warn("[Shaders] Invalid screen: " + var10 + ", key: " + var0);
                  } else {
                     s var12 = new s(var17);
                     var6.add(var12);
                  }
               } else {
                  o var16 = ag.a(var10, var4);
                  if (var16 == null) {
                     net.minecraft.src.a.warn("[Shaders] Invalid option: " + var10 + ", key: " + var0);
                     var6.add(null);
                  } else {
                     var16.N(true);
                     var6.add(var16);
                  }
               }
            }
         }

         o[] var13 = var6.toArray(new o[var6.size()]);
         String var14 = var1.getProperty(var0 + ".columns");
         int var18 = net.minecraft.src.a.x(var14, 2);
         j var19 = new j(var0, var13, var18);
         var2.put(var0, var19);
         return true;
      }
   }

   public static BufferedReader a(BufferedReader var0, String var1, net.optifine.shaders.m var2, int var3, List<String> var4, int var5) {
      String var6 = "/";
      int var7 = var1.lastIndexOf("/");
      if (var7 >= 0) {
         var6 = var1.substring(0, var7);
      }

      CharArrayWriter var8 = new CharArrayWriter();
      int var9 = -1;
      LinkedHashSet var10 = new LinkedHashSet();
      int var11 = 1;

      while (true) {
         String var12 = var0.readLine();
         if (var12 == null) {
            char[] var21 = var8.toCharArray();
            if (var9 >= 0 && var10.size() > 0) {
               StringBuilder var24 = new StringBuilder();

               for (l var30 : var10) {
                  var24.append("#define ");
                  var24.append(var30.getName());
                  var24.append(" ");
                  var24.append(var30.Tz());
                  var24.append("\n");
               }

               String var28 = var24.toString();
               StringBuilder var31 = new StringBuilder(new String(var21));
               var31.insert(var9, var28);
               String var32 = var31.toString();
               var21 = var32.toCharArray();
            }

            CharArrayReader var25 = new CharArrayReader(var21);
            return new BufferedReader(var25);
         }

         if (var9 < 0) {
            Matcher var13 = eLb.matcher(var12);
            if (var13.matches()) {
               String var14 = m.aIN() + m.aIO();
               String var15 = var12 + "\n" + var14;
               String var16 = "#line " + (var11 + 1) + " " + var3;
               var12 = var15 + var16;
               var9 = var8.size() + var15.length();
            }
         }

         Matcher var20 = eLc.matcher(var12);
         if (var20.matches()) {
            String var22 = var20.group(1);
            boolean var26 = var22.startsWith("/");
            String var29 = var26 ? "/shaders" + var22 : var6 + "/" + var22;
            if (!var4.contains(var29)) {
               var4.add(var29);
            }

            int var17 = var4.indexOf(var29) + 1;
            var12 = a(var29, var2, var17, var4, var5);
            if (var12 == null) {
               throw new IOException("Included file not found: " + var1);
            }

            if (var12.endsWith("\n")) {
               var12 = var12.substring(0, var12.length() - 1);
            }

            String var18 = "#line 1 " + var17 + "\n";
            if (var12.startsWith("#version ")) {
               var18 = "";
            }

            var12 = var18 + var12 + "\n#line " + (var11 + 1) + " " + var3;
         }

         if (var9 >= 0 && var12.contains(m.aIL())) {
            l[] var23 = a(var12, m.aIM());
            var10.addAll(Arrays.asList(var23));
         }

         var8.write(var12);
         var8.write("\n");
         var11++;
      }
   }

   private static l[] a(String var0, l[] var1) {
      ArrayList var2 = new ArrayList();

      for (int var3 = 0; var3 < var1.length; var3++) {
         l var4 = var1[var3];
         if (var0.contains(var4.getName())) {
            var2.add(var4);
         }
      }

      return var2.toArray(new l[var2.size()]);
   }

   private static String a(String var0, net.optifine.shaders.m var1, int var2, List<String> var3, int var4) {
      if (var4 >= 10) {
         throw new IOException("#include depth exceeded: " + var4 + ", file: " + var0);
      } else {
         var4++;
         InputStream var5 = var1.iB(var0);
         if (var5 == null) {
            return null;
         } else {
            InputStreamReader var6 = new InputStreamReader(var5, StandardCharsets.US_ASCII);
            BufferedReader var7 = new BufferedReader(var6);
            var7 = a(var7, var0, var1, var2, var3, var4);
            CharArrayWriter var8 = new CharArrayWriter();

            while (true) {
               String var9 = var7.readLine();
               if (var9 == null) {
                  return var8.toString();
               }

               var8.write(var9);
               var8.write("\n");
            }
         }
      }
   }

   public static net.optifine.shaders.uniform.b e(Properties var0) {
      String var1 = "uniform";
      String var2 = "variable";
      String var3 = "uniform.";
      String var4 = "variable.";
      HashMap var5 = new HashMap();
      ArrayList var6 = new ArrayList();

      for (Object var8 : var0.keySet()) {
         String var9 = (String)var8;
         String[] var10 = net.minecraft.src.a.V(var9, ".");
         if (var10.length == 3) {
            String var11 = var10[0];
            String var12 = var10[1];
            String var13 = var10[2];
            String var14 = var0.getProperty(var9).trim();
            if (var5.containsKey(var13)) {
               net.optifine.shaders.w.iJ("Expression already defined: " + var13);
            } else if (var11.equals("uniform") || var11.equals("variable")) {
               net.optifine.shaders.w.info("Custom " + var11 + ": " + var13);
               net.optifine.shaders.uniform.a var15 = a(var11, var13, var12, var14, var5);
               if (var15 != null) {
                  var5.put(var13, var15.aJo());
                  if (!var11.equals("variable")) {
                     var6.add(var15);
                  }
               }
            }
         }
      }

      if (var6.size() <= 0) {
         return null;
      } else {
         net.optifine.shaders.uniform.a[] var16 = var6.toArray(new net.optifine.shaders.uniform.a[var6.size()]);
         return new net.optifine.shaders.uniform.b(var16, var5);
      }
   }

   private static net.optifine.shaders.uniform.a a(String var0, String var1, String var2, String var3, Map<String, net.optifine.expr.l> var4) {
      try {
         net.optifine.shaders.uniform.r var5 = net.optifine.shaders.uniform.r.kb(var2);
         if (var5 == null) {
            net.optifine.shaders.w.iJ("Unknown " + var0 + " type: " + var5);
            return null;
         } else {
            net.optifine.shaders.uniform.c var6 = new net.optifine.shaders.uniform.c(var4);
            net.optifine.expr.d var7 = new net.optifine.expr.d(var6);
            net.optifine.expr.l var8 = var7.ij(var3);
            net.optifine.expr.f var9 = var8.aDc();
            if (!var5.a(var9)) {
               net.optifine.shaders.w.iJ("Expression type does not match " + var0 + " type, expression: " + var9 + ", " + var0 + ": " + var5 + " " + var1);
               return null;
            } else {
               var8 = a(var8);
               return new net.optifine.shaders.uniform.a(var1, var5, var8);
            }
         }
      } catch (net.optifine.expr.u var11) {
         net.optifine.shaders.w.iJ(var11.getClass().getName() + ": " + var11.getMessage());
         return null;
      }
   }

   private static net.optifine.expr.l a(net.optifine.expr.l var0) {
      return (net.optifine.expr.l)(var0 instanceof net.optifine.expr.o
         ? new net.optifine.expr.c((net.optifine.expr.o)var0)
         : (var0 instanceof net.optifine.expr.p ? new net.optifine.expr.b((net.optifine.expr.p)var0) : var0));
   }

   public static void f(Properties var0) {
      for (Object var2 : var0.keySet()) {
         String var3 = (String)var2;
         String[] var4 = net.minecraft.src.a.V(var3, ".");
         if (var4.length == 2) {
            String var5 = var4[0];
            String var6 = var4[1];
            if (var5.equals("alphaTest")) {
               net.optifine.shaders.s var7 = ah.iH(var6);
               if (var7 == null) {
                  net.optifine.shaders.w.iI("Invalid program name: " + var6);
               } else {
                  String var8 = var0.getProperty(var3).trim();
                  net.optifine.render.e var9 = jB(var8);
                  if (var9 != null) {
                     var7.c(var9);
                  }
               }
            }
         }
      }
   }

   private static net.optifine.render.e jB(String var0) {
      String[] var1 = net.minecraft.src.a.V(var0, " ");
      if (var1.length == 1) {
         String var2 = var1[0];
         if (var2.equals("off") || var2.equals("false")) {
            return new net.optifine.render.e(false);
         }
      } else if (var1.length == 2) {
         String var6 = var1[0];
         String var3 = var1[1];
         Integer var4 = eLe.get(var6);
         float var5 = net.minecraft.src.a.b(var3, -1.0F);
         if (var4 != null && var5 >= 0.0F) {
            return new net.optifine.render.e(true, var4, var5);
         }
      }

      net.optifine.shaders.w.iI("Invalid alpha test: " + var0);
      return null;
   }

   public static void g(Properties var0) {
      for (Object var2 : var0.keySet()) {
         String var3 = (String)var2;
         String[] var4 = net.minecraft.src.a.V(var3, ".");
         if (var4.length == 2) {
            String var5 = var4[0];
            String var6 = var4[1];
            if (var5.equals("blend")) {
               net.optifine.shaders.s var7 = ah.iH(var6);
               if (var7 == null) {
                  net.optifine.shaders.w.iI("Invalid program name: " + var6);
               } else {
                  String var8 = var0.getProperty(var3).trim();
                  net.optifine.render.f var9 = jC(var8);
                  if (var9 != null) {
                     var7.c(var9);
                  }
               }
            }
         }
      }
   }

   private static net.optifine.render.f jC(String var0) {
      String[] var1 = net.minecraft.src.a.V(var0, " ");
      if (var1.length == 1) {
         String var2 = var1[0];
         if (var2.equals("off") || var2.equals("false")) {
            return new net.optifine.render.f(false);
         }
      } else if (var1.length == 2 || var1.length == 4) {
         String var10 = var1[0];
         String var3 = var1[1];
         String var4 = var10;
         String var5 = var3;
         if (var1.length == 4) {
            var4 = var1[2];
            var5 = var1[3];
         }

         Integer var6 = eLf.get(var10);
         Integer var7 = eLf.get(var3);
         Integer var8 = eLf.get(var4);
         Integer var9 = eLf.get(var5);
         if (var6 != null && var7 != null && var8 != null && var9 != null) {
            return new net.optifine.render.f(true, var6, var7, var8, var9);
         }
      }

      net.optifine.shaders.w.iI("Invalid blend mode: " + var0);
      return null;
   }

   public static void h(Properties var0) {
      for (Object var2 : var0.keySet()) {
         String var3 = (String)var2;
         String[] var4 = net.minecraft.src.a.V(var3, ".");
         if (var4.length == 2) {
            String var5 = var4[0];
            String var6 = var4[1];
            if (var5.equals("scale")) {
               net.optifine.shaders.s var7 = ah.iH(var6);
               if (var7 == null) {
                  net.optifine.shaders.w.iI("Invalid program name: " + var6);
               } else {
                  String var8 = var0.getProperty(var3).trim();
                  i var9 = jD(var8);
                  if (var9 != null) {
                     var7.a(var9);
                  }
               }
            }
         }
      }
   }

   private static i jD(String var0) {
      String[] var1 = net.minecraft.src.a.V(var0, " ");
      float var2 = net.minecraft.src.a.b(var1[0], -1.0F);
      float var3 = 0.0F;
      float var4 = 0.0F;
      if (var1.length > 1) {
         if (var1.length != 3) {
            net.optifine.shaders.w.iI("Invalid render scale: " + var0);
            return null;
         }

         var3 = net.minecraft.src.a.b(var1[1], -1.0F);
         var4 = net.minecraft.src.a.b(var1[2], -1.0F);
      }

      if (net.minecraft.src.a.G(var2, 0.0F, 1.0F) && net.minecraft.src.a.G(var3, 0.0F, 1.0F) && net.minecraft.src.a.G(var4, 0.0F, 1.0F)) {
         return new i(var2, var3, var4);
      } else {
         net.optifine.shaders.w.iI("Invalid render scale: " + var0);
         return null;
      }
   }

   public static void i(Properties var0) {
      for (Object var2 : var0.keySet()) {
         String var3 = (String)var2;
         String[] var4 = net.minecraft.src.a.V(var3, ".");
         if (var4.length == 3) {
            String var5 = var4[0];
            String var6 = var4[1];
            String var7 = var4[2];
            if (var5.equals("flip")) {
               net.optifine.shaders.s var8 = ah.iH(var6);
               if (var8 == null) {
                  net.optifine.shaders.w.iI("Invalid program name: " + var6);
               } else {
                  Boolean[] var9 = var8.aFx();
                  int var10 = ah.iW(var7);
                  if (var10 >= 0 && var10 < var9.length) {
                     String var11 = var0.getProperty(var3).trim();
                     Boolean var12 = net.minecraft.src.a.a(var11, null);
                     if (var12 == null) {
                        net.optifine.shaders.w.iI("Invalid boolean value: " + var11);
                     } else {
                        var9[var10] = var12;
                     }
                  } else {
                     net.optifine.shaders.w.iI("Invalid buffer name: " + var7);
                  }
               }
            }
         }
      }
   }

   private static Map<String, Integer> aJa() {
      HashMap var0 = new HashMap();
      var0.put("NEVER", new Integer(512));
      var0.put("LESS", new Integer(513));
      var0.put("EQUAL", new Integer(514));
      var0.put("LEQUAL", new Integer(515));
      var0.put("GREATER", new Integer(516));
      var0.put("NOTEQUAL", new Integer(517));
      var0.put("GEQUAL", new Integer(518));
      var0.put("ALWAYS", new Integer(519));
      return Collections.unmodifiableMap(var0);
   }

   private static Map<String, Integer> aJb() {
      HashMap var0 = new HashMap();
      var0.put("ZERO", new Integer(0));
      var0.put("ONE", new Integer(1));
      var0.put("SRC_COLOR", new Integer(768));
      var0.put("ONE_MINUS_SRC_COLOR", new Integer(769));
      var0.put("DST_COLOR", new Integer(774));
      var0.put("ONE_MINUS_DST_COLOR", new Integer(775));
      var0.put("SRC_ALPHA", new Integer(770));
      var0.put("ONE_MINUS_SRC_ALPHA", new Integer(771));
      var0.put("DST_ALPHA", new Integer(772));
      var0.put("ONE_MINUS_DST_ALPHA", new Integer(773));
      var0.put("CONSTANT_COLOR", new Integer(32769));
      var0.put("ONE_MINUS_CONSTANT_COLOR", new Integer(32770));
      var0.put("CONSTANT_ALPHA", new Integer(32771));
      var0.put("ONE_MINUS_CONSTANT_ALPHA", new Integer(32772));
      var0.put("SRC_ALPHA_SATURATE", new Integer(776));
      return Collections.unmodifiableMap(var0);
   }
}
