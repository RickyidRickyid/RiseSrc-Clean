package net.minecraft.world.demo;

import net.minecraft.server.MinecraftServer;
import net.minecraft.world.ai;
import net.minecraft.world.an;
import net.minecraft.world.ao;
import net.minecraft.world.ap;
import net.minecraft.world.storage.d;
import net.minecraft.world.storage.o;

public class b extends ai {
   private static final long dNt = (long)"North Carolina".hashCode();
   public static final an dNu = new an(dNt, ao.dHN, true, false, ap.dHT).axj();

   public b(MinecraftServer var1, d var2, o var3, int var4, net.minecraft.profiler.d var5) {
      super(var1, var2, var3, var4, var5);
      this.dGF.c(dNu);
   }
}
