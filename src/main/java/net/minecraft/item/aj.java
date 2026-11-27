package net.minecraft.item;

import net.minecraft.block.Block;
import net.minecraft.block.BlockLiquid;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.world.World;

public class aj extends Item {
   private final Block cZo;

   public aj(Block var1) {
      this.cYD = 1;
      this.cZo = var1;
      this.d(net.minecraft.creativetab.a.csZ);
   }

   @Override
   public ItemStack a(ItemStack var1, World var2, EntityPlayer var3) {
      boolean var4 = this.cZo == Blocks.cOs;
      net.minecraft.util.ce var5 = this.a(var2, var3, var4);
      if (var5 == null) {
         return var1;
      } else {
         if (var5.dCK == net.minecraft.util.cf.dCO) {
            net.minecraft.util.b var6 = var5.dh();
            if (!var2.a(var3, var6)) {
               return var1;
            }

            if (var4) {
               if (!var3.a(var6.x(var5.dCL), var5.dCL, var1)) {
                  return var1;
               }

               IBlockState var7 = var2.L(var6);
               Material var8 = var7.dg().xO();
               if (var8 == Material.bhT && var7.b(BlockLiquid.bat) == 0) {
                  var2.aL(var6);
                  var3.a(net.minecraft.stats.n.dtU[Item.p(this)]);
                  return this.a(var1, var3, Items.cTR);
               }

               if (var8 == Material.bhU && var7.b(BlockLiquid.bat) == 0) {
                  var2.aL(var6);
                  var3.a(net.minecraft.stats.n.dtU[Item.p(this)]);
                  return this.a(var1, var3, Items.cTS);
               }
            } else {
               if (this.cZo == Blocks.cOs) {
                  return new ItemStack(Items.cTQ);
               }

               net.minecraft.util.b var9 = var6.x(var5.dCL);
               if (!var3.a(var9, var5.dCL, var1)) {
                  return var1;
               }

               if (this.ac(var2, var9) && !var3.cLJ.cNc) {
                  var3.a(net.minecraft.stats.n.dtU[Item.p(this)]);
                  return new ItemStack(Items.cTQ);
               }
            }
         }

         return var1;
      }
   }

   private ItemStack a(ItemStack var1, EntityPlayer var2, Item var3) {
      if (var2.cLJ.cNc) {
         return var1;
      } else if (--var1.dap <= 0) {
         return new ItemStack(var3);
      } else {
         if (!var2.cLn.ah(new ItemStack(var3))) {
            var2.d(new ItemStack(var3, 1, 0), false);
         }

         return var1;
      }
   }

   public boolean ac(World var1, net.minecraft.util.b var2) {
      if (this.cZo == Blocks.cOs) {
         return false;
      } else {
         Material var3 = var1.L(var2).dg().xO();
         boolean var4 = !var3.Ai();
         if (!var1.aG(var2) && !var4) {
            return false;
         } else {
            if (var1.dGB.awQ() && this.cZo == Blocks.cOA) {
               int var5 = var2.xf();
               int var6 = var2.xg();
               int var7 = var2.xj();
               var1.a(
                  (double)((float)var5 + 0.5F),
                  (double)((float)var6 + 0.5F),
                  (double)((float)var7 + 0.5F),
                  "random.fizz",
                  0.5F,
                  2.6F + (var1.dGA.nextFloat() - var1.dGA.nextFloat()) * 0.8F
               );

               for (int var8 = 0; var8 < 8; var8++) {
                  var1.a(net.minecraft.util.as.dAy, (double)var5 + Math.random(), (double)var6 + Math.random(), (double)var7 + Math.random(), 0.0, 0.0, 0.0);
               }
            } else {
               if (!var1.dGM && var4 && !var3.Ah()) {
                  var1.c(var2, true);
               }

               var1.a(var2, this.cZo.yz(), 3);
            }

            return true;
         }
      }
   }
}
