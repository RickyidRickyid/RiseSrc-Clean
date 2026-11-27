package net.minecraft.world.gen.structure;

import java.util.Random;
import net.minecraft.world.World;

public class ah extends cb {
   public ah() {
   }

   public ah(World var1, Random var2, int var3, int var4) {
      super(var3, var4);
      af var5 = new af(0, var2, (var3 << 4) + 2, (var4 << 4) + 2);
      this.dVg.add(var5);
      var5.a(var5, this.dVg, var2);
      this.Vv();
      this.a(var1, var2, 10);
   }
}
