package net.minecraft.world.gen.structure;

import java.util.Random;
import net.minecraft.world.World;

public class bt extends br {
   private int dVe;

   public bt() {
   }

   public bt(net.minecraft.util.ao var1, bs var2, Random var3) {
      super(1, var1, var2, 1, 1, 1);
      this.dVe = var3.nextInt(3);
   }

   @Override
   public boolean a(World var1, Random var2, w var3) {
      if (this.dUX.dUY / 25 > 0) {
         this.a(var1, var3, 0, 0, this.dUX.dVa[net.minecraft.util.ao.dzG.PK()]);
      }

      if (this.dUX.dUZ[net.minecraft.util.ao.dzH.PK()] == null) {
         this.a(var1, var3, 1, 4, 1, 6, 4, 6, dUN);
      }

      boolean var4 = this.dVe != 0
         && var2.nextBoolean()
         && !this.dUX.dVa[net.minecraft.util.ao.dzG.PK()]
         && !this.dUX.dVa[net.minecraft.util.ao.dzH.PK()]
         && this.dUX.azN() > 1;
      if (this.dVe == 0) {
         this.a(var1, var3, 0, 1, 0, 2, 1, 2, dUO, dUO, false);
         this.a(var1, var3, 0, 3, 0, 2, 3, 2, dUO, dUO, false);
         this.a(var1, var3, 0, 2, 0, 0, 2, 2, dUN, dUN, false);
         this.a(var1, var3, 1, 2, 0, 2, 2, 0, dUN, dUN, false);
         this.a(var1, dUR, 1, 2, 1, var3);
         this.a(var1, var3, 5, 1, 0, 7, 1, 2, dUO, dUO, false);
         this.a(var1, var3, 5, 3, 0, 7, 3, 2, dUO, dUO, false);
         this.a(var1, var3, 7, 2, 0, 7, 2, 2, dUN, dUN, false);
         this.a(var1, var3, 5, 2, 0, 6, 2, 0, dUN, dUN, false);
         this.a(var1, dUR, 6, 2, 1, var3);
         this.a(var1, var3, 0, 1, 5, 2, 1, 7, dUO, dUO, false);
         this.a(var1, var3, 0, 3, 5, 2, 3, 7, dUO, dUO, false);
         this.a(var1, var3, 0, 2, 5, 0, 2, 7, dUN, dUN, false);
         this.a(var1, var3, 1, 2, 7, 2, 2, 7, dUN, dUN, false);
         this.a(var1, dUR, 1, 2, 6, var3);
         this.a(var1, var3, 5, 1, 5, 7, 1, 7, dUO, dUO, false);
         this.a(var1, var3, 5, 3, 5, 7, 3, 7, dUO, dUO, false);
         this.a(var1, var3, 7, 2, 5, 7, 2, 7, dUN, dUN, false);
         this.a(var1, var3, 5, 2, 7, 6, 2, 7, dUN, dUN, false);
         this.a(var1, dUR, 6, 2, 6, var3);
         if (this.dUX.dVa[net.minecraft.util.ao.dzJ.PK()]) {
            this.a(var1, var3, 3, 3, 0, 4, 3, 0, dUO, dUO, false);
         } else {
            this.a(var1, var3, 3, 3, 0, 4, 3, 1, dUO, dUO, false);
            this.a(var1, var3, 3, 2, 0, 4, 2, 0, dUN, dUN, false);
            this.a(var1, var3, 3, 1, 0, 4, 1, 1, dUO, dUO, false);
         }

         if (this.dUX.dVa[net.minecraft.util.ao.dzI.PK()]) {
            this.a(var1, var3, 3, 3, 7, 4, 3, 7, dUO, dUO, false);
         } else {
            this.a(var1, var3, 3, 3, 6, 4, 3, 7, dUO, dUO, false);
            this.a(var1, var3, 3, 2, 7, 4, 2, 7, dUN, dUN, false);
            this.a(var1, var3, 3, 1, 6, 4, 1, 7, dUO, dUO, false);
         }

         if (this.dUX.dVa[net.minecraft.util.ao.dzK.PK()]) {
            this.a(var1, var3, 0, 3, 3, 0, 3, 4, dUO, dUO, false);
         } else {
            this.a(var1, var3, 0, 3, 3, 1, 3, 4, dUO, dUO, false);
            this.a(var1, var3, 0, 2, 3, 0, 2, 4, dUN, dUN, false);
            this.a(var1, var3, 0, 1, 3, 1, 1, 4, dUO, dUO, false);
         }

         if (this.dUX.dVa[net.minecraft.util.ao.dzL.PK()]) {
            this.a(var1, var3, 7, 3, 3, 7, 3, 4, dUO, dUO, false);
         } else {
            this.a(var1, var3, 6, 3, 3, 7, 3, 4, dUO, dUO, false);
            this.a(var1, var3, 7, 2, 3, 7, 2, 4, dUN, dUN, false);
            this.a(var1, var3, 6, 1, 3, 7, 1, 4, dUO, dUO, false);
         }
      } else if (this.dVe == 1) {
         this.a(var1, var3, 2, 1, 2, 2, 3, 2, dUO, dUO, false);
         this.a(var1, var3, 2, 1, 5, 2, 3, 5, dUO, dUO, false);
         this.a(var1, var3, 5, 1, 5, 5, 3, 5, dUO, dUO, false);
         this.a(var1, var3, 5, 1, 2, 5, 3, 2, dUO, dUO, false);
         this.a(var1, dUR, 2, 2, 2, var3);
         this.a(var1, dUR, 2, 2, 5, var3);
         this.a(var1, dUR, 5, 2, 5, var3);
         this.a(var1, dUR, 5, 2, 2, var3);
         this.a(var1, var3, 0, 1, 0, 1, 3, 0, dUO, dUO, false);
         this.a(var1, var3, 0, 1, 1, 0, 3, 1, dUO, dUO, false);
         this.a(var1, var3, 0, 1, 7, 1, 3, 7, dUO, dUO, false);
         this.a(var1, var3, 0, 1, 6, 0, 3, 6, dUO, dUO, false);
         this.a(var1, var3, 6, 1, 7, 7, 3, 7, dUO, dUO, false);
         this.a(var1, var3, 7, 1, 6, 7, 3, 6, dUO, dUO, false);
         this.a(var1, var3, 6, 1, 0, 7, 3, 0, dUO, dUO, false);
         this.a(var1, var3, 7, 1, 1, 7, 3, 1, dUO, dUO, false);
         this.a(var1, dUN, 1, 2, 0, var3);
         this.a(var1, dUN, 0, 2, 1, var3);
         this.a(var1, dUN, 1, 2, 7, var3);
         this.a(var1, dUN, 0, 2, 6, var3);
         this.a(var1, dUN, 6, 2, 7, var3);
         this.a(var1, dUN, 7, 2, 6, var3);
         this.a(var1, dUN, 6, 2, 0, var3);
         this.a(var1, dUN, 7, 2, 1, var3);
         if (!this.dUX.dVa[net.minecraft.util.ao.dzJ.PK()]) {
            this.a(var1, var3, 1, 3, 0, 6, 3, 0, dUO, dUO, false);
            this.a(var1, var3, 1, 2, 0, 6, 2, 0, dUN, dUN, false);
            this.a(var1, var3, 1, 1, 0, 6, 1, 0, dUO, dUO, false);
         }

         if (!this.dUX.dVa[net.minecraft.util.ao.dzI.PK()]) {
            this.a(var1, var3, 1, 3, 7, 6, 3, 7, dUO, dUO, false);
            this.a(var1, var3, 1, 2, 7, 6, 2, 7, dUN, dUN, false);
            this.a(var1, var3, 1, 1, 7, 6, 1, 7, dUO, dUO, false);
         }

         if (!this.dUX.dVa[net.minecraft.util.ao.dzK.PK()]) {
            this.a(var1, var3, 0, 3, 1, 0, 3, 6, dUO, dUO, false);
            this.a(var1, var3, 0, 2, 1, 0, 2, 6, dUN, dUN, false);
            this.a(var1, var3, 0, 1, 1, 0, 1, 6, dUO, dUO, false);
         }

         if (!this.dUX.dVa[net.minecraft.util.ao.dzL.PK()]) {
            this.a(var1, var3, 7, 3, 1, 7, 3, 6, dUO, dUO, false);
            this.a(var1, var3, 7, 2, 1, 7, 2, 6, dUN, dUN, false);
            this.a(var1, var3, 7, 1, 1, 7, 1, 6, dUO, dUO, false);
         }
      } else if (this.dVe == 2) {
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

         if (this.dUX.dVa[net.minecraft.util.ao.dzI.PK()]) {
            this.a(var1, var3, 3, 1, 7, 4, 2, 7, false);
         }

         if (this.dUX.dVa[net.minecraft.util.ao.dzK.PK()]) {
            this.a(var1, var3, 0, 1, 3, 0, 2, 4, false);
         }

         if (this.dUX.dVa[net.minecraft.util.ao.dzL.PK()]) {
            this.a(var1, var3, 7, 1, 3, 7, 2, 4, false);
         }
      }

      if (var4) {
         this.a(var1, var3, 3, 1, 3, 4, 1, 4, dUO, dUO, false);
         this.a(var1, var3, 3, 2, 3, 4, 2, 4, dUN, dUN, false);
         this.a(var1, var3, 3, 3, 3, 4, 3, 4, dUO, dUO, false);
      }

      return true;
   }
}
