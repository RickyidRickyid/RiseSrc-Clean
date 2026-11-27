package net.minecraft.world.biome;

public class c {
   private static final g dIo = new d();
   private static final g dIp = new e();
   private static final g dIq = new f();

   private static int a(net.minecraft.world.l var0, net.minecraft.util.b var1, g var2) {
      int var3 = 0;
      int var4 = 0;
      int var5 = 0;

      for (net.minecraft.util.g var7 : net.minecraft.util.b.c(var1.C(-1, 0, -1), var1.C(1, 0, 1))) {
         int var8 = var2.a(var0.aF(var7), var7);
         var3 += (var8 & 0xFF0000) >> 16;
         var4 += (var8 & 0xFF00) >> 8;
         var5 += var8 & 0xFF;
      }

      return (var3 / 9 & 0xFF) << 16 | (var4 / 9 & 0xFF) << 8 | var5 / 9 & 0xFF;
   }

   public static int w(net.minecraft.world.l var0, net.minecraft.util.b var1) {
      return a(var0, var1, dIo);
   }

   public static int x(net.minecraft.world.l var0, net.minecraft.util.b var1) {
      return a(var0, var1, dIp);
   }

   public static int y(net.minecraft.world.l var0, net.minecraft.util.b var1) {
      return a(var0, var1, dIq);
   }
}
