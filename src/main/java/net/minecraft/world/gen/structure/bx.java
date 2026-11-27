package net.minecraft.world.gen.structure;

import java.util.Random;

class bx implements bp {
   bx() {
   }

   @Override
   public boolean a(bs var1) {
      if (var1.dVa[net.minecraft.util.ao.dzL.PK()]
         && !var1.dUZ[net.minecraft.util.ao.dzL.PK()].dVb
         && var1.dVa[net.minecraft.util.ao.dzH.PK()]
         && !var1.dUZ[net.minecraft.util.ao.dzH.PK()].dVb) {
         bs var2 = var1.dUZ[net.minecraft.util.ao.dzL.PK()];
         return var2.dVa[net.minecraft.util.ao.dzH.PK()] && !var2.dUZ[net.minecraft.util.ao.dzH.PK()].dVb;
      } else {
         return false;
      }
   }

   @Override
   public br a(net.minecraft.util.ao var1, bs var2, Random var3) {
      var2.dVb = true;
      var2.dUZ[net.minecraft.util.ao.dzL.PK()].dVb = true;
      var2.dUZ[net.minecraft.util.ao.dzH.PK()].dVb = true;
      var2.dUZ[net.minecraft.util.ao.dzL.PK()].dUZ[net.minecraft.util.ao.dzH.PK()].dVb = true;
      return new bg(var1, var2, var3);
   }
}
