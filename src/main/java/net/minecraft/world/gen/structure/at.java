package net.minecraft.world.gen.structure;

import java.util.List;
import java.util.Random;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;

public class at extends av {
   public at() {
   }

   public at(int var1, Random var2, w var3, net.minecraft.util.ao var4) {
      super(var1);
      this.dTZ = var4;
      this.dTY = var3;
   }

   @Override
   public void a(y var1, List<y> var2, Random var3) {
      this.a((ay)var1, var2, var3, 5, 3, true);
   }

   public static at k(List<y> var0, Random var1, int var2, int var3, int var4, net.minecraft.util.ao var5, int var6) {
      w var7 = w.a(var2, var3, var4, -5, -3, 0, 13, 14, 13, var5);
      return d(var7) && y.a(var0, var7) == null ? new at(var6, var1, var7, var5) : null;
   }

   @Override
   public boolean a(World var1, Random var2, w var3) {
      this.a(var1, var3, 0, 3, 0, 12, 4, 12, Blocks.cQQ.yz(), Blocks.cQQ.yz(), false);
      this.a(var1, var3, 0, 5, 0, 12, 13, 12, Blocks.cOs.yz(), Blocks.cOs.yz(), false);
      this.a(var1, var3, 0, 5, 0, 1, 12, 12, Blocks.cQQ.yz(), Blocks.cQQ.yz(), false);
      this.a(var1, var3, 11, 5, 0, 12, 12, 12, Blocks.cQQ.yz(), Blocks.cQQ.yz(), false);
      this.a(var1, var3, 2, 5, 11, 4, 12, 12, Blocks.cQQ.yz(), Blocks.cQQ.yz(), false);
      this.a(var1, var3, 8, 5, 11, 10, 12, 12, Blocks.cQQ.yz(), Blocks.cQQ.yz(), false);
      this.a(var1, var3, 5, 9, 11, 7, 12, 12, Blocks.cQQ.yz(), Blocks.cQQ.yz(), false);
      this.a(var1, var3, 2, 5, 0, 4, 12, 1, Blocks.cQQ.yz(), Blocks.cQQ.yz(), false);
      this.a(var1, var3, 8, 5, 0, 10, 12, 1, Blocks.cQQ.yz(), Blocks.cQQ.yz(), false);
      this.a(var1, var3, 5, 9, 0, 7, 12, 1, Blocks.cQQ.yz(), Blocks.cQQ.yz(), false);
      this.a(var1, var3, 2, 11, 2, 10, 12, 10, Blocks.cQQ.yz(), Blocks.cQQ.yz(), false);
      this.a(var1, var3, 5, 8, 0, 7, 8, 0, Blocks.cQR.yz(), Blocks.cQR.yz(), false);

      for (byte var4 = 1; var4 <= 11; var4 += 2) {
         this.a(var1, var3, var4, 10, 0, var4, 11, 0, Blocks.cQR.yz(), Blocks.cQR.yz(), false);
         this.a(var1, var3, var4, 10, 12, var4, 11, 12, Blocks.cQR.yz(), Blocks.cQR.yz(), false);
         this.a(var1, var3, 0, 10, var4, 0, 11, var4, Blocks.cQR.yz(), Blocks.cQR.yz(), false);
         this.a(var1, var3, 12, 10, var4, 12, 11, var4, Blocks.cQR.yz(), Blocks.cQR.yz(), false);
         this.a(var1, Blocks.cQQ.yz(), var4, 13, 0, var3);
         this.a(var1, Blocks.cQQ.yz(), var4, 13, 12, var3);
         this.a(var1, Blocks.cQQ.yz(), 0, 13, var4, var3);
         this.a(var1, Blocks.cQQ.yz(), 12, 13, var4, var3);
         this.a(var1, Blocks.cQR.yz(), var4 + 1, 13, 0, var3);
         this.a(var1, Blocks.cQR.yz(), var4 + 1, 13, 12, var3);
         this.a(var1, Blocks.cQR.yz(), 0, 13, var4 + 1, var3);
         this.a(var1, Blocks.cQR.yz(), 12, 13, var4 + 1, var3);
      }

      this.a(var1, Blocks.cQR.yz(), 0, 13, 0, var3);
      this.a(var1, Blocks.cQR.yz(), 0, 13, 12, var3);
      this.a(var1, Blocks.cQR.yz(), 0, 13, 0, var3);
      this.a(var1, Blocks.cQR.yz(), 12, 13, 0, var3);

      for (byte var6 = 3; var6 <= 9; var6 += 2) {
         this.a(var1, var3, 1, 7, var6, 1, 8, var6, Blocks.cQR.yz(), Blocks.cQR.yz(), false);
         this.a(var1, var3, 11, 7, var6, 11, 8, var6, Blocks.cQR.yz(), Blocks.cQR.yz(), false);
      }

      this.a(var1, var3, 4, 2, 0, 8, 2, 12, Blocks.cQQ.yz(), Blocks.cQQ.yz(), false);
      this.a(var1, var3, 0, 2, 4, 12, 2, 8, Blocks.cQQ.yz(), Blocks.cQQ.yz(), false);
      this.a(var1, var3, 4, 0, 0, 8, 1, 3, Blocks.cQQ.yz(), Blocks.cQQ.yz(), false);
      this.a(var1, var3, 4, 0, 9, 8, 1, 12, Blocks.cQQ.yz(), Blocks.cQQ.yz(), false);
      this.a(var1, var3, 0, 0, 4, 3, 1, 8, Blocks.cQQ.yz(), Blocks.cQQ.yz(), false);
      this.a(var1, var3, 9, 0, 4, 12, 1, 8, Blocks.cQQ.yz(), Blocks.cQQ.yz(), false);

      for (int var7 = 4; var7 <= 8; var7++) {
         for (int var5 = 0; var5 <= 2; var5++) {
            this.b(var1, Blocks.cQQ.yz(), var7, -1, var5, var3);
            this.b(var1, Blocks.cQQ.yz(), var7, -1, 12 - var5, var3);
         }
      }

      for (int var8 = 0; var8 <= 2; var8++) {
         for (int var10 = 4; var10 <= 8; var10++) {
            this.b(var1, Blocks.cQQ.yz(), var8, -1, var10, var3);
            this.b(var1, Blocks.cQQ.yz(), 12 - var8, -1, var10, var3);
         }
      }

      this.a(var1, var3, 5, 5, 5, 7, 5, 7, Blocks.cQQ.yz(), Blocks.cQQ.yz(), false);
      this.a(var1, var3, 6, 1, 6, 6, 4, 6, Blocks.cOs.yz(), Blocks.cOs.yz(), false);
      this.a(var1, Blocks.cQQ.yz(), 6, 0, 6, var3);
      this.a(var1, Blocks.cOC.yz(), 6, 5, 6, var3);
      net.minecraft.util.b var9 = new net.minecraft.util.b(this.bp(6, 6), this.iH(5), this.bq(6, 6));
      if (var3.k(var9)) {
         var1.a(Blocks.cOC, var9, var2);
      }

      return true;
   }
}
