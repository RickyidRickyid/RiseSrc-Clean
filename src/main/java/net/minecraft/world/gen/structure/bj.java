package net.minecraft.world.gen.structure;

import java.util.Random;
import net.minecraft.world.World;

public class bj extends br {
   public bj() {
   }

   public bj(net.minecraft.util.ao var1, bs var2, Random var3) {
      super(1, var1, var2, 1, 1, 2);
   }

   @Override
   public boolean a(World var1, Random var2, w var3) {
      bs var4 = this.dUX.dUZ[net.minecraft.util.ao.dzI.PK()];
      bs var5 = this.dUX;
      if (this.dUX.dUY / 25 > 0) {
         this.a(var1, var3, 0, 8, var4.dVa[net.minecraft.util.ao.dzG.PK()]);
         this.a(var1, var3, 0, 0, var5.dVa[net.minecraft.util.ao.dzG.PK()]);
      }

      if (var5.dUZ[net.minecraft.util.ao.dzH.PK()] == null) {
         this.a(var1, var3, 1, 4, 1, 6, 4, 7, dUN);
      }

      if (var4.dUZ[net.minecraft.util.ao.dzH.PK()] == null) {
         this.a(var1, var3, 1, 4, 8, 6, 4, 14, dUN);
      }

      this.a(var1, var3, 0, 3, 0, 0, 3, 15, dUO, dUO, false);
      this.a(var1, var3, 7, 3, 0, 7, 3, 15, dUO, dUO, false);
      this.a(var1, var3, 1, 3, 0, 7, 3, 0, dUO, dUO, false);
      this.a(var1, var3, 1, 3, 15, 6, 3, 15, dUO, dUO, false);
      this.a(var1, var3, 0, 2, 0, 0, 2, 15, dUN, dUN, false);
      this.a(var1, var3, 7, 2, 0, 7, 2, 15, dUN, dUN, false);
      this.a(var1, var3, 1, 2, 0, 7, 2, 0, dUN, dUN, false);
      this.a(var1, var3, 1, 2, 15, 6, 2, 15, dUN, dUN, false);
      this.a(var1, var3, 0, 1, 0, 0, 1, 15, dUO, dUO, false);
      this.a(var1, var3, 7, 1, 0, 7, 1, 15, dUO, dUO, false);
      this.a(var1, var3, 1, 1, 0, 7, 1, 0, dUO, dUO, false);
      this.a(var1, var3, 1, 1, 15, 6, 1, 15, dUO, dUO, false);
      this.a(var1, var3, 1, 1, 1, 1, 1, 2, dUO, dUO, false);
      this.a(var1, var3, 6, 1, 1, 6, 1, 2, dUO, dUO, false);
      this.a(var1, var3, 1, 3, 1, 1, 3, 2, dUO, dUO, false);
      this.a(var1, var3, 6, 3, 1, 6, 3, 2, dUO, dUO, false);
      this.a(var1, var3, 1, 1, 13, 1, 1, 14, dUO, dUO, false);
      this.a(var1, var3, 6, 1, 13, 6, 1, 14, dUO, dUO, false);
      this.a(var1, var3, 1, 3, 13, 1, 3, 14, dUO, dUO, false);
      this.a(var1, var3, 6, 3, 13, 6, 3, 14, dUO, dUO, false);
      this.a(var1, var3, 2, 1, 6, 2, 3, 6, dUO, dUO, false);
      this.a(var1, var3, 5, 1, 6, 5, 3, 6, dUO, dUO, false);
      this.a(var1, var3, 2, 1, 9, 2, 3, 9, dUO, dUO, false);
      this.a(var1, var3, 5, 1, 9, 5, 3, 9, dUO, dUO, false);
      this.a(var1, var3, 3, 2, 6, 4, 2, 6, dUO, dUO, false);
      this.a(var1, var3, 3, 2, 9, 4, 2, 9, dUO, dUO, false);
      this.a(var1, var3, 2, 2, 7, 2, 2, 8, dUO, dUO, false);
      this.a(var1, var3, 5, 2, 7, 5, 2, 8, dUO, dUO, false);
      this.a(var1, dUR, 2, 2, 5, var3);
      this.a(var1, dUR, 5, 2, 5, var3);
      this.a(var1, dUR, 2, 2, 10, var3);
      this.a(var1, dUR, 5, 2, 10, var3);
      this.a(var1, dUO, 2, 3, 5, var3);
      this.a(var1, dUO, 5, 3, 5, var3);
      this.a(var1, dUO, 2, 3, 10, var3);
      this.a(var1, dUO, 5, 3, 10, var3);
      if (var5.dVa[net.minecraft.util.ao.dzJ.PK()]) {
         this.a(var1, var3, 3, 1, 0, 4, 2, 0, false);
      }

      if (var5.dVa[net.minecraft.util.ao.dzL.PK()]) {
         this.a(var1, var3, 7, 1, 3, 7, 2, 4, false);
      }

      if (var5.dVa[net.minecraft.util.ao.dzK.PK()]) {
         this.a(var1, var3, 0, 1, 3, 0, 2, 4, false);
      }

      if (var4.dVa[net.minecraft.util.ao.dzI.PK()]) {
         this.a(var1, var3, 3, 1, 15, 4, 2, 15, false);
      }

      if (var4.dVa[net.minecraft.util.ao.dzK.PK()]) {
         this.a(var1, var3, 0, 1, 11, 0, 2, 12, false);
      }

      if (var4.dVa[net.minecraft.util.ao.dzL.PK()]) {
         this.a(var1, var3, 7, 1, 11, 7, 2, 12, false);
      }

      return true;
   }
}
