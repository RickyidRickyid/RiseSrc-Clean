package net.minecraft.world.gen.structure;

import java.util.List;
import java.util.Random;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;

public class az extends av {
   public az() {
   }

   public az(int var1, Random var2, w var3, net.minecraft.util.ao var4) {
      super(var1);
      this.dTZ = var4;
      this.dTY = var3;
   }

   @Override
   public void a(y var1, List<y> var2, Random var3) {
      this.a((ay)var1, var2, var3, 1, 3, false);
   }

   public static az m(List<y> var0, Random var1, int var2, int var3, int var4, net.minecraft.util.ao var5, int var6) {
      w var7 = w.a(var2, var3, var4, -1, -3, 0, 5, 10, 19, var5);
      return d(var7) && y.a(var0, var7) == null ? new az(var6, var1, var7, var5) : null;
   }

   @Override
   public boolean a(World var1, Random var2, w var3) {
      this.a(var1, var3, 0, 3, 0, 4, 4, 18, Blocks.cQQ.yz(), Blocks.cQQ.yz(), false);
      this.a(var1, var3, 1, 5, 0, 3, 7, 18, Blocks.cOs.yz(), Blocks.cOs.yz(), false);
      this.a(var1, var3, 0, 5, 0, 0, 5, 18, Blocks.cQQ.yz(), Blocks.cQQ.yz(), false);
      this.a(var1, var3, 4, 5, 0, 4, 5, 18, Blocks.cQQ.yz(), Blocks.cQQ.yz(), false);
      this.a(var1, var3, 0, 2, 0, 4, 2, 5, Blocks.cQQ.yz(), Blocks.cQQ.yz(), false);
      this.a(var1, var3, 0, 2, 13, 4, 2, 18, Blocks.cQQ.yz(), Blocks.cQQ.yz(), false);
      this.a(var1, var3, 0, 0, 0, 4, 1, 3, Blocks.cQQ.yz(), Blocks.cQQ.yz(), false);
      this.a(var1, var3, 0, 0, 15, 4, 1, 18, Blocks.cQQ.yz(), Blocks.cQQ.yz(), false);

      for (int var4 = 0; var4 <= 4; var4++) {
         for (int var5 = 0; var5 <= 2; var5++) {
            this.b(var1, Blocks.cQQ.yz(), var4, -1, var5, var3);
            this.b(var1, Blocks.cQQ.yz(), var4, -1, 18 - var5, var3);
         }
      }

      this.a(var1, var3, 0, 1, 1, 0, 4, 1, Blocks.cQR.yz(), Blocks.cQR.yz(), false);
      this.a(var1, var3, 0, 3, 4, 0, 4, 4, Blocks.cQR.yz(), Blocks.cQR.yz(), false);
      this.a(var1, var3, 0, 3, 14, 0, 4, 14, Blocks.cQR.yz(), Blocks.cQR.yz(), false);
      this.a(var1, var3, 0, 1, 17, 0, 4, 17, Blocks.cQR.yz(), Blocks.cQR.yz(), false);
      this.a(var1, var3, 4, 1, 1, 4, 4, 1, Blocks.cQR.yz(), Blocks.cQR.yz(), false);
      this.a(var1, var3, 4, 3, 4, 4, 4, 4, Blocks.cQR.yz(), Blocks.cQR.yz(), false);
      this.a(var1, var3, 4, 3, 14, 4, 4, 14, Blocks.cQR.yz(), Blocks.cQR.yz(), false);
      this.a(var1, var3, 4, 1, 17, 4, 4, 17, Blocks.cQR.yz(), Blocks.cQR.yz(), false);
      return true;
   }
}
