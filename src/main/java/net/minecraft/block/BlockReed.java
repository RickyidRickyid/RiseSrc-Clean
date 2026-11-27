package net.minecraft.block;

import java.util.Random;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyInteger;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.ao;
import net.minecraft.util.ar;
import net.minecraft.util.av;
import net.minecraft.util.b;
import net.minecraft.world.World;
import net.minecraft.world.l;

public class BlockReed extends Block {
   public static final PropertyInteger bdx = PropertyInteger.e("age", 0, 15);

   protected BlockReed() {
      super(Material.bhW);
      this.h(this.aWe.AE().a(bdx, 0));
      float var1 = 0.375F;
      this.a(0.125F, 0.0F, 0.125F, 0.875F, 1.0F, 0.875F);
      this.P(true);
   }

   @Override
   public void b(World var1, b var2, IBlockState var3, Random var4) {
      if ((var1.L(var2.arK()).dg() == Blocks.cQe || this.F(var1, var2, var3)) && var1.aG(var2.arJ())) {
         int var5 = 1;

         while (var1.L(var2.hr(var5)).dg() == this) {
            var5++;
         }

         if (var5 < 3) {
            int var6 = var3.b(bdx);
            if (var6 == 15) {
               var1.d(var2.arJ(), this.yz());
               var1.a(var2, var3.a(bdx, 0), 4);
            } else {
               var1.a(var2, var3.a(bdx, var6 + 1), 4);
            }
         }
      }
   }

   @Override
   public boolean d(World var1, b var2) {
      Block var3 = var1.L(var2.arK()).dg();
      if (var3 == this) {
         return true;
      } else if (var3 != Blocks.cOu && var3 != Blocks.cOv && var3 != Blocks.cOE) {
         return false;
      } else {
         for (ao var5 : ar.dAj) {
            if (var1.L(var2.x(var5).arK()).dg().xO() == Material.bhT) {
               return true;
            }
         }

         return false;
      }
   }

   @Override
   public void a(World var1, b var2, IBlockState var3, Block var4) {
      this.F(var1, var2, var3);
   }

   protected final boolean F(World var1, b var2, IBlockState var3) {
      if (this.p(var1, var2)) {
         return true;
      } else {
         this.a(var1, var2, var3, 0);
         var1.aL(var2);
         return false;
      }
   }

   public boolean p(World var1, b var2) {
      return this.d(var1, var2);
   }

   @Override
   public AxisAlignedBB a(World var1, b var2, IBlockState var3) {
      return null;
   }

   @Override
   public Item a(IBlockState var1, Random var2, int var3) {
      return Items.cUd;
   }

   @Override
   public boolean xX() {
      return false;
   }

   @Override
   public boolean xS() {
      return false;
   }

   @Override
   public Item e(World var1, b var2) {
      return Items.cUd;
   }

   @Override
   public int a(l var1, b var2, int var3) {
      return var1.aF(var2).bj(var2);
   }

   @Override
   public av ya() {
      return av.dBn;
   }

   @Override
   public IBlockState aM(int var1) {
      return this.yz().a(bdx, var1);
   }

   @Override
   public int c(IBlockState var1) {
      return var1.b(bdx);
   }

   @Override
   protected BlockState yx() {
      return new BlockState(this, bdx);
   }
}
