package net.minecraft.command;

import com.google.common.base.Predicate;
import com.google.common.base.Predicates;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.entity.Entity;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.bt;
import net.minecraft.world.World;

public class az {
   private static final Pattern crO = Pattern.compile("^@([pare])(?:\\[([\\w=,!-]*)\\])?$");
   private static final Pattern crP = Pattern.compile("\\G([-!]?[\\w-]*)(?:$|,)");
   private static final Pattern crQ = Pattern.compile("\\G(\\w+)=([-!]?[\\w-]*)(?:$|,)");
   private static final Set<String> crR = Sets.newHashSet(new String[]{"x", "y", "z", "dx", "dy", "dz", "rm", "r"});

   public static net.minecraft.entity.player.e j(aw var0, String var1) {
      return b(var0, var1, net.minecraft.entity.player.e.class);
   }

   public static <T extends Entity> T b(aw var0, String var1, Class<? extends T> var2) {
      List var3 = c(var0, var1, var2);
      return (T)(var3.size() == 1 ? var3.get(0) : null);
   }

   public static net.minecraft.util.ba k(aw var0, String var1) {
      List var2 = c(var0, var1, Entity.class);
      if (var2.isEmpty()) {
         return null;
      } else {
         ArrayList var3 = Lists.newArrayList();

         for (Entity var5 : var2) {
            var3.add(var5.yJ());
         }

         return a.z(var3);
      }
   }

   public static <T extends Entity> List<T> c(aw var0, String var1, Class<? extends T> var2) {
      Matcher var3 = crO.matcher(var1);
      if (var3.matches() && var0.c(1, "@")) {
         Map var4 = dY(var3.group(2));
         if (!b(var0, var4)) {
            return Collections.emptyList();
         } else {
            String var5 = var3.group(1);
            net.minecraft.util.b var6 = b(var4, var0.yY());
            List var7 = a(var0, var4);
            ArrayList var8 = Lists.newArrayList();

            for (World var10 : var7) {
               if (var10 != null) {
                  ArrayList var11 = Lists.newArrayList();
                  var11.addAll(a(var4, var5));
                  var11.addAll(i(var4));
                  var11.addAll(j(var4));
                  var11.addAll(k(var4));
                  var11.addAll(l(var4));
                  var11.addAll(m(var4));
                  var11.addAll(a(var4, var6));
                  var11.addAll(n(var4));
                  var8.addAll(a(var4, var2, var11, var5, var10, var6));
               }
            }

            return a(var8, var4, var0, var2, var5, var6);
         }
      } else {
         return Collections.emptyList();
      }
   }

   private static List<World> a(aw var0, Map<String, String> var1) {
      ArrayList var2 = Lists.newArrayList();
      if (o(var1)) {
         var2.add(var0.SQ());
      } else {
         Collections.addAll(var2, MinecraftServer.age().dnW);
      }

      return var2;
   }

   private static <T extends Entity> boolean b(aw var0, Map<String, String> var1) {
      String var2 = b(var1, "type");
      var2 = var2 != null && var2.startsWith("!") ? var2.substring(1) : var2;
      if (var2 != null && !net.minecraft.entity.n.eh(var2)) {
         net.minecraft.util.t var3 = new net.minecraft.util.t("commands.generic.entity.invalidType", var2);
         var3.asb().b(net.minecraft.util.an.dzn);
         var0.a(var3);
         return false;
      } else {
         return true;
      }
   }

   private static List<Predicate<Entity>> a(Map<String, String> var0, String var1) {
      ArrayList var2 = Lists.newArrayList();
      String var3 = b(var0, "type");
      boolean var4 = var3 != null && var3.startsWith("!");
      if (var4) {
         var3 = var3.substring(1);
      }

      boolean var5 = !var1.equals("e");
      boolean var6 = var1.equals("r") && var3 != null;
      if ((var3 == null || !var1.equals("e")) && !var6) {
         if (var5) {
            var2.add(new ba());
         }
      } else {
         var2.add(new be(var3, var4));
      }

      return var2;
   }

   private static List<Predicate<Entity>> i(Map<String, String> var0) {
      ArrayList var1 = Lists.newArrayList();
      int var2 = a(var0, "lm", -1);
      int var3 = a(var0, "l", -1);
      if (var2 > -1 || var3 > -1) {
         var1.add(new bf(var2, var3));
      }

      return var1;
   }

   private static List<Predicate<Entity>> j(Map<String, String> var0) {
      ArrayList var1 = Lists.newArrayList();
      int var2 = a(var0, "m", net.minecraft.world.ao.dHM.axq());
      if (var2 != net.minecraft.world.ao.dHM.axq()) {
         var1.add(new bg(var2));
      }

      return var1;
   }

   private static List<Predicate<Entity>> k(Map<String, String> var0) {
      ArrayList var1 = Lists.newArrayList();
      String var2 = b(var0, "team");
      boolean var3 = var2 != null && var2.startsWith("!");
      if (var3) {
         var2 = var2.substring(1);
      }

      if (var2 != null) {
         var1.add(new bh(var2, var3));
      }

      return var1;
   }

   private static List<Predicate<Entity>> l(Map<String, String> var0) {
      ArrayList var1 = Lists.newArrayList();
      Map var2 = p(var0);
      if (var2 != null && var2.size() > 0) {
         var1.add(new bi(var2));
      }

      return var1;
   }

   private static List<Predicate<Entity>> m(Map<String, String> var0) {
      ArrayList var1 = Lists.newArrayList();
      String var2 = b(var0, "name");
      boolean var3 = var2 != null && var2.startsWith("!");
      if (var3) {
         var2 = var2.substring(1);
      }

      if (var2 != null) {
         var1.add(new bj(var2, var3));
      }

      return var1;
   }

   private static List<Predicate<Entity>> a(Map<String, String> var0, net.minecraft.util.b var1) {
      ArrayList var2 = Lists.newArrayList();
      int var3 = a(var0, "rm", -1);
      int var4 = a(var0, "r", -1);
      if (var1 != null && (var3 >= 0 || var4 >= 0)) {
         int var5 = var3 * var3;
         int var6 = var4 * var4;
         var2.add(new bk(var1, var3, var5, var4, var6));
      }

      return var2;
   }

   private static List<Predicate<Entity>> n(Map<String, String> var0) {
      ArrayList var1 = Lists.newArrayList();
      if (var0.containsKey("rym") || var0.containsKey("ry")) {
         int var2 = ee(a(var0, "rym", 0));
         int var3 = ee(a(var0, "ry", 359));
         var1.add(new bl(var2, var3));
      }

      if (var0.containsKey("rxm") || var0.containsKey("rx")) {
         int var4 = ee(a(var0, "rxm", 0));
         int var5 = ee(a(var0, "rx", 359));
         var1.add(new bb(var4, var5));
      }

      return var1;
   }

   private static <T extends Entity> List<T> a(
      Map<String, String> var0, Class<? extends T> var1, List<Predicate<Entity>> var2, String var3, World var4, net.minecraft.util.b var5
   ) {
      ArrayList var6 = Lists.newArrayList();
      String var7 = b(var0, "type");
      var7 = var7 != null && var7.startsWith("!") ? var7.substring(1) : var7;
      boolean var8 = !var3.equals("e");
      boolean var9 = var3.equals("r") && var7 != null;
      int var10 = a(var0, "dx", 0);
      int var11 = a(var0, "dy", 0);
      int var12 = a(var0, "dz", 0);
      int var13 = a(var0, "r", -1);
      Predicate var14 = Predicates.and(var2);
      Predicate var15 = Predicates.and(net.minecraft.util.ah.dyW, var14);
      if (var5 != null) {
         int var16 = var4.dGo.size();
         int var17 = var4.dGi.size();
         boolean var18 = var16 < var17 / 16;
         if (var0.containsKey("dx") || var0.containsKey("dy") || var0.containsKey("dz")) {
            AxisAlignedBB var22 = b(var5, var10, var11, var12);
            if (var8 && var18 && !var9) {
               bc var20 = new bc(var22);
               var6.addAll(var4.b(var1, Predicates.and(var15, var20)));
            } else {
               var6.addAll(var4.a(var1, var22, var15));
            }
         } else if (var13 >= 0) {
            AxisAlignedBB var19 = new AxisAlignedBB(
               (double)(var5.xf() - var13),
               (double)(var5.xg() - var13),
               (double)(var5.xj() - var13),
               (double)(var5.xf() + var13 + 1),
               (double)(var5.xg() + var13 + 1),
               (double)(var5.xj() + var13 + 1)
            );
            if (var8 && var18 && !var9) {
               var6.addAll(var4.b(var1, var15));
            } else {
               var6.addAll(var4.a(var1, var19, var15));
            }
         } else if (var3.equals("a")) {
            var6.addAll(var4.b(var1, var14));
         } else if (var3.equals("p") || var3.equals("r") && !var9) {
            var6.addAll(var4.b(var1, var15));
         } else {
            var6.addAll(var4.a(var1, var15));
         }
      } else if (var3.equals("a")) {
         var6.addAll(var4.b(var1, var14));
      } else if (var3.equals("p") || var3.equals("r") && !var9) {
         var6.addAll(var4.b(var1, var15));
      } else {
         var6.addAll(var4.a(var1, var15));
      }

      return var6;
   }

   private static <T extends Entity> List<T> a(List<T> var0, Map<String, String> var1, aw var2, Class<? extends T> var3, String var4, net.minecraft.util.b var5) {
      int var6 = a(var1, "c", !var4.equals("a") && !var4.equals("e") ? 1 : 0);
      if (!var4.equals("p") && !var4.equals("a") && !var4.equals("e")) {
         if (var4.equals("r")) {
            Collections.shuffle((List<?>)var0);
         }
      } else if (var5 != null) {
         Collections.sort((List<Entity>)var0, new bd(var5));
      }

      Entity var7 = var2.SR();
      if (var7 != null && var3.isAssignableFrom(var7.getClass()) && var6 == 1 && var0.contains(var7) && !"r".equals(var4)) {
         var0 = Lists.newArrayList(new Entity[]{var7});
      }

      if (var6 != 0) {
         if (var6 < 0) {
            Collections.reverse((List<?>)var0);
         }

         var0 = var0.subList(0, Math.min(Math.abs(var6), var0.size()));
      }

      return (List<T>)var0;
   }

   private static AxisAlignedBB b(net.minecraft.util.b var0, int var1, int var2, int var3) {
      boolean var4 = var1 < 0;
      boolean var5 = var2 < 0;
      boolean var6 = var3 < 0;
      int var7 = var0.xf() + (var4 ? var1 : 0);
      int var8 = var0.xg() + (var5 ? var2 : 0);
      int var9 = var0.xj() + (var6 ? var3 : 0);
      int var10 = var0.xf() + (var4 ? 0 : var1) + 1;
      int var11 = var0.xg() + (var5 ? 0 : var2) + 1;
      int var12 = var0.xj() + (var6 ? 0 : var3) + 1;
      return new AxisAlignedBB((double)var7, (double)var8, (double)var9, (double)var10, (double)var11, (double)var12);
   }

   public static int ee(int var0) {
      var0 %= 360;
      if (var0 >= 160) {
         var0 -= 360;
      }

      if (var0 < 0) {
         var0 += 360;
      }

      return var0;
   }

   private static net.minecraft.util.b b(Map<String, String> var0, net.minecraft.util.b var1) {
      return new net.minecraft.util.b(a(var0, "x", var1.xf()), a(var0, "y", var1.xg()), a(var0, "z", var1.xj()));
   }

   private static boolean o(Map<String, String> var0) {
      for (String var2 : crR) {
         if (var0.containsKey(var2)) {
            return true;
         }
      }

      return false;
   }

   private static int a(Map<String, String> var0, String var1, int var2) {
      return var0.containsKey(var1) ? bt.w((String)var0.get(var1), var2) : var2;
   }

   private static String b(Map<String, String> var0, String var1) {
      return (String)var0.get(var1);
   }

   public static Map<String, Integer> p(Map<String, String> var0) {
      HashMap var1 = Maps.newHashMap();

      for (String var3 : var0.keySet()) {
         if (var3.startsWith("score_") && var3.length() > "score_".length()) {
            var1.put(var3.substring("score_".length()), bt.w((String)var0.get(var3), 1));
         }
      }

      return var1;
   }

   public static boolean dW(String var0) {
      Matcher var1 = crO.matcher(var0);
      if (!var1.matches()) {
         return false;
      } else {
         Map var2 = dY(var1.group(2));
         String var3 = var1.group(1);
         int var4 = !"a".equals(var3) && !"e".equals(var3) ? 1 : 0;
         return a(var2, "c", var4) != 1;
      }
   }

   public static boolean dX(String var0) {
      return crO.matcher(var0).matches();
   }

   private static Map<String, String> dY(String var0) {
      HashMap var1 = Maps.newHashMap();
      if (var0 == null) {
         return var1;
      } else {
         int var2 = 0;
         int var3 = -1;

         for (Matcher var4 = crP.matcher(var0); var4.find(); var3 = var4.end()) {
            String var5 = null;
            switch (var2++) {
               case 0:
                  var5 = "x";
                  break;
               case 1:
                  var5 = "y";
                  break;
               case 2:
                  var5 = "z";
                  break;
               case 3:
                  var5 = "r";
            }

            if (var5 != null && var4.group(1).length() > 0) {
               var1.put(var5, var4.group(1));
            }
         }

         if (var3 < var0.length()) {
            Matcher var6 = crQ.matcher(var3 == -1 ? var0 : var0.substring(var3));

            while (var6.find()) {
               var1.put(var6.group(1), var6.group(2));
            }
         }

         return var1;
      }
   }
}
