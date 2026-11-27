package net.minecraft.world.gen.structure;

import java.util.List;
import java.util.Random;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;

public class an extends av {
   public an() {
   }

   public an(int var1, Random var2, w var3, net.minecraft.util.ao var4) {
      super(var1);
      this.dTZ = var4;
      this.dTY = var3;
   }

   @Override
   public void a(y var1, List<y> var2, Random var3) {
      byte var4 = 1;
      if (this.dTZ == net.minecraft.util.ao.dzK || this.dTZ == net.minecraft.util.ao.dzI) {
         var4 = 5;
      }

      this.b((ay)var1, var2, var3, 0, var4, var3.nextInt(8) > 0);
      this.c((ay)var1, var2, var3, 0, var4, var3.nextInt(8) > 0);
   }

   public static an e(List<y> var0, Random var1, int var2, int var3, int var4, net.minecraft.util.ao var5, int var6) {
      w var7 = w.a(var2, var3, var4, -3, 0, 0, 9, 7, 9, var5);
      return d(var7) && y.a(var0, var7) == null ? new an(var6, var1, var7, var5) : null;
   }

   @Override
   public boolean a(World var1, Random var2, w var3) {
      this.a(var1, var3, 0, 0, 0, 8, 1, 8, Blocks.cQQ.yz(), Blocks.cQQ.yz(), false);
      this.a(var1, var3, 0, 2, 0, 8, 5, 8, Blocks.cOs.yz(), Blocks.cOs.yz(), false);
      this.a(var1, var3, 0, 6, 0, 8, 6, 5, Blocks.cQQ.yz(), Blocks.cQQ.yz(), false);
      this.a(var1, var3, 0, 2, 0, 2, 5, 0, Blocks.cQQ.yz(), Blocks.cQQ.yz(), false);
      this.a(var1, var3, 6, 2, 0, 8, 5, 0, Blocks.cQQ.yz(), Blocks.cQQ.yz(), false);
      this.a(var1, var3, 1, 3, 0, 1, 4, 0, Blocks.cQR.yz(), Blocks.cQR.yz(), false);
      this.a(var1, var3, 7, 3, 0, 7, 4, 0, Blocks.cQR.yz(), Blocks.cQR.yz(), false);
      this.a(var1, var3, 0, 2, 4, 8, 2, 8, Blocks.cQQ.yz(), Blocks.cQQ.yz(), false);
      this.a(var1, var3, 1, 1, 4, 2, 2, 4, Blocks.cOs.yz(), Blocks.cOs.yz(), false);
      this.a(var1, var3, 6, 1, 4, 7, 2, 4, Blocks.cOs.yz(), Blocks.cOs.yz(), false);
      this.a(var1, var3, 0, 3, 8, 8, 3, 8, Blocks.cQR.yz(), Blocks.cQR.yz(), false);
      this.a(var1, var3, 0, 3, 6, 0, 3, 7, Blocks.cQR.yz(), Blocks.cQR.yz(), false);
      this.a(var1, var3, 8, 3, 6, 8, 3, 7, Blocks.cQR.yz(), Blocks.cQR.yz(), false);
      this.a(var1, var3, 0, 3, 4, 0, 5, 5, Blocks.cQQ.yz(), Blocks.cQQ.yz(), false);
      this.a(var1, var3, 8, 3, 4, 8, 5, 5, Blocks.cQQ.yz(), Blocks.cQQ.yz(), false);
      this.a(var1, var3, 1, 3, 5, 2, 5, 5, Blocks.cQQ.yz(), Blocks.cQQ.yz(), false);
      this.a(var1, var3, 6, 3, 5, 7, 5, 5, Blocks.cQQ.yz(), Blocks.cQQ.yz(), false);
      this.a(var1, var3, 1, 4, 5, 1, 5, 5, Blocks.cQR.yz(), Blocks.cQR.yz(), false);
      this.a(var1, var3, 7, 4, 5, 7, 5, 5, Blocks.cQR.yz(), Blocks.cQR.yz(), false);

      for (int var4 = 0; var4 <= 5; var4++) {
         for (int var5 = 0; var5 <= 8; var5++) {
            this.b(var1, Blocks.cQQ.yz(), var5, -1, var4, var3);
         }
      }

      return true;
   }
}
