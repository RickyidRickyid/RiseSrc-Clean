package net.minecraft.world.gen.structure;

import java.util.List;
import java.util.Random;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;

public class ar extends av {
   public ar() {
   }

   public ar(int var1, Random var2, w var3, net.minecraft.util.ao var4) {
      super(var1);
      this.dTZ = var4;
      this.dTY = var3;
   }

   protected ar(Random var1, int var2, int var3) {
      super(0);
      this.dTZ = net.minecraft.util.ar.dAj.g(var1);
      switch (this.dTZ) {
         case dzI:
         case dzJ:
            this.dTY = new w(var2, 64, var3, var2 + 19 - 1, 73, var3 + 19 - 1);
            break;
         default:
            this.dTY = new w(var2, 64, var3, var2 + 19 - 1, 73, var3 + 19 - 1);
      }
   }

   @Override
   public void a(y var1, List<y> var2, Random var3) {
      this.a((ay)var1, var2, var3, 8, 3, false);
      this.b((ay)var1, var2, var3, 3, 8, false);
      this.c((ay)var1, var2, var3, 3, 8, false);
   }

   public static ar i(List<y> var0, Random var1, int var2, int var3, int var4, net.minecraft.util.ao var5, int var6) {
      w var7 = w.a(var2, var3, var4, -8, -3, 0, 19, 10, 19, var5);
      return d(var7) && y.a(var0, var7) == null ? new ar(var6, var1, var7, var5) : null;
   }

   @Override
   public boolean a(World var1, Random var2, w var3) {
      this.a(var1, var3, 7, 3, 0, 11, 4, 18, Blocks.cQQ.yz(), Blocks.cQQ.yz(), false);
      this.a(var1, var3, 0, 3, 7, 18, 4, 11, Blocks.cQQ.yz(), Blocks.cQQ.yz(), false);
      this.a(var1, var3, 8, 5, 0, 10, 7, 18, Blocks.cOs.yz(), Blocks.cOs.yz(), false);
      this.a(var1, var3, 0, 5, 8, 18, 7, 10, Blocks.cOs.yz(), Blocks.cOs.yz(), false);
      this.a(var1, var3, 7, 5, 0, 7, 5, 7, Blocks.cQQ.yz(), Blocks.cQQ.yz(), false);
      this.a(var1, var3, 7, 5, 11, 7, 5, 18, Blocks.cQQ.yz(), Blocks.cQQ.yz(), false);
      this.a(var1, var3, 11, 5, 0, 11, 5, 7, Blocks.cQQ.yz(), Blocks.cQQ.yz(), false);
      this.a(var1, var3, 11, 5, 11, 11, 5, 18, Blocks.cQQ.yz(), Blocks.cQQ.yz(), false);
      this.a(var1, var3, 0, 5, 7, 7, 5, 7, Blocks.cQQ.yz(), Blocks.cQQ.yz(), false);
      this.a(var1, var3, 11, 5, 7, 18, 5, 7, Blocks.cQQ.yz(), Blocks.cQQ.yz(), false);
      this.a(var1, var3, 0, 5, 11, 7, 5, 11, Blocks.cQQ.yz(), Blocks.cQQ.yz(), false);
      this.a(var1, var3, 11, 5, 11, 18, 5, 11, Blocks.cQQ.yz(), Blocks.cQQ.yz(), false);
      this.a(var1, var3, 7, 2, 0, 11, 2, 5, Blocks.cQQ.yz(), Blocks.cQQ.yz(), false);
      this.a(var1, var3, 7, 2, 13, 11, 2, 18, Blocks.cQQ.yz(), Blocks.cQQ.yz(), false);
      this.a(var1, var3, 7, 0, 0, 11, 1, 3, Blocks.cQQ.yz(), Blocks.cQQ.yz(), false);
      this.a(var1, var3, 7, 0, 15, 11, 1, 18, Blocks.cQQ.yz(), Blocks.cQQ.yz(), false);

      for (int var4 = 7; var4 <= 11; var4++) {
         for (int var5 = 0; var5 <= 2; var5++) {
            this.b(var1, Blocks.cQQ.yz(), var4, -1, var5, var3);
            this.b(var1, Blocks.cQQ.yz(), var4, -1, 18 - var5, var3);
         }
      }

      this.a(var1, var3, 0, 2, 7, 5, 2, 11, Blocks.cQQ.yz(), Blocks.cQQ.yz(), false);
      this.a(var1, var3, 13, 2, 7, 18, 2, 11, Blocks.cQQ.yz(), Blocks.cQQ.yz(), false);
      this.a(var1, var3, 0, 0, 7, 3, 1, 11, Blocks.cQQ.yz(), Blocks.cQQ.yz(), false);
      this.a(var1, var3, 15, 0, 7, 18, 1, 11, Blocks.cQQ.yz(), Blocks.cQQ.yz(), false);

      for (int var6 = 0; var6 <= 2; var6++) {
         for (int var7 = 7; var7 <= 11; var7++) {
            this.b(var1, Blocks.cQQ.yz(), var6, -1, var7, var3);
            this.b(var1, Blocks.cQQ.yz(), 18 - var6, -1, var7, var3);
         }
      }

      return true;
   }
}
