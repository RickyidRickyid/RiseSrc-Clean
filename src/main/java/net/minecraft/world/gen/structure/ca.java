package net.minecraft.world.gen.structure;

import java.util.Random;

class ca implements bp {
   ca() {
   }

   @Override
   public boolean a(bs var1) {
      return var1.dVa[net.minecraft.util.ao.dzI.PK()] && !var1.dUZ[net.minecraft.util.ao.dzI.PK()].dVb;
   }

   @Override
   public br a(net.minecraft.util.ao var1, bs var2, Random var3) {
      bs var4 = var2;
      if (!var2.dVa[net.minecraft.util.ao.dzI.PK()] || var2.dUZ[net.minecraft.util.ao.dzI.PK()].dVb) {
         var4 = var2.dUZ[net.minecraft.util.ao.dzJ.PK()];
      }

      var4.dVb = true;
      var4.dUZ[net.minecraft.util.ao.dzI.PK()].dVb = true;
      return new bj(var1, var4, var3);
   }
}
