package net.minecraft.world.gen.structure;

import java.util.Random;

class bm implements bp {
   bm() {
   }

   @Override
   public boolean a(bs var1) {
      return !var1.dVa[net.minecraft.util.ao.dzK.PK()]
         && !var1.dVa[net.minecraft.util.ao.dzL.PK()]
         && !var1.dVa[net.minecraft.util.ao.dzI.PK()]
         && !var1.dVa[net.minecraft.util.ao.dzJ.PK()]
         && !var1.dVa[net.minecraft.util.ao.dzH.PK()];
   }

   @Override
   public br a(net.minecraft.util.ao var1, bs var2, Random var3) {
      var2.dVb = true;
      return new bu(var1, var2, var3);
   }
}
