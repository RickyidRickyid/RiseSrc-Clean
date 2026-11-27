package net.minecraft.world.gen.structure;

import java.util.Random;

class bl implements bp {
   bl() {
   }

   @Override
   public boolean a(bs var1) {
      return true;
   }

   @Override
   public br a(net.minecraft.util.ao var1, bs var2, Random var3) {
      var2.dVb = true;
      return new bt(var1, var2, var3);
   }
}
