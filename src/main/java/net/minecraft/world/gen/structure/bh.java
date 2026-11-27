package net.minecraft.world.gen.structure;

import java.util.Random;
import net.minecraft.world.World;

public class bh extends br {
   public bh() {
   }

   public bh(net.minecraft.util.ao var1, bs var2, Random var3) {
      super(1, var1, var2, 1, 2, 1);
   }

   @Override
   public boolean a(World var1, Random var2, w var3) {
      if (this.dUX.dUY / 25 > 0) {
         this.a(var1, var3, 0, 0, this.dUX.dVa[net.minecraft.util.ao.dzG.PK()]);
      }

      bs var4 = this.dUX.dUZ[net.minecraft.util.ao.dzH.PK()];
      if (var4.dUZ[net.minecraft.util.ao.dzH.PK()] == null) {
         this.a(var1, var3, 1, 8, 1, 6, 8, 6, dUN);
      }

      this.a(var1, var3, 0, 4, 0, 0, 4, 7, dUO, dUO, false);
      this.a(var1, var3, 7, 4, 0, 7, 4, 7, dUO, dUO, false);
      this.a(var1, var3, 1, 4, 0, 6, 4, 0, dUO, dUO, false);
      this.a(var1, var3, 1, 4, 7, 6, 4, 7, dUO, dUO, false);
      this.a(var1, var3, 2, 4, 1, 2, 4, 2, dUO, dUO, false);
      this.a(var1, var3, 1, 4, 2, 1, 4, 2, dUO, dUO, false);
      this.a(var1, var3, 5, 4, 1, 5, 4, 2, dUO, dUO, false);
      this.a(var1, var3, 6, 4, 2, 6, 4, 2, dUO, dUO, false);
      this.a(var1, var3, 2, 4, 5, 2, 4, 6, dUO, dUO, false);
      this.a(var1, var3, 1, 4, 5, 1, 4, 5, dUO, dUO, false);
      this.a(var1, var3, 5, 4, 5, 5, 4, 6, dUO, dUO, false);
      this.a(var1, var3, 6, 4, 5, 6, 4, 5, dUO, dUO, false);
      bs var5 = this.dUX;

      for (byte var6 = 1; var6 <= 5; var6 += 4) {
         byte var7 = 0;
         if (var5.dVa[net.minecraft.util.ao.dzJ.PK()]) {
            this.a(var1, var3, 2, var6, var7, 2, var6 + 2, var7, dUO, dUO, false);
            this.a(var1, var3, 5, var6, var7, 5, var6 + 2, var7, dUO, dUO, false);
            this.a(var1, var3, 3, var6 + 2, var7, 4, var6 + 2, var7, dUO, dUO, false);
         } else {
            this.a(var1, var3, 0, var6, var7, 7, var6 + 2, var7, dUO, dUO, false);
            this.a(var1, var3, 0, var6 + 1, var7, 7, var6 + 1, var7, dUN, dUN, false);
         }

         var7 = 7;
         if (var5.dVa[net.minecraft.util.ao.dzI.PK()]) {
            this.a(var1, var3, 2, var6, var7, 2, var6 + 2, var7, dUO, dUO, false);
            this.a(var1, var3, 5, var6, var7, 5, var6 + 2, var7, dUO, dUO, false);
            this.a(var1, var3, 3, var6 + 2, var7, 4, var6 + 2, var7, dUO, dUO, false);
         } else {
            this.a(var1, var3, 0, var6, var7, 7, var6 + 2, var7, dUO, dUO, false);
            this.a(var1, var3, 0, var6 + 1, var7, 7, var6 + 1, var7, dUN, dUN, false);
         }

         byte var8 = 0;
         if (var5.dVa[net.minecraft.util.ao.dzK.PK()]) {
            this.a(var1, var3, var8, var6, 2, var8, var6 + 2, 2, dUO, dUO, false);
            this.a(var1, var3, var8, var6, 5, var8, var6 + 2, 5, dUO, dUO, false);
            this.a(var1, var3, var8, var6 + 2, 3, var8, var6 + 2, 4, dUO, dUO, false);
         } else {
            this.a(var1, var3, var8, var6, 0, var8, var6 + 2, 7, dUO, dUO, false);
            this.a(var1, var3, var8, var6 + 1, 0, var8, var6 + 1, 7, dUN, dUN, false);
         }

         var8 = 7;
         if (var5.dVa[net.minecraft.util.ao.dzL.PK()]) {
            this.a(var1, var3, var8, var6, 2, var8, var6 + 2, 2, dUO, dUO, false);
            this.a(var1, var3, var8, var6, 5, var8, var6 + 2, 5, dUO, dUO, false);
            this.a(var1, var3, var8, var6 + 2, 3, var8, var6 + 2, 4, dUO, dUO, false);
         } else {
            this.a(var1, var3, var8, var6, 0, var8, var6 + 2, 7, dUO, dUO, false);
            this.a(var1, var3, var8, var6 + 1, 0, var8, var6 + 1, 7, dUN, dUN, false);
         }

         var5 = var4;
      }

      return true;
   }
}
