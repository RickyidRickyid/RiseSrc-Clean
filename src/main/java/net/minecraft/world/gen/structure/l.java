package net.minecraft.world.gen.structure;

import java.util.Random;
import net.minecraft.world.World;

public class l extends cb {
   public l() {
   }

   public l(World var1, Random var2, int var3, int var4) {
      super(var3, var4);
      net.minecraft.world.biome.j var5 = var1.aF(new net.minecraft.util.b(var3 * 16 + 8, 0, var4 * 16 + 8));
      if (var5 == net.minecraft.world.biome.j.dJQ || var5 == net.minecraft.world.biome.j.dJR) {
         e var8 = new e(var2, var3 * 16, var4 * 16);
         this.dVg.add(var8);
      } else if (var5 == net.minecraft.world.biome.j.dJB) {
         g var6 = new g(var2, var3 * 16, var4 * 16);
         this.dVg.add(var6);
      } else if (var5 == net.minecraft.world.biome.j.dJx || var5 == net.minecraft.world.biome.j.dJM) {
         c var7 = new c(var2, var3 * 16, var4 * 16);
         this.dVg.add(var7);
      }

      this.Vv();
   }
}
