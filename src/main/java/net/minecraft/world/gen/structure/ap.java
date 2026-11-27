package net.minecraft.world.gen.structure;

import java.util.List;
import java.util.Random;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;

public class ap extends av {
   public ap() {
   }

   public ap(int var1, Random var2, w var3, net.minecraft.util.ao var4) {
      super(var1);
      this.dTZ = var4;
      this.dTY = var3;
   }

   @Override
   public void a(y var1, List<y> var2, Random var3) {
      this.a((ay)var1, var2, var3, 2, 0, false);
      this.b((ay)var1, var2, var3, 0, 2, false);
      this.c((ay)var1, var2, var3, 0, 2, false);
   }

   public static ap g(List<y> var0, Random var1, int var2, int var3, int var4, net.minecraft.util.ao var5, int var6) {
      w var7 = w.a(var2, var3, var4, -2, 0, 0, 7, 9, 7, var5);
      return d(var7) && y.a(var0, var7) == null ? new ap(var6, var1, var7, var5) : null;
   }

   @Override
   public boolean a(World var1, Random var2, w var3) {
      this.a(var1, var3, 0, 0, 0, 6, 1, 6, Blocks.cQQ.yz(), Blocks.cQQ.yz(), false);
      this.a(var1, var3, 0, 2, 0, 6, 7, 6, Blocks.cOs.yz(), Blocks.cOs.yz(), false);
      this.a(var1, var3, 0, 2, 0, 1, 6, 0, Blocks.cQQ.yz(), Blocks.cQQ.yz(), false);
      this.a(var1, var3, 0, 2, 6, 1, 6, 6, Blocks.cQQ.yz(), Blocks.cQQ.yz(), false);
      this.a(var1, var3, 5, 2, 0, 6, 6, 0, Blocks.cQQ.yz(), Blocks.cQQ.yz(), false);
      this.a(var1, var3, 5, 2, 6, 6, 6, 6, Blocks.cQQ.yz(), Blocks.cQQ.yz(), false);
      this.a(var1, var3, 0, 2, 0, 0, 6, 1, Blocks.cQQ.yz(), Blocks.cQQ.yz(), false);
      this.a(var1, var3, 0, 2, 5, 0, 6, 6, Blocks.cQQ.yz(), Blocks.cQQ.yz(), false);
      this.a(var1, var3, 6, 2, 0, 6, 6, 1, Blocks.cQQ.yz(), Blocks.cQQ.yz(), false);
      this.a(var1, var3, 6, 2, 5, 6, 6, 6, Blocks.cQQ.yz(), Blocks.cQQ.yz(), false);
      this.a(var1, var3, 2, 6, 0, 4, 6, 0, Blocks.cQQ.yz(), Blocks.cQQ.yz(), false);
      this.a(var1, var3, 2, 5, 0, 4, 5, 0, Blocks.cQR.yz(), Blocks.cQR.yz(), false);
      this.a(var1, var3, 2, 6, 6, 4, 6, 6, Blocks.cQQ.yz(), Blocks.cQQ.yz(), false);
      this.a(var1, var3, 2, 5, 6, 4, 5, 6, Blocks.cQR.yz(), Blocks.cQR.yz(), false);
      this.a(var1, var3, 0, 6, 2, 0, 6, 4, Blocks.cQQ.yz(), Blocks.cQQ.yz(), false);
      this.a(var1, var3, 0, 5, 2, 0, 5, 4, Blocks.cQR.yz(), Blocks.cQR.yz(), false);
      this.a(var1, var3, 6, 6, 2, 6, 6, 4, Blocks.cQQ.yz(), Blocks.cQQ.yz(), false);
      this.a(var1, var3, 6, 5, 2, 6, 5, 4, Blocks.cQR.yz(), Blocks.cQR.yz(), false);

      for (int var4 = 0; var4 <= 6; var4++) {
         for (int var5 = 0; var5 <= 6; var5++) {
            this.b(var1, Blocks.cQQ.yz(), var4, -1, var5, var3);
         }
      }

      return true;
   }
}
