package net.optifine.util;

import net.minecraft.client.renderer.chunk.RenderChunk;
import net.minecraft.util.bt;

public class ag {
   public static int f(RenderChunk var0) {
      net.minecraft.world.chunk.storage.g[] var1 = var0.NO().ayi();
      if (var1 == null) {
         return 0;
      } else {
         int var2 = var0.yY().xg() >> 4;
         net.minecraft.world.chunk.storage.g var3 = var1[var2];
         return var3 == null ? 0 : var3.ayO();
      }
   }

   public static double g(RenderChunk var0) {
      int var1 = f(var0);
      return kz(var1);
   }

   public static double kz(int var0) {
      double var1 = (double)var0 / 4096.0;
      var1 *= 0.995;
      double var3 = var1 * 2.0 - 1.0;
      var3 = bt.aj(var3, -1.0, 1.0);
      return (double)bt.aG(1.0 - var3 * var3);
   }
}
