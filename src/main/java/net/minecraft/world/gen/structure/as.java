package net.minecraft.world.gen.structure;

import java.util.List;
import java.util.Random;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;

public class as extends av {
   private int dUr;

   public as() {
   }

   public as(int var1, Random var2, w var3, net.minecraft.util.ao var4) {
      super(var1);
      this.dTZ = var4;
      this.dTY = var3;
      this.dUr = var2.nextInt();
   }

   public static as j(List<y> var0, Random var1, int var2, int var3, int var4, net.minecraft.util.ao var5, int var6) {
      w var7 = w.a(var2, var3, var4, -1, -3, 0, 5, 10, 8, var5);
      return d(var7) && y.a(var0, var7) == null ? new as(var6, var1, var7, var5) : null;
   }

   @Override
   protected void O(net.minecraft.nbt.n var1) {
      super.O(var1);
      this.dUr = var1.eJ("Seed");
   }

   @Override
   protected void N(net.minecraft.nbt.n var1) {
      super.N(var1);
      var1.B("Seed", this.dUr);
   }

   @Override
   public boolean a(World var1, Random var2, w var3) {
      Random var4 = new Random((long)this.dUr);

      for (int var5 = 0; var5 <= 4; var5++) {
         for (int var6 = 3; var6 <= 4; var6++) {
            int var7 = var4.nextInt(8);
            this.a(var1, var3, var5, var6, 0, var5, var6, var7, Blocks.cQQ.yz(), Blocks.cQQ.yz(), false);
         }
      }

      int var8 = var4.nextInt(8);
      this.a(var1, var3, 0, 5, 0, 0, 5, var8, Blocks.cQQ.yz(), Blocks.cQQ.yz(), false);
      var8 = var4.nextInt(8);
      this.a(var1, var3, 4, 5, 0, 4, 5, var8, Blocks.cQQ.yz(), Blocks.cQQ.yz(), false);

      for (int var10 = 0; var10 <= 4; var10++) {
         int var12 = var4.nextInt(5);
         this.a(var1, var3, var10, 2, 0, var10, 2, var12, Blocks.cQQ.yz(), Blocks.cQQ.yz(), false);
      }

      for (int var11 = 0; var11 <= 4; var11++) {
         for (int var13 = 0; var13 <= 1; var13++) {
            int var14 = var4.nextInt(3);
            this.a(var1, var3, var11, var13, 0, var11, var13, var14, Blocks.cQQ.yz(), Blocks.cQQ.yz(), false);
         }
      }

      return true;
   }
}
