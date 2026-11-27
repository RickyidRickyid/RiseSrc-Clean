package net.minecraft.world.gen.structure;

import java.util.Random;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;

public class bu extends br {
   public bu() {
   }

   public bu(net.minecraft.util.ao var1, bs var2, Random var3) {
      super(1, var1, var2, 1, 1, 1);
   }

   @Override
   public boolean a(World var1, Random var2, w var3) {
      if (this.dUX.dUY / 25 > 0) {
         this.a(var1, var3, 0, 0, this.dUX.dVa[net.minecraft.util.ao.dzG.PK()]);
      }

      if (this.dUX.dUZ[net.minecraft.util.ao.dzH.PK()] == null) {
         this.a(var1, var3, 1, 4, 1, 6, 4, 6, dUN);
      }

      for (int var4 = 1; var4 <= 6; var4++) {
         for (int var5 = 1; var5 <= 6; var5++) {
            if (var2.nextInt(3) != 0) {
               int var6 = 2 + (var2.nextInt(4) == 0 ? 0 : 1);
               this.a(var1, var3, var4, var6, var5, var4, 3, var5, Blocks.cONN.aM(1), Blocks.cONN.aM(1), false);
            }
         }
      }

      this.a(var1, var3, 0, 1, 0, 0, 1, 7, dUO, dUO, false);
      this.a(var1, var3, 7, 1, 0, 7, 1, 7, dUO, dUO, false);
      this.a(var1, var3, 1, 1, 0, 6, 1, 0, dUO, dUO, false);
      this.a(var1, var3, 1, 1, 7, 6, 1, 7, dUO, dUO, false);
      this.a(var1, var3, 0, 2, 0, 0, 2, 7, dUP, dUP, false);
      this.a(var1, var3, 7, 2, 0, 7, 2, 7, dUP, dUP, false);
      this.a(var1, var3, 1, 2, 0, 6, 2, 0, dUP, dUP, false);
      this.a(var1, var3, 1, 2, 7, 6, 2, 7, dUP, dUP, false);
      this.a(var1, var3, 0, 3, 0, 0, 3, 7, dUO, dUO, false);
      this.a(var1, var3, 7, 3, 0, 7, 3, 7, dUO, dUO, false);
      this.a(var1, var3, 1, 3, 0, 6, 3, 0, dUO, dUO, false);
      this.a(var1, var3, 1, 3, 7, 6, 3, 7, dUO, dUO, false);
      this.a(var1, var3, 0, 1, 3, 0, 2, 4, dUP, dUP, false);
      this.a(var1, var3, 7, 1, 3, 7, 2, 4, dUP, dUP, false);
      this.a(var1, var3, 3, 1, 0, 4, 2, 0, dUP, dUP, false);
      this.a(var1, var3, 3, 1, 7, 4, 2, 7, dUP, dUP, false);
      if (this.dUX.dVa[net.minecraft.util.ao.dzJ.PK()]) {
         this.a(var1, var3, 3, 1, 0, 4, 2, 0, false);
      }

      return true;
   }
}
