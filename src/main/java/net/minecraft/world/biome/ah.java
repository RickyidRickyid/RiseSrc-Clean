package net.minecraft.world.biome;

import java.util.Random;
import net.minecraft.block.BlockFlower$EnumFlowerType;
import net.minecraft.block.material.Material;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;

public class ah extends j {
   protected ah(int var1) {
      super(var1);
      this.dKx.dIR = 2;
      this.dKx.dIS = 1;
      this.dKx.dIU = 1;
      this.dKx.dIV = 8;
      this.dKx.dIW = 10;
      this.dKx.dJa = 1;
      this.dKx.dIQ = 4;
      this.dKx.dIZ = 0;
      this.dKx.dIY = 0;
      this.dKx.dIT = 5;
      this.dKw = 14745518;
      this.dKy.add(new m(net.minecraft.entity.monster.ai.class, 1, 1, 1));
   }

   @Override
   public net.minecraft.world.gen.feature.a j(Random var1) {
      return this.dKH;
   }

   @Override
   public int bj(net.minecraft.util.b var1) {
      double var2 = dKl.E((double)var1.xf() * 0.0225, (double)var1.xj() * 0.0225);
      return var2 < -0.1 ? 5011004 : 6975545;
   }

   @Override
   public int bk(net.minecraft.util.b var1) {
      return 6975545;
   }

   @Override
   public BlockFlower$EnumFlowerType a(Random var1, net.minecraft.util.b var2) {
      return BlockFlower$EnumFlowerType.aYA;
   }

   @Override
   public void a(World var1, Random var2, net.minecraft.world.chunk.f var3, int var4, int var5, double var6) {
      double var8 = dKl.E((double)var4 * 0.25, (double)var5 * 0.25);
      if (var8 > 0.0) {
         int var10 = var4 & 15;
         int var11 = var5 & 15;

         for (int var12 = 255; var12 >= 0; var12--) {
            if (var3.S(var11, var12, var10).dg().xO() != Material.bhM) {
               if (var12 == 62 && var3.S(var11, var12, var10).dg() != Blocks.cOB) {
                  var3.a(var11, var12, var10, Blocks.cOB.yz());
                  if (var8 < 0.12) {
                     var3.a(var11, var12 + 1, var10, Blocks.cQP.yz());
                  }
               }
               break;
            }
         }
      }

      this.b(var1, var2, var3, var4, var5, var6);
   }
}
