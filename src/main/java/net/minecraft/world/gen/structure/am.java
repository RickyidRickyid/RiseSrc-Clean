package net.minecraft.world.gen.structure;

import java.util.List;
import java.util.Random;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;

public class am extends av {
   public am() {
   }

   public am(int var1, Random var2, w var3, net.minecraft.util.ao var4) {
      super(var1);
      this.dTZ = var4;
      this.dTY = var3;
   }

   @Override
   public void a(y var1, List<y> var2, Random var3) {
      this.a((ay)var1, var2, var3, 1, 0, true);
   }

   public static am d(List<y> var0, Random var1, int var2, int var3, int var4, net.minecraft.util.ao var5, int var6) {
      w var7 = w.a(var2, var3, var4, -1, -7, 0, 5, 14, 10, var5);
      return d(var7) && y.a(var0, var7) == null ? new am(var6, var1, var7, var5) : null;
   }

   @Override
   public boolean a(World var1, Random var2, w var3) {
      int var4 = this.g(Blocks.cQS, 2);

      for (int var5 = 0; var5 <= 9; var5++) {
         int var6 = Math.max(1, 7 - var5);
         int var7 = Math.min(Math.max(var6 + 5, 14 - var5), 13);
         int var8 = var5;
         this.a(var1, var3, 0, 0, var5, 4, var6, var5, Blocks.cQQ.yz(), Blocks.cQQ.yz(), false);
         this.a(var1, var3, 1, var6 + 1, var5, 3, var7 - 1, var5, Blocks.cOs.yz(), Blocks.cOs.yz(), false);
         if (var5 <= 6) {
            this.a(var1, Blocks.cQS.aM(var4), 1, var6 + 1, var5, var3);
            this.a(var1, Blocks.cQS.aM(var4), 2, var6 + 1, var5, var3);
            this.a(var1, Blocks.cQS.aM(var4), 3, var6 + 1, var5, var3);
         }

         this.a(var1, var3, 0, var7, var5, 4, var7, var5, Blocks.cQQ.yz(), Blocks.cQQ.yz(), false);
         this.a(var1, var3, 0, var6 + 1, var5, 0, var7 - 1, var5, Blocks.cQQ.yz(), Blocks.cQQ.yz(), false);
         this.a(var1, var3, 4, var6 + 1, var5, 4, var7 - 1, var5, Blocks.cQQ.yz(), Blocks.cQQ.yz(), false);
         if ((var5 & 1) == 0) {
            this.a(var1, var3, 0, var6 + 2, var5, 0, var6 + 3, var5, Blocks.cQR.yz(), Blocks.cQR.yz(), false);
            this.a(var1, var3, 4, var6 + 2, var5, 4, var6 + 3, var5, Blocks.cQR.yz(), Blocks.cQR.yz(), false);
         }

         for (int var9 = 0; var9 <= 4; var9++) {
            this.b(var1, Blocks.cQQ.yz(), var9, -1, var8, var3);
         }
      }

      return true;
   }
}
