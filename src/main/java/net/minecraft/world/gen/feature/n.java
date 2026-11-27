package net.minecraft.world.gen.feature;

import java.util.Random;
import net.minecraft.block.BlockFlower;
import net.minecraft.block.BlockFlower$EnumFlowerType;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.World;

public class n extends ao {
   private BlockFlower dRH;
   private IBlockState dRI;

   public n(BlockFlower var1, BlockFlower$EnumFlowerType var2) {
      this.a(var1, var2);
   }

   public void a(BlockFlower var1, BlockFlower$EnumFlowerType var2) {
      this.dRH = var1;
      this.dRI = var1.yz().a(var1.zc(), var2);
   }

   @Override
   public boolean b(World var1, Random var2, net.minecraft.util.b var3) {
      for (int var4 = 0; var4 < 64; var4++) {
         net.minecraft.util.b var5 = var3.C(var2.nextInt(8) - var2.nextInt(8), var2.nextInt(4) - var2.nextInt(4), var2.nextInt(8) - var2.nextInt(8));
         if (var1.aG(var5) && (!var1.dGB.awR() || var5.xg() < 255) && this.dRH.f(var1, var5, this.dRI)) {
            var1.a(var5, this.dRI, 2);
         }
      }

      return true;
   }
}
