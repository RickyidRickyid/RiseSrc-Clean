package net.minecraft.world.gen.structure;

import java.util.Random;

class bz implements bp {
   bz() {
   }

   @Override
   public boolean a(bs var1) {
      if (var1.dVa[net.minecraft.util.ao.dzI.PK()]
         && !var1.dUZ[net.minecraft.util.ao.dzI.PK()].dVb
         && var1.dVa[net.minecraft.util.ao.dzH.PK()]
         && !var1.dUZ[net.minecraft.util.ao.dzH.PK()].dVb) {
         bs var2 = var1.dUZ[net.minecraft.util.ao.dzI.PK()];
         return var2.dVa[net.minecraft.util.ao.dzH.PK()] && !var2.dUZ[net.minecraft.util.ao.dzH.PK()].dVb;
      } else {
         return false;
      }
   }

   @Override
   public br a(net.minecraft.util.ao var1, bs var2, Random var3) {
      var2.dVb = true;
      var2.dUZ[net.minecraft.util.ao.dzI.PK()].dVb = true;
      var2.dUZ[net.minecraft.util.ao.dzH.PK()].dVb = true;
      var2.dUZ[net.minecraft.util.ao.dzI.PK()].dUZ[net.minecraft.util.ao.dzH.PK()].dVb = true;
      return new bi(var1, var2, var3);
   }
}
