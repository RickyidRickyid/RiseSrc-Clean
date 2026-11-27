package net.minecraft.block;

import java.util.Random;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyDirection;
import net.minecraft.block.properties.PropertyInteger;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ao;
import net.minecraft.util.ar;
import net.minecraft.util.b;
import net.minecraft.util.bt;
import net.minecraft.world.World;
import net.minecraft.world.l;

public class BlockStem extends BlockBush implements IGrowable {
   public static final PropertyInteger beR = PropertyInteger.e("age", 0, 7);
   public static final PropertyDirection beS = PropertyDirection.a("facing", new BlockStem$1());
   private final Block beT;

   protected BlockStem(Block var1) {
      this.h(this.aWe.AE().a(beR, 0).a(beS, ao.dzH));
      this.beT = var1;
      this.P(true);
      float var2 = 0.125F;
      this.a(0.375F, 0.0F, 0.375F, 0.625F, 0.25F, 0.625F);
      this.a(null);
   }

   @Override
   public IBlockState a(IBlockState var1, l var2, b var3) {
      var1 = var1.a(beS, ao.dzH);

      for (ao var5 : ar.dAj) {
         if (var2.L(var3.x(var5)).dg() == this.beT) {
            var1 = var1.a(beS, var5);
            break;
         }
      }

      return var1;
   }

   @Override
   protected boolean l(Block var1) {
      return var1 == Blocks.cPC;
   }

   @Override
   public void b(World var1, b var2, IBlockState var3, Random var4) {
      super.b(var1, var2, var3, var4);
      if (var1.aP(var2.arJ()) >= 9) {
         float var5 = BlockCrops.a(this, var1, var2);
         if (var4.nextInt((int)(25.0F / var5) + 1) == 0) {
            int var6 = var3.b(beR);
            if (var6 < 7) {
               var3 = var3.a(beR, var6 + 1);
               var1.a(var2, var3, 2);
            } else {
               for (ao var8 : ar.dAj) {
                  if (var1.L(var2.x(var8)).dg() == this.beT) {
                     return;
                  }
               }

               var2 = var2.x(ar.dAj.g(var4));
               Block var11 = var1.L(var2.arK()).dg();
               if (var1.L(var2).dg().aWb == Material.bhM && (var11 == Blocks.cPC || var11 == Blocks.cOv || var11 == Blocks.cOu)) {
                  var1.d(var2, this.beT.yz());
               }
            }
         }
      }
   }

   public void J(World var1, b var2, IBlockState var3) {
      int var4 = var3.b(beR) + bt.b(var1.dGA, 2, 5);
      var1.a(var2, var3.a(beR, Math.min(7, var4)), 2);
   }

   @Override
   public int e(IBlockState var1) {
      if (var1.dg() != this) {
         return super.e(var1);
      } else {
         int var2 = var1.b(beR);
         int var3 = var2 * 32;
         int var4 = 255 - var2 * 8;
         int var5 = var2 * 4;
         return var3 << 16 | var4 << 8 | var5;
      }
   }

   @Override
   public int a(l var1, b var2, int var3) {
      return this.e(var1.L(var2));
   }

   @Override
   public void yj() {
      float var1 = 0.125F;
      this.a(0.375F, 0.0F, 0.375F, 0.625F, 0.25F, 0.625F);
   }

   @Override
   public void c(l var1, b var2) {
      this.aVX = (double)((float)(var1.L(var2).b(beR) * 2 + 2) / 16.0F);
      float var3 = 0.125F;
      this.a(0.375F, 0.0F, 0.375F, 0.625F, (float)this.aVX, 0.625F);
   }

   @Override
   public void a(World var1, b var2, IBlockState var3, float var4, int var5) {
      super.a(var1, var2, var3, var4, var5);
      if (!var1.dGM) {
         Item var6 = this.zW();
         if (var6 != null) {
            int var7 = var3.b(beR);

            for (int var8 = 0; var8 < 3; var8++) {
               if (var1.dGA.nextInt(15) <= var7) {
                  a(var1, var2, new ItemStack(var6));
               }
            }
         }
      }
   }

   protected Item zW() {
      return this.beT == Blocks.cQm ? Items.cUA : (this.beT == Blocks.cQC ? Items.cUB : null);
   }

   @Override
   public Item a(IBlockState var1, Random var2, int var3) {
      return null;
   }

   @Override
   public Item e(World var1, b var2) {
      return this.zW();
   }

   @Override
   public boolean a(World var1, b var2, IBlockState var3, boolean var4) {
      return var3.b(beR) != 7;
   }

   @Override
   public boolean a(World var1, Random var2, b var3, IBlockState var4) {
      return true;
   }

   @Override
   public void b(World var1, Random var2, b var3, IBlockState var4) {
      this.J(var1, var3, var4);
   }

   @Override
   public IBlockState aM(int var1) {
      return this.yz().a(beR, var1);
   }

   @Override
   public int c(IBlockState var1) {
      return var1.b(beR);
   }

   @Override
   protected BlockState yx() {
      return new BlockState(this, beR, beS);
   }
}
