package net.minecraft.world.gen.structure;

import java.util.Random;

class bw implements bp {
   bw() {
   }

   @Override
   public boolean a(bs var1) {
      return var1.dVa[net.minecraft.util.ao.dzL.PK()] && !var1.dUZ[net.minecraft.util.ao.dzL.PK()].dVb;
   }

   @Override
   public br a(net.minecraft.util.ao var1, bs var2, Random var3) {
      var2.dVb = true;
      var2.dUZ[net.minecraft.util.ao.dzL.PK()].dVb = true;
      return new bf(var1, var2, var3);
   }
}
