package net.optifine.util;

public class an {
   public static String D(net.minecraft.world.l var0, net.minecraft.util.b var1) {
      net.minecraft.tileentity.d var2 = var0.K(var1);
      return l(var2);
   }

   public static String l(net.minecraft.tileentity.d var0) {
      if (!(var0 instanceof net.minecraft.world.p var1)) {
         return null;
      } else {
         m(var0);
         return !var1.yI() ? null : var1.yH();
      }
   }

   public static void m(net.minecraft.tileentity.d var0) {
      net.minecraft.util.b var1 = var0.AN();
      String var2 = n(var0);
      if (var2 == null) {
         String var3 = bA(var1);
         var3 = net.minecraft.src.a.fU(var3);
         a(var0, var3);
      }
   }

   public static String bA(net.minecraft.util.b var0) {
      net.minecraft.tileentity.d var1 = n.K(var0);
      return var1 == null ? null : n(var1);
   }

   public static String n(net.minecraft.tileentity.d var0) {
      if (var0 instanceof net.minecraft.tileentity.j) {
         return (String)net.optifine.reflect.g.a(var0, net.optifine.reflect.g.evT);
      } else if (var0 instanceof net.minecraft.tileentity.l) {
         return (String)net.optifine.reflect.g.a(var0, net.optifine.reflect.g.evV);
      } else if (var0 instanceof net.minecraft.tileentity.u) {
         return (String)net.optifine.reflect.g.a(var0, net.optifine.reflect.g.ewa);
      } else if (var0 instanceof net.minecraft.tileentity.y) {
         return (String)net.optifine.reflect.g.a(var0, net.optifine.reflect.g.ewg);
      } else {
         if (var0 instanceof net.minecraft.world.p var1 && var1.yI()) {
            return var1.yH();
         }

         return null;
      }
   }

   public static boolean a(net.minecraft.tileentity.d var0, String var1) {
      if (var0 instanceof net.minecraft.tileentity.j) {
         return net.optifine.reflect.g.a(var0, net.optifine.reflect.g.evT, var1);
      } else if (var0 instanceof net.minecraft.tileentity.l) {
         return net.optifine.reflect.g.a(var0, net.optifine.reflect.g.evV, var1);
      } else if (var0 instanceof net.minecraft.tileentity.u) {
         return net.optifine.reflect.g.a(var0, net.optifine.reflect.g.ewa, var1);
      } else if (var0 instanceof net.minecraft.tileentity.y) {
         return net.optifine.reflect.g.a(var0, net.optifine.reflect.g.ewg, var1);
      } else if (var0 instanceof net.minecraft.tileentity.m) {
         ((net.minecraft.tileentity.m)var0).ev(var1);
         return true;
      } else if (var0 instanceof net.minecraft.tileentity.s) {
         ((net.minecraft.tileentity.s)var0).ev(var1);
         return true;
      } else if (var0 instanceof net.minecraft.tileentity.z) {
         ((net.minecraft.tileentity.z)var0).ev(var1);
         return true;
      } else {
         return false;
      }
   }
}
