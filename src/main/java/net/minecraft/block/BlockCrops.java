package net.minecraft.block;

import java.util.Random;
import net.minecraft.block.properties.PropertyInteger;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.b;
import net.minecraft.util.bt;
import net.minecraft.world.World;

public class BlockCrops extends BlockBush implements IGrowable {
   public static final PropertyInteger aWW = PropertyInteger.e("age", 0, 7);

   protected BlockCrops() {
      this.h(this.aWe.AE().a(aWW, 0));
      this.P(true);
      float var1 = 0.5F;
      this.a(0.0F, 0.0F, 0.0F, 1.0F, 0.25F, 1.0F);
      this.a(null);
      this.L(0.0F);
      this.a(aVz);
      this.yq();
   }

   @Override
   protected boolean l(Block var1) {
      return var1 == Blocks.cPC;
   }

   @Override
   public void b(World var1, b var2, IBlockState var3, Random var4) {
      super.b(var1, var2, var3, var4);
      if (var1.aP(var2.arJ()) >= 9) {
         int var5 = var3.b(aWW);
         if (var5 < 7) {
            float var6 = a(this, var1, var2);
            if (var4.nextInt((int)(25.0F / var6) + 1) == 0) {
               var1.a(var2, var3.a(aWW, var5 + 1), 2);
            }
         }
      }
   }

   public void l(World var1, b var2, IBlockState var3) {
      int var4 = var3.b(aWW) + bt.b(var1.dGA, 2, 5);
      if (var4 > 7) {
         var4 = 7;
      }

      var1.a(var2, var3.a(aWW, var4), 2);
   }

   protected static float a(Block var0, World var1, b var2) {
      float var3 = 1.0F;
      b var4 = var2.arK();

      for (int var5 = -1; var5 <= 1; var5++) {
         for (int var6 = -1; var6 <= 1; var6++) {
            float var7 = 0.0F;
            IBlockState var8 = var1.L(var4.C(var5, 0, var6));
            if (var8.dg() == Blocks.cPC) {
               var7 = 1.0F;
               if (var8.b(BlockFarmland.aYa) > 0) {
                  var7 = 3.0F;
               }
            }

            if (var5 != 0 || var6 != 0) {
               var7 /= 4.0F;
            }

            var3 += var7;
         }
      }

      b var12 = var2.arL();
      b var13 = var2.arM();
      b var14 = var2.arN();
      b var15 = var2.arO();
      boolean var9 = var0 == var1.L(var14).dg() || var0 == var1.L(var15).dg();
      boolean var10 = var0 == var1.L(var12).dg() || var0 == var1.L(var13).dg();
      if (var9 && var10) {
         var3 /= 2.0F;
      } else {
         boolean var11 = var0 == var1.L(var14.arL()).dg()
            || var0 == var1.L(var15.arL()).dg()
            || var0 == var1.L(var15.arM()).dg()
            || var0 == var1.L(var14.arM()).dg();
         if (var11) {
            var3 /= 2.0F;
         }
      }

      return var3;
   }

   @Override
   public boolean f(World var1, b var2, IBlockState var3) {
      return (var1.aO(var2) >= 8 || var1.aM(var2)) && this.l(var1.L(var2.arK()).dg());
   }

   protected Item yN() {
      return Items.cTh;
   }

   protected Item yO() {
      return Items.cTi;
   }

   @Override
   public void a(World var1, b var2, IBlockState var3, float var4, int var5) {
      super.a(var1, var2, var3, var4, 0);
      if (!var1.dGM) {
         int var6 = var3.b(aWW);
         if (var6 >= 7) {
            int var7 = 3 + var5;

            for (int var8 = 0; var8 < var7; var8++) {
               if (var1.dGA.nextInt(15) <= var6) {
                  a(var1, var2, new ItemStack(this.yN(), 1, 0));
               }
            }
         }
      }
   }

   @Override
   public Item a(IBlockState var1, Random var2, int var3) {
      return var1.b(aWW) == 7 ? this.yO() : this.yN();
   }

   @Override
   public Item e(World var1, b var2) {
      return this.yN();
   }

   @Override
   public boolean a(World var1, b var2, IBlockState var3, boolean var4) {
      return var3.b(aWW) < 7;
   }

   @Override
   public boolean a(World var1, Random var2, b var3, IBlockState var4) {
      return true;
   }

   @Override
   public void b(World var1, Random var2, b var3, IBlockState var4) {
      this.l(var1, var3, var4);
   }

   @Override
   public IBlockState aM(int var1) {
      return this.yz().a(aWW, var1);
   }

   @Override
   public int c(IBlockState var1) {
      return var1.b(aWW);
   }

   @Override
   protected BlockState yx() {
      return new BlockState(this, aWW);
   }
}
