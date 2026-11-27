package net.minecraft.command;

import com.google.common.base.Functions;
import com.google.common.collect.Iterables;
import com.google.common.collect.Lists;
import com.google.common.primitives.Doubles;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import net.minecraft.block.Block;
import net.minecraft.entity.Entity;
import net.minecraft.item.Item;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.ResourceLocation;

public abstract class a implements au {
   private static at crd;

   public int SE() {
      return 4;
   }

   @Override
   public List<String> SF() {
      return Collections.emptyList();
   }

   @Override
   public boolean a(aw var1) {
      return var1.c(this.SE(), this.SJ());
   }

   @Override
   public List<String> a(aw var1, String[] var2, net.minecraft.util.b var3) {
      return null;
   }

   public static int dP(String var0) {
      try {
         return Integer.parseInt(var0);
      } catch (NumberFormatException var2) {
         throw new ax("commands.generic.num.invalid", var0);
      }
   }

   public static int x(String var0, int var1) {
      return h(var0, var1, Integer.MAX_VALUE);
   }

   public static int h(String var0, int var1, int var2) {
      int var3 = dP(var0);
      if (var3 < var1) {
         throw new ax("commands.generic.num.tooSmall", var3, var1);
      } else if (var3 > var2) {
         throw new ax("commands.generic.num.tooBig", var3, var2);
      } else {
         return var3;
      }
   }

   public static long dQ(String var0) {
      try {
         return Long.parseLong(var0);
      } catch (NumberFormatException var2) {
         throw new ax("commands.generic.num.invalid", var0);
      }
   }

   public static long a(String var0, long var1, long var3) {
      long var5 = dQ(var0);
      if (var5 < var1) {
         throw new ax("commands.generic.num.tooSmall", var5, var1);
      } else if (var5 > var3) {
         throw new ax("commands.generic.num.tooBig", var5, var3);
      } else {
         return var5;
      }
   }

   public static net.minecraft.util.b a(aw var0, String[] var1, int var2, boolean var3) {
      net.minecraft.util.b var4 = var0.yY();
      return new net.minecraft.util.b(
         b((double)var4.xf(), var1[var2], -30000000, 30000000, var3),
         b((double)var4.xg(), var1[var2 + 1], 0, 256, false),
         b((double)var4.xj(), var1[var2 + 2], -30000000, 30000000, var3)
      );
   }

   public static double dR(String var0) {
      try {
         double var1 = Double.parseDouble(var0);
         if (!Doubles.isFinite(var1)) {
            throw new ax("commands.generic.num.invalid", var0);
         } else {
            return var1;
         }
      } catch (NumberFormatException var3) {
         throw new ax("commands.generic.num.invalid", var0);
      }
   }

   public static double a(String var0, double var1) {
      return a(var0, var1, Double.MAX_VALUE);
   }

   public static double a(String var0, double var1, double var3) {
      double var5 = dR(var0);
      if (var5 < var1) {
         throw new ax("commands.generic.double.tooSmall", var5, var1);
      } else if (var5 > var3) {
         throw new ax("commands.generic.double.tooBig", var5, var3);
      } else {
         return var5;
      }
   }

   public static boolean dS(String var0) {
      if (var0.equals("true") || var0.equals("1")) {
         return true;
      } else if (!var0.equals("false") && !var0.equals("0")) {
         throw new n("commands.generic.boolean.invalid", var0);
      } else {
         return false;
      }
   }

   public static net.minecraft.entity.player.e b(aw var0) {
      if (var0 instanceof net.minecraft.entity.player.e) {
         return (net.minecraft.entity.player.e)var0;
      } else {
         throw new ay("You must specify which player you wish to perform this action on.");
      }
   }

   public static net.minecraft.entity.player.e a(aw var0, String var1) {
      net.minecraft.entity.player.e var2 = az.j(var0, var1);
      if (var2 == null) {
         try {
            var2 = MinecraftServer.age().amq().m(UUID.fromString(var1));
         } catch (IllegalArgumentException var4) {
         }
      }

      if (var2 == null) {
         var2 = MinecraftServer.age().amq().fJ(var1);
      }

      if (var2 == null) {
         throw new ay();
      } else {
         return var2;
      }
   }

   public static Entity b(aw var0, String var1) {
      return a(var0, var1, Entity.class);
   }

   public static <T extends Entity> T a(aw var0, String var1, Class<? extends T> var2) {
      Object var3 = az.b(var0, var1, var2);
      MinecraftServer var4 = MinecraftServer.age();
      if (var3 == null) {
         var3 = var4.amq().fJ(var1);
      }

      if (var3 == null) {
         try {
            UUID var5 = UUID.fromString(var1);
            var3 = var4.j(var5);
            if (var3 == null) {
               var3 = var4.amq().m(var5);
            }
         } catch (IllegalArgumentException var6) {
            throw new as("commands.generic.entity.invalidUuid");
         }
      }

      if (var3 != null && var2.isAssignableFrom(var3.getClass())) {
         return (T)var3;
      } else {
         throw new as();
      }
   }

   public static List<Entity> c(aw var0, String var1) {
      return (List<Entity>)(az.dX(var1) ? az.c(var0, var1, Entity.class) : Lists.newArrayList(new Entity[]{b(var0, var1)}));
   }

   public static String d(aw var0, String var1) {
      try {
         return a(var0, var1).yH();
      } catch (ay var3) {
         if (az.dX(var1)) {
            throw var3;
         } else {
            return var1;
         }
      }
   }

   public static String e(aw var0, String var1) {
      try {
         return a(var0, var1).yH();
      } catch (ay var5) {
         try {
            return b(var0, var1).UX().toString();
         } catch (as var4) {
            if (az.dX(var1)) {
               throw var4;
            } else {
               return var1;
            }
         }
      }
   }

   public static net.minecraft.util.ba a(aw var0, String[] var1, int var2) {
      return b(var0, var1, var2, false);
   }

   public static net.minecraft.util.ba b(aw var0, String[] var1, int var2, boolean var3) {
      net.minecraft.util.s var4 = new net.minecraft.util.s("");

      for (int var5 = var2; var5 < var1.length; var5++) {
         if (var5 > var2) {
            var4.gc(" ");
         }

         Object var6 = new net.minecraft.util.s(var1[var5]);
         if (var3) {
            net.minecraft.util.ba var7 = az.k(var0, var1[var5]);
            if (var7 == null) {
               if (az.dX(var1[var5])) {
                  throw new ay();
               }
            } else {
               var6 = var7;
            }
         }

         var4.n((net.minecraft.util.ba)var6);
      }

      return var4;
   }

   public static String c(String[] var0, int var1) {
      StringBuilder var2 = new StringBuilder();

      for (int var3 = var1; var3 < var0.length; var3++) {
         if (var3 > var1) {
            var2.append(" ");
         }

         String var4 = var0[var3];
         var2.append(var4);
      }

      return var2.toString();
   }

   public static b a(double var0, String var2, boolean var3) {
      return a(var0, var2, -30000000, 30000000, var3);
   }

   public static b a(double var0, String var2, int var3, int var4, boolean var5) {
      boolean var6 = var2.startsWith("~");
      if (var6 && Double.isNaN(var0)) {
         throw new ax("commands.generic.num.invalid", var0);
      } else {
         double var7 = 0.0;
         if (!var6 || var2.length() > 1) {
            boolean var9 = var2.contains(".");
            if (var6) {
               var2 = var2.substring(1);
            }

            var7 += dR(var2);
            if (!var9 && !var6 && var5) {
               var7 += 0.5;
            }
         }

         if (var3 != 0 || var4 != 0) {
            if (var7 < (double)var3) {
               throw new ax("commands.generic.double.tooSmall", var7, var3);
            }

            if (var7 > (double)var4) {
               throw new ax("commands.generic.double.tooBig", var7, var4);
            }
         }

         return new b(var7 + (var6 ? var0 : 0.0), var7, var6);
      }
   }

   public static double b(double var0, String var2, boolean var3) {
      return b(var0, var2, -30000000, 30000000, var3);
   }

   public static double b(double var0, String var2, int var3, int var4, boolean var5) {
      boolean var6 = var2.startsWith("~");
      if (var6 && Double.isNaN(var0)) {
         throw new ax("commands.generic.num.invalid", var0);
      } else {
         double var7 = var6 ? var0 : 0.0;
         if (!var6 || var2.length() > 1) {
            boolean var9 = var2.contains(".");
            if (var6) {
               var2 = var2.substring(1);
            }

            var7 += dR(var2);
            if (!var9 && !var6 && var5) {
               var7 += 0.5;
            }
         }

         if (var3 != 0 || var4 != 0) {
            if (var7 < (double)var3) {
               throw new ax("commands.generic.double.tooSmall", var7, var3);
            }

            if (var7 > (double)var4) {
               throw new ax("commands.generic.double.tooBig", var7, var4);
            }
         }

         return var7;
      }
   }

   public static Item f(aw var0, String var1) {
      ResourceLocation var2 = new ResourceLocation(var1);
      Item var3 = Item.cYy.w(var2);
      if (var3 == null) {
         throw new ax("commands.give.item.notFound", var2);
      } else {
         return var3;
      }
   }

   public static Block g(aw var0, String var1) {
      ResourceLocation var2 = new ResourceLocation(var1);
      if (!Block.aVt.containsKey(var2)) {
         throw new ax("commands.give.block.notFound", var2);
      } else {
         Block var3 = Block.aVt.w(var2);
         if (var3 == null) {
            throw new ax("commands.give.block.notFound", var2);
         } else {
            return var3;
         }
      }
   }

   public static String b(Object[] var0) {
      StringBuilder var1 = new StringBuilder();

      for (int var2 = 0; var2 < var0.length; var2++) {
         String var3 = var0[var2].toString();
         if (var2 > 0) {
            if (var2 == var0.length - 1) {
               var1.append(" and ");
            } else {
               var1.append(", ");
            }
         }

         var1.append(var3);
      }

      return var1.toString();
   }

   public static net.minecraft.util.ba z(List<net.minecraft.util.ba> var0) {
      net.minecraft.util.s var1 = new net.minecraft.util.s("");

      for (int var2 = 0; var2 < var0.size(); var2++) {
         if (var2 > 0) {
            if (var2 == var0.size() - 1) {
               var1.gc(" and ");
            } else if (var2 > 0) {
               var1.gc(", ");
            }
         }

         var1.n((net.minecraft.util.ba)var0.get(var2));
      }

      return var1;
   }

   public static String c(Collection<String> var0) {
      return b(var0.toArray(new String[var0.size()]));
   }

   public static List<String> a(String[] var0, int var1, net.minecraft.util.b var2) {
      if (var2 == null) {
         return null;
      } else {
         int var3 = var0.length - 1;
         String var4;
         if (var3 == var1) {
            var4 = Integer.toString(var2.xf());
         } else if (var3 == var1 + 1) {
            var4 = Integer.toString(var2.xg());
         } else {
            if (var3 != var1 + 2) {
               return null;
            }

            var4 = Integer.toString(var2.xj());
         }

         return Lists.newArrayList(new String[]{var4});
      }
   }

   public static List<String> b(String[] var0, int var1, net.minecraft.util.b var2) {
      if (var2 == null) {
         return null;
      } else {
         int var3 = var0.length - 1;
         String var4;
         if (var3 == var1) {
            var4 = Integer.toString(var2.xf());
         } else {
            if (var3 != var1 + 1) {
               return null;
            }

            var4 = Integer.toString(var2.xj());
         }

         return Lists.newArrayList(new String[]{var4});
      }
   }

   public static boolean N(String var0, String var1) {
      return var1.regionMatches(true, 0, var0, 0, var0.length());
   }

   public static List<String> a(String[] var0, String... var1) {
      return a(var0, Arrays.asList(var1));
   }

   public static List<String> a(String[] var0, Collection<?> var1) {
      String var2 = var0[var0.length - 1];
      ArrayList var3 = Lists.newArrayList();
      if (!var1.isEmpty()) {
         for (String var5 : Iterables.transform(var1, Functions.toStringFunction())) {
            if (N(var2, var5)) {
               var3.add(var5);
            }
         }

         if (var3.isEmpty()) {
            for (Object var7 : var1) {
               if (var7 instanceof ResourceLocation && N(var2, ((ResourceLocation)var7).aum())) {
                  var3.add(String.valueOf(var7));
               }
            }
         }
      }

      return var3;
   }

   @Override
   public boolean d(String[] var1, int var2) {
      return false;
   }

   public static void a(aw var0, au var1, String var2, Object... var3) {
      a(var0, var1, 0, var2, var3);
   }

   public static void a(aw var0, au var1, int var2, String var3, Object... var4) {
      if (crd != null) {
         crd.a(var0, var1, var2, var3, var4);
      }
   }

   public static void a(at var0) {
      crd = var0;
   }

   public int a(au var1) {
      return this.SJ().compareTo(var1.SJ());
   }
}
