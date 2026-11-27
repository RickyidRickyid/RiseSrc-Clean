package net.minecraft.world.gen.structure;

import java.util.Random;
import net.minecraft.world.World;

public class bk extends br {
   public bk() {
   }

   public bk(net.minecraft.util.ao var1, bs var2) {
      super(1, var1, var2, 1, 1, 1);
   }

   @Override
   public boolean a(World var1, Random var2, w var3) {
      this.a(var1, var3, 0, 3, 0, 2, 3, 7, dUO, dUO, false);
      this.a(var1, var3, 5, 3, 0, 7, 3, 7, dUO, dUO, false);
      this.a(var1, var3, 0, 2, 0, 1, 2, 7, dUO, dUO, false);
      this.a(var1, var3, 6, 2, 0, 7, 2, 7, dUO, dUO, false);
      this.a(var1, var3, 0, 1, 0, 0, 1, 7, dUO, dUO, false);
      this.a(var1, var3, 7, 1, 0, 7, 1, 7, dUO, dUO, false);
      this.a(var1, var3, 0, 1, 7, 7, 3, 7, dUO, dUO, false);
      this.a(var1, var3, 1, 1, 0, 2, 3, 0, dUO, dUO, false);
      this.a(var1, var3, 5, 1, 0, 6, 3, 0, dUO, dUO, false);
      if (this.dUX.dVa[net.minecraft.util.ao.dzI.PK()]) {
         this.a(var1, var3, 3, 1, 7, 4, 2, 7, false);
      }

      if (this.dUX.dVa[net.minecraft.util.ao.dzK.PK()]) {
         this.a(var1, var3, 0, 1, 3, 1, 2, 4, false);
      }

      if (this.dUX.dVa[net.minecraft.util.ao.dzL.PK()]) {
         this.a(var1, var3, 6, 1, 3, 7, 2, 4, false);
      }

      return true;
   }
}
