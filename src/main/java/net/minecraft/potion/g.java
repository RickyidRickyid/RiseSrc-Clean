package net.minecraft.potion;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import net.minecraft.util.bl;
import net.optifine.s;

public class g {
   public static final String dkF = null;
   public static final String dkG = "-0+1-2-3&4-4+13";
   public static final String dkH = "+0-1-2-3&4-4+13";
   public static final String dkI = "-0-1+2-3&4-4+13";
   public static final String dkJ = "-0+3-4+13";
   public static final String dkK = "+0-1+2-3&4-4+13";
   public static final String dkL = "+0-1-2+3&4-4+13";
   public static final String dkM = "+0+1-2-3&4-4+13";
   public static final String dkN = "-5+6-7";
   public static final String dkO = "+5-6-7";
   public static final String dkP = "+14&13-13";
   public static final String dkQ = "-0+1+2-3+13&4-4";
   public static final String dkR = "+0-1+2+3+13&4-4";
   public static final String dkS = "+0+1-2+3&4-4+13";
   private static final Map<Integer, String> dkT = Maps.newHashMap();
   private static final Map<Integer, String> dkU = Maps.newHashMap();
   private static final Map<Integer, Integer> dkV = Maps.newHashMap();
   private static final String[] dkW = new String[]{
      "potion.prefix.mundane",
      "potion.prefix.uninteresting",
      "potion.prefix.bland",
      "potion.prefix.clear",
      "potion.prefix.milky",
      "potion.prefix.diffuse",
      "potion.prefix.artless",
      "potion.prefix.thin",
      "potion.prefix.awkward",
      "potion.prefix.flat",
      "potion.prefix.bulky",
      "potion.prefix.bungling",
      "potion.prefix.buttered",
      "potion.prefix.smooth",
      "potion.prefix.suave",
      "potion.prefix.debonair",
      "potion.prefix.thick",
      "potion.prefix.elegant",
      "potion.prefix.fancy",
      "potion.prefix.charming",
      "potion.prefix.dashing",
      "potion.prefix.refined",
      "potion.prefix.cordial",
      "potion.prefix.sparkling",
      "potion.prefix.potent",
      "potion.prefix.foul",
      "potion.prefix.odorless",
      "potion.prefix.rank",
      "potion.prefix.harsh",
      "potion.prefix.acrid",
      "potion.prefix.gross",
      "potion.prefix.stinky"
   };

   public static boolean ax(int var0, int var1) {
      return (var0 & 1 << var1) != 0;
   }

   private static int ay(int var0, int var1) {
      return ax(var0, var1) ? 1 : 0;
   }

   private static int az(int var0, int var1) {
      return ax(var0, var1) ? 0 : 1;
   }

   public static int gJ(int var0) {
      return g(var0, 5, 4, 3, 2, 1);
   }

   public static int d(Collection<d> var0) {
      int var1 = 3694022;
      if (var0 != null && !var0.isEmpty()) {
         float var2 = 0.0F;
         float var3 = 0.0F;
         float var4 = 0.0F;
         float var5 = 0.0F;

         for (d var7 : var0) {
            if (var7.ajT()) {
               int var8 = a.djJ[var7.ajQ()].ajO();
               if (net.minecraft.src.a.api()) {
                  var8 = s.bE(var7.ajQ(), var8);
               }

               for (int var9 = 0; var9 <= var7.ajR(); var9++) {
                  var2 += (float)(var8 >> 16 & 0xFF) / 255.0F;
                  var3 += (float)(var8 >> 8 & 0xFF) / 255.0F;
                  var4 += (float)(var8 & 0xFF) / 255.0F;
                  var5++;
               }
            }
         }

         if (var5 == 0.0F) {
            return 0;
         } else {
            var2 = var2 / var5 * 255.0F;
            var3 = var3 / var5 * 255.0F;
            var4 = var4 / var5 * 255.0F;
            return (int)var2 << 16 | (int)var3 << 8 | (int)var4;
         }
      } else {
         return net.minecraft.src.a.api() ? s.bE(0, 3694022) : 3694022;
      }
   }

   public static boolean e(Collection<d> var0) {
      for (d var2 : var0) {
         if (!var2.ajS()) {
            return false;
         }
      }

      return true;
   }

   public static int q(int var0, boolean var1) {
      Integer var2 = bl.hK(var0);
      if (!var1) {
         if (dkV.containsKey(var2)) {
            return dkV.get(var2);
         } else {
            int var3 = d(r(var2, false));
            dkV.put(var2, var3);
            return var3;
         }
      } else {
         return d(r(var2, true));
      }
   }

   public static String gK(int var0) {
      int var1 = gJ(var0);
      return dkW[var1];
   }

   private static int a(boolean var0, boolean var1, boolean var2, int var3, int var4, int var5, int var6) {
      int var7 = 0;
      if (var0) {
         var7 = az(var6, var4);
      } else if (var3 != -1) {
         if (var3 == 0 && gL(var6) == var4) {
            var7 = 1;
         } else if (var3 == 1 && gL(var6) > var4) {
            var7 = 1;
         } else if (var3 == 2 && gL(var6) < var4) {
            var7 = 1;
         }
      } else {
         var7 = ay(var6, var4);
      }

      if (var1) {
         var7 *= var5;
      }

      if (var2) {
         var7 *= -1;
      }

      return var7;
   }

   private static int gL(int var0) {
      int var1;
      for (var1 = 0; var0 > 0; var1++) {
         var0 &= var0 - 1;
      }

      return var1;
   }

   private static int c(String var0, int var1, int var2, int var3) {
      if (var1 < var0.length() && var2 >= 0 && var1 < var2) {
         int var4 = var0.indexOf(124, var1);
         if (var4 >= 0 && var4 < var2) {
            int var17 = c(var0, var1, var4 - 1, var3);
            if (var17 > 0) {
               return var17;
            } else {
               int var19 = c(var0, var4 + 1, var2, var3);
               return var19 > 0 ? var19 : 0;
            }
         } else {
            int var5 = var0.indexOf(38, var1);
            if (var5 >= 0 && var5 < var2) {
               int var18 = c(var0, var1, var5 - 1, var3);
               if (var18 <= 0) {
                  return 0;
               } else {
                  int var20 = c(var0, var5 + 1, var2, var3);
                  return var20 <= 0 ? 0 : (var18 > var20 ? var18 : var20);
               }
            } else {
               boolean var6 = false;
               boolean var7 = false;
               boolean var8 = false;
               boolean var9 = false;
               boolean var10 = false;
               byte var11 = -1;
               int var12 = 0;
               int var13 = 0;
               int var14 = 0;

               for (int var15 = var1; var15 < var2; var15++) {
                  char var16 = var0.charAt(var15);
                  if (var16 >= '0' && var16 <= '9') {
                     if (var6) {
                        var13 = var16 - '0';
                        var7 = true;
                     } else {
                        var12 *= 10;
                        var12 += var16 - '0';
                        var8 = true;
                     }
                  } else if (var16 == '*') {
                     var6 = true;
                  } else if (var16 == '!') {
                     if (var8) {
                        var14 += a(var9, var7, var10, var11, var12, var13, var3);
                        var9 = false;
                        var10 = false;
                        var6 = false;
                        var7 = false;
                        var8 = false;
                        var13 = 0;
                        var12 = 0;
                        var11 = -1;
                     }

                     var9 = true;
                  } else if (var16 == '-') {
                     if (var8) {
                        var14 += a(var9, var7, var10, var11, var12, var13, var3);
                        var9 = false;
                        var10 = false;
                        var6 = false;
                        var7 = false;
                        var8 = false;
                        var13 = 0;
                        var12 = 0;
                        var11 = -1;
                     }

                     var10 = true;
                  } else if (var16 != '=' && var16 != '<' && var16 != '>') {
                     if (var16 == '+' && var8) {
                        var14 += a(var9, var7, var10, var11, var12, var13, var3);
                        var9 = false;
                        var10 = false;
                        var6 = false;
                        var7 = false;
                        var8 = false;
                        var13 = 0;
                        var12 = 0;
                        var11 = -1;
                     }
                  } else {
                     if (var8) {
                        var14 += a(var9, var7, var10, var11, var12, var13, var3);
                        var9 = false;
                        var10 = false;
                        var6 = false;
                        var7 = false;
                        var8 = false;
                        var13 = 0;
                        var12 = 0;
                        var11 = -1;
                     }

                     if (var16 == '=') {
                        var11 = 0;
                     } else if (var16 == '<') {
                        var11 = 2;
                     } else if (var16 == '>') {
                        var11 = 1;
                     }
                  }
               }

               if (var8) {
                  var14 += a(var9, var7, var10, var11, var12, var13, var3);
               }

               return var14;
            }
         }
      } else {
         return 0;
      }
   }

   public static List<d> r(int var0, boolean var1) {
      ArrayList var2 = null;

      for (a var6 : a.djJ) {
         if (var6 != null && (!var6.ajN() || var1)) {
            String var7 = dkT.get(var6.getId());
            if (var7 != null) {
               int var8 = c(var7, 0, var7.length(), var0);
               if (var8 > 0) {
                  int var9 = 0;
                  String var10 = dkU.get(var6.getId());
                  if (var10 != null) {
                     var9 = c(var10, 0, var10.length(), var0);
                     if (var9 < 0) {
                        var9 = 0;
                     }
                  }

                  if (var6.ajI()) {
                     var8 = 1;
                  } else {
                     var8 = 1200 * (var8 * 3 + (var8 - 1) * 2);
                     var8 >>= var9;
                     var8 = (int)Math.round((double)var8 * var6.ajM());
                     if ((var0 & 16384) != 0) {
                        var8 = (int)Math.round((double)var8 * 0.75 + 0.5);
                     }
                  }

                  if (var2 == null) {
                     var2 = Lists.newArrayList();
                  }

                  d var11 = new d(var6.getId(), var8, var9);
                  if ((var0 & 16384) != 0) {
                     var11.bW(true);
                  }

                  var2.add(var11);
               }
            }
         }
      }

      return var2;
   }

   private static int a(int var0, int var1, boolean var2, boolean var3, boolean var4) {
      if (var4) {
         if (!ax(var0, var1)) {
            return 0;
         }
      } else if (var2) {
         var0 &= ~(1 << var1);
      } else if (var3) {
         if ((var0 & 1 << var1) == 0) {
            var0 |= 1 << var1;
         } else {
            var0 &= ~(1 << var1);
         }
      } else {
         var0 |= 1 << var1;
      }

      return var0;
   }

   public static int e(int var0, String var1) {
      boolean var2 = false;
      int var3 = var1.length();
      boolean var4 = false;
      boolean var5 = false;
      boolean var6 = false;
      boolean var7 = false;
      int var8 = 0;

      for (int var9 = 0; var9 < var3; var9++) {
         char var10 = var1.charAt(var9);
         if (var10 >= '0' && var10 <= '9') {
            var8 *= 10;
            var8 += var10 - '0';
            var4 = true;
         } else if (var10 == '!') {
            if (var4) {
               var0 = a(var0, var8, var6, var5, var7);
               var7 = false;
               var5 = false;
               var6 = false;
               var4 = false;
               var8 = 0;
            }

            var5 = true;
         } else if (var10 == '-') {
            if (var4) {
               var0 = a(var0, var8, var6, var5, var7);
               var7 = false;
               var5 = false;
               var6 = false;
               var4 = false;
               var8 = 0;
            }

            var6 = true;
         } else if (var10 == '+') {
            if (var4) {
               var0 = a(var0, var8, var6, var5, var7);
               var7 = false;
               var5 = false;
               var6 = false;
               var4 = false;
               var8 = 0;
            }
         } else if (var10 == '&') {
            if (var4) {
               var0 = a(var0, var8, var6, var5, var7);
               var7 = false;
               var5 = false;
               var6 = false;
               var4 = false;
               var8 = 0;
            }

            var7 = true;
         }
      }

      if (var4) {
         var0 = a(var0, var8, var6, var5, var7);
      }

      return var0 & 32767;
   }

   public static int g(int var0, int var1, int var2, int var3, int var4, int var5) {
      return (ax(var0, var1) ? 16 : 0) | (ax(var0, var2) ? 8 : 0) | (ax(var0, var3) ? 4 : 0) | (ax(var0, var4) ? 2 : 0) | (ax(var0, var5) ? 1 : 0);
   }

   static {
      dkT.put(a.djV.getId(), "0 & !1 & !2 & !3 & 0+6");
      dkT.put(a.djM.getId(), "!0 & 1 & !2 & !3 & 1+6");
      dkT.put(a.djX.getId(), "0 & 1 & !2 & !3 & 0+6");
      dkT.put(a.djR.getId(), "0 & !1 & 2 & !3");
      dkT.put(a.dke.getId(), "!0 & !1 & 2 & !3 & 2+6");
      dkT.put(a.dkd.getId(), "!0 & !1 & !2 & 3 & 3+6");
      dkT.put(a.djS.getId(), "!0 & !1 & 2 & 3");
      dkT.put(a.djN.getId(), "!0 & 1 & !2 & 3 & 3+6");
      dkT.put(a.djQ.getId(), "0 & !1 & !2 & 3 & 3+6");
      dkT.put(a.dkb.getId(), "!0 & 1 & 2 & !3 & 2+6");
      dkT.put(a.djZ.getId(), "!0 & 1 & 2 & 3 & 2+6");
      dkT.put(a.djY.getId(), "0 & !1 & 2 & 3 & 2+6");
      dkT.put(a.djT.getId(), "0 & 1 & !2 & 3 & 3+6");
      dkU.put(a.djM.getId(), "5");
      dkU.put(a.djO.getId(), "5");
      dkU.put(a.djQ.getId(), "5");
      dkU.put(a.djV.getId(), "5");
      dkU.put(a.djS.getId(), "5");
      dkU.put(a.djR.getId(), "5");
      dkU.put(a.djW.getId(), "5");
      dkU.put(a.dke.getId(), "5");
      dkU.put(a.djT.getId(), "5");
   }
}
