package net.minecraft.world.gen.structure;

import java.util.Random;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.World;

public class bi extends br {
   public bi() {
   }

   public bi(net.minecraft.util.ao var1, bs var2, Random var3) {
      super(1, var1, var2, 1, 2, 2);
   }

   @Override
   public boolean a(World var1, Random var2, w var3) {
      bs var4 = this.dUX.dUZ[net.minecraft.util.ao.dzI.PK()];
      bs var5 = this.dUX;
      bs var6 = var4.dUZ[net.minecraft.util.ao.dzH.PK()];
      bs var7 = var5.dUZ[net.minecraft.util.ao.dzH.PK()];
      if (this.dUX.dUY / 25 > 0) {
         this.a(var1, var3, 0, 8, var4.dVa[net.minecraft.util.ao.dzG.PK()]);
         this.a(var1, var3, 0, 0, var5.dVa[net.minecraft.util.ao.dzG.PK()]);
      }

      if (var7.dUZ[net.minecraft.util.ao.dzH.PK()] == null) {
         this.a(var1, var3, 1, 8, 1, 6, 8, 7, dUN);
      }

      if (var6.dUZ[net.minecraft.util.ao.dzH.PK()] == null) {
         this.a(var1, var3, 1, 8, 8, 6, 8, 14, dUN);
      }

      for (int var8 = 1; var8 <= 7; var8++) {
         IBlockState var9 = dUO;
         if (var8 == 2 || var8 == 6) {
            var9 = dUN;
         }

         this.a(var1, var3, 0, var8, 0, 0, var8, 15, var9, var9, false);
         this.a(var1, var3, 7, var8, 0, 7, var8, 15, var9, var9, false);
         this.a(var1, var3, 1, var8, 0, 6, var8, 0, var9, var9, false);
         this.a(var1, var3, 1, var8, 15, 6, var8, 15, var9, var9, false);
      }

      for (int var10 = 1; var10 <= 7; var10++) {
         IBlockState var11 = dUP;
         if (var10 == 2 || var10 == 6) {
            var11 = dUR;
         }

         this.a(var1, var3, 3, var10, 7, 4, var10, 8, var11, var11, false);
      }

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

      if (var7.dVa[net.minecraft.util.ao.dzJ.PK()]) {
         this.a(var1, var3, 3, 5, 0, 4, 6, 0, false);
      }

      if (var7.dVa[net.minecraft.util.ao.dzL.PK()]) {
         this.a(var1, var3, 7, 5, 3, 7, 6, 4, false);
         this.a(var1, var3, 5, 4, 2, 6, 4, 5, dUO, dUO, false);
         this.a(var1, var3, 6, 1, 2, 6, 3, 2, dUO, dUO, false);
         this.a(var1, var3, 6, 1, 5, 6, 3, 5, dUO, dUO, false);
      }

      if (var7.dVa[net.minecraft.util.ao.dzK.PK()]) {
         this.a(var1, var3, 0, 5, 3, 0, 6, 4, false);
         this.a(var1, var3, 1, 4, 2, 2, 4, 5, dUO, dUO, false);
         this.a(var1, var3, 1, 1, 2, 1, 3, 2, dUO, dUO, false);
         this.a(var1, var3, 1, 1, 5, 1, 3, 5, dUO, dUO, false);
      }

      if (var6.dVa[net.minecraft.util.ao.dzI.PK()]) {
         this.a(var1, var3, 3, 5, 15, 4, 6, 15, false);
      }

      if (var6.dVa[net.minecraft.util.ao.dzK.PK()]) {
         this.a(var1, var3, 0, 5, 11, 0, 6, 12, false);
         this.a(var1, var3, 1, 4, 10, 2, 4, 13, dUO, dUO, false);
         this.a(var1, var3, 1, 1, 10, 1, 3, 10, dUO, dUO, false);
         this.a(var1, var3, 1, 1, 13, 1, 3, 13, dUO, dUO, false);
      }

      if (var6.dVa[net.minecraft.util.ao.dzL.PK()]) {
         this.a(var1, var3, 7, 5, 11, 7, 6, 12, false);
         this.a(var1, var3, 5, 4, 10, 6, 4, 13, dUO, dUO, false);
         this.a(var1, var3, 6, 1, 10, 6, 3, 10, dUO, dUO, false);
         this.a(var1, var3, 6, 1, 13, 6, 3, 13, dUO, dUO, false);
      }

      return true;
   }
}
