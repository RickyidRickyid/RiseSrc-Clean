package net.minecraft.block;

import java.util.Random;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.util.b;
import net.minecraft.world.World;

public class BlockMushroom extends BlockBush implements IGrowable {
   protected BlockMushroom() {
      float var1 = 0.2F;
      this.a(0.3F, 0.0F, 0.3F, 0.7F, 0.4F, 0.7F);
      this.P(true);
   }

   @Override
   public void b(World var1, b var2, IBlockState var3, Random var4) {
      if (var4.nextInt(25) == 0) {
         int var5 = 5;
         byte var6 = 4;

         for (b var8 : b.c(var2.C(-4, -1, -4), var2.C(4, 1, 4))) {
            if (var1.L(var8).dg() == this) {
               if (--var5 <= 0) {
                  return;
               }
            }
         }

         b var9 = var2.C(var4.nextInt(3) - 1, var4.nextInt(2) - var4.nextInt(2), var4.nextInt(3) - 1);

         for (int var10 = 0; var10 < 4; var10++) {
            if (var1.aG(var9) && this.f(var1, var9, this.yz())) {
               var2 = var9;
            }

            var9 = var2.C(var4.nextInt(3) - 1, var4.nextInt(2) - var4.nextInt(2), var4.nextInt(3) - 1);
         }

         if (var1.aG(var9) && this.f(var1, var9, this.yz())) {
            var1.a(var9, this.yz(), 2);
         }
      }
   }

   @Override
   public boolean d(World var1, b var2) {
      return super.d(var1, var2) && this.f(var1, var2, this.yz());
   }

   @Override
   protected boolean l(Block var1) {
      return var1.isFullBlock();
   }

   @Override
   public boolean f(World var1, b var2, IBlockState var3) {
      if (var2.xg() >= 0 && var2.xg() < 256) {
         IBlockState var4 = var1.L(var2.arK());
         return var4.dg() == Blocks.cQO
            || var4.dg() == Blocks.cOv && var4.b(BlockDirt.aXa) == BlockDirt$DirtType.aXe
            || var1.aO(var2) < 13 && this.l(var4.dg());
      } else {
         return false;
      }
   }

   public boolean d(World var1, b var2, IBlockState var3, Random var4) {
      var1.aL(var2);
      net.minecraft.world.gen.feature.b var5 = null;
      if (this == Blocks.cPh) {
         var5 = new net.minecraft.world.gen.feature.b(Blocks.cQy);
      } else if (this == Blocks.cPi) {
         var5 = new net.minecraft.world.gen.feature.b(Blocks.cQz);
      }

      if (var5 != null && var5.b(var1, var4, var2)) {
         return true;
      } else {
         var1.a(var2, var3, 3);
         return false;
      }
   }

   @Override
   public boolean a(World var1, b var2, IBlockState var3, boolean var4) {
      return true;
   }

   @Override
   public boolean a(World var1, Random var2, b var3, IBlockState var4) {
      return (double)var2.nextFloat() < 0.4;
   }

   @Override
   public void b(World var1, Random var2, b var3, IBlockState var4) {
      this.d(var1, var3, var4, var2);
   }
}
