package net.minecraft.world.gen.structure;

import java.util.Random;

class by implements bp {
   by() {
   }

   @Override
   public boolean a(bs var1) {
      return var1.dVa[net.minecraft.util.ao.dzH.PK()] && !var1.dUZ[net.minecraft.util.ao.dzH.PK()].dVb;
   }

   @Override
   public br a(net.minecraft.util.ao var1, bs var2, Random var3) {
      var2.dVb = true;
      var2.dUZ[net.minecraft.util.ao.dzH.PK()].dVb = true;
      return new bh(var1, var2, var3);
   }
}
