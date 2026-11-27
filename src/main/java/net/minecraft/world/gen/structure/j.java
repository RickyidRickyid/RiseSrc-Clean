package net.minecraft.world.gen.structure;

import java.util.List;
import java.util.Random;
import net.minecraft.world.World;

public class j extends cb {
   public j() {
   }

   public j(World var1, Random var2, int var3, int var4) {
      super(var3, var4);
      ay var5 = new ay(var2, (var3 << 4) + 2, (var4 << 4) + 2);
      this.dVg.add(var5);
      var5.a(var5, this.dVg, var2);
      List var6 = var5.dUB;

      while (!var6.isEmpty()) {
         int var7 = var2.nextInt(var6.size());
         y var8 = (y)var6.remove(var7);
         var8.a(var5, this.dVg, var2);
      }

      this.Vv();
      this.b(var1, var2, 48, 70);
   }
}
