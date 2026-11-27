package net.minecraft.world.gen.structure;

import java.util.Random;
import net.minecraft.world.World;

public class bv extends br {
   private int dVf;

   public bv() {
   }

   public bv(net.minecraft.util.ao var1, w var2, int var3) {
      super(var1, var2);
      this.dVf = var3 & 1;
   }

   @Override
   public boolean a(World var1, Random var2, w var3) {
      if (this.dVf == 0) {
         for (int var4 = 0; var4 < 4; var4++) {
            this.a(var1, var3, 10 - var4, 3 - var4, 20 - var4, 12 + var4, 3 - var4, 20, dUO, dUO, false);
         }

         this.a(var1, var3, 7, 0, 6, 15, 0, 16, dUO, dUO, false);
         this.a(var1, var3, 6, 0, 6, 6, 3, 20, dUO, dUO, false);
         this.a(var1, var3, 16, 0, 6, 16, 3, 20, dUO, dUO, false);
         this.a(var1, var3, 7, 1, 7, 7, 1, 20, dUO, dUO, false);
         this.a(var1, var3, 15, 1, 7, 15, 1, 20, dUO, dUO, false);
         this.a(var1, var3, 7, 1, 6, 9, 3, 6, dUO, dUO, false);
         this.a(var1, var3, 13, 1, 6, 15, 3, 6, dUO, dUO, false);
         this.a(var1, var3, 8, 1, 7, 9, 1, 7, dUO, dUO, false);
         this.a(var1, var3, 13, 1, 7, 14, 1, 7, dUO, dUO, false);
         this.a(var1, var3, 9, 0, 5, 13, 0, 5, dUO, dUO, false);
         this.a(var1, var3, 10, 0, 7, 12, 0, 7, dUP, dUP, false);
         this.a(var1, var3, 8, 0, 10, 8, 0, 12, dUP, dUP, false);
         this.a(var1, var3, 14, 0, 10, 14, 0, 12, dUP, dUP, false);

         for (byte var8 = 18; var8 >= 7; var8 -= 3) {
            this.a(var1, dUR, 6, 3, var8, var3);
            this.a(var1, dUR, 16, 3, var8, var3);
         }

         this.a(var1, dUR, 10, 0, 10, var3);
         this.a(var1, dUR, 12, 0, 10, var3);
         this.a(var1, dUR, 10, 0, 12, var3);
         this.a(var1, dUR, 12, 0, 12, var3);
         this.a(var1, dUR, 8, 3, 6, var3);
         this.a(var1, dUR, 14, 3, 6, var3);
         this.a(var1, dUO, 4, 2, 4, var3);
         this.a(var1, dUR, 4, 1, 4, var3);
         this.a(var1, dUO, 4, 0, 4, var3);
         this.a(var1, dUO, 18, 2, 4, var3);
         this.a(var1, dUR, 18, 1, 4, var3);
         this.a(var1, dUO, 18, 0, 4, var3);
         this.a(var1, dUO, 4, 2, 18, var3);
         this.a(var1, dUR, 4, 1, 18, var3);
         this.a(var1, dUO, 4, 0, 18, var3);
         this.a(var1, dUO, 18, 2, 18, var3);
         this.a(var1, dUR, 18, 1, 18, var3);
         this.a(var1, dUO, 18, 0, 18, var3);
         this.a(var1, dUO, 9, 7, 20, var3);
         this.a(var1, dUO, 13, 7, 20, var3);
         this.a(var1, var3, 6, 0, 21, 7, 4, 21, dUO, dUO, false);
         this.a(var1, var3, 15, 0, 21, 16, 4, 21, dUO, dUO, false);
         this.a(var1, var3, 11, 2, 16);
      } else if (this.dVf == 1) {
         this.a(var1, var3, 9, 3, 18, 13, 3, 20, dUO, dUO, false);
         this.a(var1, var3, 9, 0, 18, 9, 2, 18, dUO, dUO, false);
         this.a(var1, var3, 13, 0, 18, 13, 2, 18, dUO, dUO, false);
         byte var9 = 9;
         byte var5 = 20;
         byte var6 = 5;

         for (int var7 = 0; var7 < 2; var7++) {
            this.a(var1, dUO, var9, 6, 20, var3);
            this.a(var1, dUR, var9, 5, 20, var3);
            this.a(var1, dUO, var9, 4, 20, var3);
            var9 = 13;
         }

         this.a(var1, var3, 7, 3, 7, 15, 3, 14, dUO, dUO, false);
         var9 = 10;

         for (int var12 = 0; var12 < 2; var12++) {
            this.a(var1, var3, var9, 0, 10, var9, 6, 10, dUO, dUO, false);
            this.a(var1, var3, var9, 0, 12, var9, 6, 12, dUO, dUO, false);
            this.a(var1, dUR, var9, 0, 10, var3);
            this.a(var1, dUR, var9, 0, 12, var3);
            this.a(var1, dUR, var9, 4, 10, var3);
            this.a(var1, dUR, var9, 4, 12, var3);
            var9 = 12;
         }

         var9 = 8;

         for (int var13 = 0; var13 < 2; var13++) {
            this.a(var1, var3, var9, 0, 7, var9, 2, 7, dUO, dUO, false);
            this.a(var1, var3, var9, 0, 14, var9, 2, 14, dUO, dUO, false);
            var9 = 14;
         }

         this.a(var1, var3, 8, 3, 8, 8, 3, 13, dUP, dUP, false);
         this.a(var1, var3, 14, 3, 8, 14, 3, 13, dUP, dUP, false);
         this.a(var1, var3, 11, 5, 13);
      }

      return true;
   }
}
