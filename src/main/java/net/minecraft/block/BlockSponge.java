package net.minecraft.block;

import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Random;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.a;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ao;
import net.minecraft.util.ap;
import net.minecraft.util.as;
import net.minecraft.util.b;
import net.minecraft.util.cr;
import net.minecraft.util.cw;
import net.minecraft.world.World;

public class BlockSponge extends Block {
   public static final PropertyBool beu = PropertyBool.cv("wet");

   protected BlockSponge() {
      super(Material.bhY);
      this.h(this.aWe.AE().a(beu, false));
      this.a(a.csV);
   }

   @Override
   public String yn() {
      return cr.go(this.yo() + ".dry.name");
   }

   @Override
   public int d(IBlockState var1) {
      return var1.b(beu) ? 1 : 0;
   }

   @Override
   public void c(World var1, b var2, IBlockState var3) {
      this.H(var1, var2, var3);
   }

   @Override
   public void a(World var1, b var2, IBlockState var3, Block var4) {
      this.H(var1, var2, var3);
      super.a(var1, var2, var3, var4);
   }

   protected void H(World var1, b var2, IBlockState var3) {
      if (!var3.b(beu) && this.T(var1, var2)) {
         var1.a(var2, var3.a(beu, true), 2);
         var1.e(2001, var2, Block.i(Blocks.cOB));
      }
   }

   private boolean T(World var1, b var2) {
      LinkedList var3 = Lists.newLinkedList();
      ArrayList var4 = Lists.newArrayList();
      var3.add(new cw<>(var2, 0));
      int var5 = 0;

      while (!var3.isEmpty()) {
         cw var6 = (cw)var3.poll();
         b var7 = (b)var6.wU();
         int var8 = (Integer)var6.wV();

         for (ao var12 : ao.values()) {
            b var13 = var7.x(var12);
            if (var1.L(var13).dg().xO() == Material.bhT) {
               var1.a(var13, Blocks.cOs.yz(), 2);
               var4.add(var13);
               var5++;
               if (var8 < 6) {
                  var3.add(new cw<>(var13, var8 + 1));
               }
            }
         }

         if (var5 > 64) {
            break;
         }
      }

      for (b var15 : var4) {
         var1.c(var15, Blocks.cOs);
      }

      return var5 > 0;
   }

   @Override
   public void a(Item var1, a var2, List<ItemStack> var3) {
      var3.add(new ItemStack(var1, 1, 0));
      var3.add(new ItemStack(var1, 1, 1));
   }

   @Override
   public IBlockState aM(int var1) {
      return this.yz().a(beu, (var1 & 1) == 1);
   }

   @Override
   public int c(IBlockState var1) {
      return var1.b(beu) ? 1 : 0;
   }

   @Override
   protected BlockState yx() {
      return new BlockState(this, beu);
   }

   @Override
   public void c(World var1, b var2, IBlockState var3, Random var4) {
      if (var3.b(beu)) {
         ao var5 = ao.g(var4);
         if (var5 != ao.dzH && !World.v(var1, var2.x(var5))) {
            double var6 = (double)var2.xf();
            double var8 = (double)var2.xg();
            double var10 = (double)var2.xj();
            if (var5 == ao.dzG) {
               var8 -= 0.05;
               var6 += var4.nextDouble();
               var10 += var4.nextDouble();
            } else {
               var8 += var4.nextDouble() * 0.8;
               if (var5.atx() == ap.dzX) {
                  var10 += var4.nextDouble();
                  if (var5 == ao.dzL) {
                     var6++;
                  } else {
                     var6 += 0.05;
                  }
               } else {
                  var6 += var4.nextDouble();
                  if (var5 == ao.dzJ) {
                     var10++;
                  } else {
                     var10 += 0.05;
                  }
               }
            }

            var1.a(as.dAE, var6, var8, var10, 0.0, 0.0, 0.0);
         }
      }
   }
}
