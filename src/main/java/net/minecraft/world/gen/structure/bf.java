package net.minecraft.world.gen.structure;

import java.util.Random;
import net.minecraft.world.World;

public class bf extends br {
   public bf() {
   }

   public bf(net.minecraft.util.ao var1, bs var2, Random var3) {
      super(1, var1, var2, 2, 1, 1);
   }

   @Override
   public boolean a(World var1, Random var2, w var3) {
      bs var4 = this.dUX.dUZ[net.minecraft.util.ao.dzL.PK()];
      bs var5 = this.dUX;
      if (this.dUX.dUY / 25 > 0) {
         this.a(var1, var3, 8, 0, var4.dVa[net.minecraft.util.ao.dzG.PK()]);
         this.a(var1, var3, 0, 0, var5.dVa[net.minecraft.util.ao.dzG.PK()]);
      }

      if (var5.dUZ[net.minecraft.util.ao.dzH.PK()] == null) {
         this.a(var1, var3, 1, 4, 1, 7, 4, 6, dUN);
      }

      if (var4.dUZ[net.minecraft.util.ao.dzH.PK()] == null) {
         this.a(var1, var3, 8, 4, 1, 14, 4, 6, dUN);
      }

      this.a(var1, var3, 0, 3, 0, 0, 3, 7, dUO, dUO, false);
      this.a(var1, var3, 15, 3, 0, 15, 3, 7, dUO, dUO, false);
      this.a(var1, var3, 1, 3, 0, 15, 3, 0, dUO, dUO, false);
      this.a(var1, var3, 1, 3, 7, 14, 3, 7, dUO, dUO, false);
      this.a(var1, var3, 0, 2, 0, 0, 2, 7, dUN, dUN, false);
      this.a(var1, var3, 15, 2, 0, 15, 2, 7, dUN, dUN, false);
      this.a(var1, var3, 1, 2, 0, 15, 2, 0, dUN, dUN, false);
      this.a(var1, var3, 1, 2, 7, 14, 2, 7, dUN, dUN, false);
      this.a(var1, var3, 0, 1, 0, 0, 1, 7, dUO, dUO, false);
      this.a(var1, var3, 15, 1, 0, 15, 1, 7, dUO, dUO, false);
      this.a(var1, var3, 1, 1, 0, 15, 1, 0, dUO, dUO, false);
      this.a(var1, var3, 1, 1, 7, 14, 1, 7, dUO, dUO, false);
      this.a(var1, var3, 5, 1, 0, 10, 1, 4, dUO, dUO, false);
      this.a(var1, var3, 6, 2, 0, 9, 2, 3, dUN, dUN, false);
      this.a(var1, var3, 5, 3, 0, 10, 3, 4, dUO, dUO, false);
      this.a(var1, dUR, 6, 2, 3, var3);
      this.a(var1, dUR, 9, 2, 3, var3);
      if (var5.dVa[net.minecraft.util.ao.dzJ.PK()]) {
         this.a(var1, var3, 3, 1, 0, 4, 2, 0, false);
      }

      if (var5.dVa[net.minecraft.util.ao.dzI.PK()]) {
         this.a(var1, var3, 3, 1, 7, 4, 2, 7, false);
      }

      if (var5.dVa[net.minecraft.util.ao.dzK.PK()]) {
         this.a(var1, var3, 0, 1, 3, 0, 2, 4, false);
      }

      if (var4.dVa[net.minecraft.util.ao.dzJ.PK()]) {
         this.a(var1, var3, 11, 1, 0, 12, 2, 0, false);
      }

      if (var4.dVa[net.minecraft.util.ao.dzI.PK()]) {
         this.a(var1, var3, 11, 1, 7, 12, 2, 7, false);
      }

      if (var4.dVa[net.minecraft.util.ao.dzL.PK()]) {
         this.a(var1, var3, 15, 1, 3, 15, 2, 4, false);
      }

      return true;
   }
}
