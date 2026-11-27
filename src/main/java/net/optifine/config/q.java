package net.optifine.config;

import net.minecraft.world.World;

public enum q {
   eiO,
   eiP,
   eiQ;

   public static q a(World var0, float var1) {
      float var2 = var0.bY(var1);
      if (var2 > 0.5F) {
         return eiQ;
      } else {
         float var3 = var0.ca(var1);
         return var3 > 0.5F ? eiP : eiO;
      }
   }
}
