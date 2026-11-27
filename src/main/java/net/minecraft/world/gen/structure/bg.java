package net.minecraft.world.gen.structure;

import java.util.Random;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.World;

public class bg extends br {
   public bg() {
   }

   public bg(net.minecraft.util.ao var1, bs var2, Random var3) {
      super(1, var1, var2, 2, 2, 1);
   }

   @Override
   public boolean a(World var1, Random var2, w var3) {
      bs var4 = this.dUX.dUZ[net.minecraft.util.ao.dzL.PK()];
      bs var5 = this.dUX;
      bs var6 = var5.dUZ[net.minecraft.util.ao.dzH.PK()];
      bs var7 = var4.dUZ[net.minecraft.util.ao.dzH.PK()];
      if (this.dUX.dUY / 25 > 0) {
         this.a(var1, var3, 8, 0, var4.dVa[net.minecraft.util.ao.dzG.PK()]);
         this.a(var1, var3, 0, 0, var5.dVa[net.minecraft.util.ao.dzG.PK()]);
      }

      if (var6.dUZ[net.minecraft.util.ao.dzH.PK()] == null) {
         this.a(var1, var3, 1, 8, 1, 7, 8, 6, dUN);
      }

      if (var7.dUZ[net.minecraft.util.ao.dzH.PK()] == null) {
         this.a(var1, var3, 8, 8, 1, 14, 8, 6, dUN);
      }

      for (int var8 = 1; var8 <= 7; var8++) {
         IBlockState var9 = dUO;
         if (var8 == 2 || var8 == 6) {
            var9 = dUN;
         }

         this.a(var1, var3, 0, var8, 0, 0, var8, 7, var9, var9, false);
         this.a(var1, var3, 15, var8, 0, 15, var8, 7, var9, var9, false);
         this.a(var1, var3, 1, var8, 0, 15, var8, 0, var9, var9, false);
         this.a(var1, var3, 1, var8, 7, 14, var8, 7, var9, var9, false);
      }

      this.a(var1, var3, 2, 1, 3, 2, 7, 4, dUO, dUO, false);
      this.a(var1, var3, 3, 1, 2, 4, 7, 2, dUO, dUO, false);
      this.a(var1, var3, 3, 1, 5, 4, 7, 5, dUO, dUO, false);
      this.a(var1, var3, 13, 1, 3, 13, 7, 4, dUO, dUO, false);
      this.a(var1, var3, 11, 1, 2, 12, 7, 2, dUO, dUO, false);
      this.a(var1, var3, 11, 1, 5, 12, 7, 5, dUO, dUO, false);
      this.a(var1, var3, 5, 1, 3, 5, 3, 4, dUO, dUO, false);
      this.a(var1, var3, 10, 1, 3, 10, 3, 4, dUO, dUO, false);
      this.a(var1, var3, 5, 7, 2, 10, 7, 5, dUO, dUO, false);
      this.a(var1, var3, 5, 5, 2, 5, 7, 2, dUO, dUO, false);
      this.a(var1, var3, 10, 5, 2, 10, 7, 2, dUO, dUO, false);
      this.a(var1, var3, 5, 5, 5, 5, 7, 5, dUO, dUO, false);
      this.a(var1, var3, 10, 5, 5, 10, 7, 5, dUO, dUO, false);
      this.a(var1, dUO, 6, 6, 2, var3);
      this.a(var1, dUO, 9, 6, 2, var3);
      this.a(var1, dUO, 6, 6, 5, var3);
      this.a(var1, dUO, 9, 6, 5, var3);
      this.a(var1, var3, 5, 4, 3, 6, 4, 4, dUO, dUO, false);
      this.a(var1, var3, 9, 4, 3, 10, 4, 4, dUO, dUO, false);
      this.a(var1, dUR, 5, 4, 2, var3);
      this.a(var1, dUR, 5, 4, 5, var3);
      this.a(var1, dUR, 10, 4, 2, var3);
      this.a(var1, dUR, 10, 4, 5, var3);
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

      if (var6.dVa[net.minecraft.util.ao.dzJ.PK()]) {
         this.a(var1, var3, 3, 5, 0, 4, 6, 0, false);
      }

      if (var6.dVa[net.minecraft.util.ao.dzI.PK()]) {
         this.a(var1, var3, 3, 5, 7, 4, 6, 7, false);
      }

      if (var6.dVa[net.minecraft.util.ao.dzK.PK()]) {
         this.a(var1, var3, 0, 5, 3, 0, 6, 4, false);
      }

      if (var7.dVa[net.minecraft.util.ao.dzJ.PK()]) {
         this.a(var1, var3, 11, 5, 0, 12, 6, 0, false);
      }

      if (var7.dVa[net.minecraft.util.ao.dzI.PK()]) {
         this.a(var1, var3, 11, 5, 7, 12, 6, 7, false);
      }

      if (var7.dVa[net.minecraft.util.ao.dzL.PK()]) {
         this.a(var1, var3, 15, 5, 3, 15, 6, 4, false);
      }

      return true;
   }
}
