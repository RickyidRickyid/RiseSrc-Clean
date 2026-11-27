package net.minecraft.network;

import net.minecraft.util.bh;

public class al {
   public static int ddJ = Integer.MIN_VALUE;

   public static <T extends g> void a(Packet<T> var0, T var1, bh var2) {
      if (!var2.Cp()) {
         var2.f(new am(var0, var1));
         throw au.ddX;
      } else {
         F(var0);
      }
   }

   protected static void F(Packet var0) {
      if (var0 instanceof net.minecraft.network.play.server.i) {
         net.minecraft.src.a.aoD().LO();
      }

      if (var0 instanceof net.minecraft.network.play.server.h var1) {
         ddJ = var1.ahc();
      } else if (var0 instanceof net.minecraft.network.play.server.b var2) {
         ddJ = var2.getDimension();
      } else {
         ddJ = Integer.MIN_VALUE;
      }
   }
}
