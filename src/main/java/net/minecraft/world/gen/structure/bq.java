package net.minecraft.world.gen.structure;

import java.util.Random;
import net.minecraft.world.World;

public class bq extends br {
   public bq() {
   }

   public bq(net.minecraft.util.ao var1, w var2) {
      super(var1, var2);
   }

   @Override
   public boolean a(World var1, Random var2, w var3) {
      this.a(var1, var3, 2, -1, 2, 11, -1, 11, dUO, dUO, false);
      this.a(var1, var3, 0, -1, 0, 1, -1, 11, dUN, dUN, false);
      this.a(var1, var3, 12, -1, 0, 13, -1, 11, dUN, dUN, false);
      this.a(var1, var3, 2, -1, 0, 11, -1, 1, dUN, dUN, false);
      this.a(var1, var3, 2, -1, 12, 11, -1, 13, dUN, dUN, false);
      this.a(var1, var3, 0, 0, 0, 0, 0, 13, dUO, dUO, false);
      this.a(var1, var3, 13, 0, 0, 13, 0, 13, dUO, dUO, false);
      this.a(var1, var3, 1, 0, 0, 12, 0, 0, dUO, dUO, false);
      this.a(var1, var3, 1, 0, 13, 12, 0, 13, dUO, dUO, false);

      for (byte var4 = 2; var4 <= 11; var4 += 3) {
         this.a(var1, dUR, 0, 0, var4, var3);
         this.a(var1, dUR, 13, 0, var4, var3);
         this.a(var1, dUR, var4, 0, 0, var3);
      }

      this.a(var1, var3, 2, 0, 3, 4, 0, 9, dUO, dUO, false);
      this.a(var1, var3, 9, 0, 3, 11, 0, 9, dUO, dUO, false);
      this.a(var1, var3, 4, 0, 9, 9, 0, 11, dUO, dUO, false);
      this.a(var1, dUO, 5, 0, 8, var3);
      this.a(var1, dUO, 8, 0, 8, var3);
      this.a(var1, dUO, 10, 0, 10, var3);
      this.a(var1, dUO, 3, 0, 10, var3);
      this.a(var1, var3, 3, 0, 3, 3, 0, 7, dUP, dUP, false);
      this.a(var1, var3, 10, 0, 3, 10, 0, 7, dUP, dUP, false);
      this.a(var1, var3, 6, 0, 10, 7, 0, 10, dUP, dUP, false);
      byte var7 = 3;

      for (int var5 = 0; var5 < 2; var5++) {
         for (byte var6 = 2; var6 <= 8; var6 += 3) {
            this.a(var1, var3, var7, 0, var6, var7, 2, var6, dUO, dUO, false);
         }

         var7 = 10;
      }

      this.a(var1, var3, 5, 0, 10, 5, 2, 10, dUO, dUO, false);
      this.a(var1, var3, 8, 0, 10, 8, 2, 10, dUO, dUO, false);
      this.a(var1, var3, 6, -1, 7, 7, -1, 8, dUP, dUP, false);
      this.a(var1, var3, 6, -1, 3, 7, -1, 4, false);
      this.a(var1, var3, 6, 1, 6);
      return true;
   }
}
