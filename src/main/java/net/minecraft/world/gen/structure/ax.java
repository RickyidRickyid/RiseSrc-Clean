package net.minecraft.world.gen.structure;

import java.util.List;
import java.util.Random;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;

public class ax extends av {
   public ax() {
   }

   public ax(int var1, Random var2, w var3, net.minecraft.util.ao var4) {
      super(var1);
      this.dTZ = var4;
      this.dTY = var3;
   }

   @Override
   public void a(y var1, List<y> var2, Random var3) {
      this.c((ay)var1, var2, var3, 6, 2, false);
   }

   public static ax a(List<y> var0, Random var1, int var2, int var3, int var4, int var5, net.minecraft.util.ao var6) {
      w var7 = w.a(var2, var3, var4, -2, 0, 0, 7, 11, 7, var6);
      return d(var7) && y.a(var0, var7) == null ? new ax(var5, var1, var7, var6) : null;
   }

   @Override
   public boolean a(World var1, Random var2, w var3) {
      this.a(var1, var3, 0, 0, 0, 6, 1, 6, Blocks.cQQ.yz(), Blocks.cQQ.yz(), false);
      this.a(var1, var3, 0, 2, 0, 6, 10, 6, Blocks.cOs.yz(), Blocks.cOs.yz(), false);
      this.a(var1, var3, 0, 2, 0, 1, 8, 0, Blocks.cQQ.yz(), Blocks.cQQ.yz(), false);
      this.a(var1, var3, 5, 2, 0, 6, 8, 0, Blocks.cQQ.yz(), Blocks.cQQ.yz(), false);
      this.a(var1, var3, 0, 2, 1, 0, 8, 6, Blocks.cQQ.yz(), Blocks.cQQ.yz(), false);
      this.a(var1, var3, 6, 2, 1, 6, 8, 6, Blocks.cQQ.yz(), Blocks.cQQ.yz(), false);
      this.a(var1, var3, 1, 2, 6, 5, 8, 6, Blocks.cQQ.yz(), Blocks.cQQ.yz(), false);
      this.a(var1, var3, 0, 3, 2, 0, 5, 4, Blocks.cQR.yz(), Blocks.cQR.yz(), false);
      this.a(var1, var3, 6, 3, 2, 6, 5, 2, Blocks.cQR.yz(), Blocks.cQR.yz(), false);
      this.a(var1, var3, 6, 3, 4, 6, 5, 4, Blocks.cQR.yz(), Blocks.cQR.yz(), false);
      this.a(var1, Blocks.cQQ.yz(), 5, 2, 5, var3);
      this.a(var1, var3, 4, 2, 5, 4, 3, 5, Blocks.cQQ.yz(), Blocks.cQQ.yz(), false);
      this.a(var1, var3, 3, 2, 5, 3, 4, 5, Blocks.cQQ.yz(), Blocks.cQQ.yz(), false);
      this.a(var1, var3, 2, 2, 5, 2, 5, 5, Blocks.cQQ.yz(), Blocks.cQQ.yz(), false);
      this.a(var1, var3, 1, 2, 5, 1, 6, 5, Blocks.cQQ.yz(), Blocks.cQQ.yz(), false);
      this.a(var1, var3, 1, 7, 1, 5, 7, 4, Blocks.cQQ.yz(), Blocks.cQQ.yz(), false);
      this.a(var1, var3, 6, 8, 2, 6, 8, 4, Blocks.cOs.yz(), Blocks.cOs.yz(), false);
      this.a(var1, var3, 2, 6, 0, 4, 8, 0, Blocks.cQQ.yz(), Blocks.cQQ.yz(), false);
      this.a(var1, var3, 2, 5, 0, 4, 5, 0, Blocks.cQR.yz(), Blocks.cQR.yz(), false);

      for (int var4 = 0; var4 <= 6; var4++) {
         for (int var5 = 0; var5 <= 6; var5++) {
            this.b(var1, Blocks.cQQ.yz(), var4, -1, var5, var3);
         }
      }

      return true;
   }
}
