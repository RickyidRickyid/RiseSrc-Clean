package net.minecraft.item;

import net.minecraft.block.Block;
import net.minecraft.block.BlockLiquid;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;

public class bn extends ao {
   public bn(Block var1) {
      super(var1, false);
   }

   @Override
   public ItemStack a(ItemStack var1, World var2, EntityPlayer var3) {
      net.minecraft.util.ce var4 = this.a(var2, var3, true);
      if (var4 == null) {
         return var1;
      } else {
         if (var4.dCK == net.minecraft.util.cf.dCO) {
            net.minecraft.util.b var5 = var4.dh();
            if (!var2.a(var3, var5)) {
               return var1;
            }

            if (!var3.a(var5.x(var4.dCL), var4.dCL, var1)) {
               return var1;
            }

            net.minecraft.util.b var6 = var5.arJ();
            IBlockState var7 = var2.L(var5);
            if (var7.dg().xO() == Material.bhT && var7.b(BlockLiquid.bat) == 0 && var2.aG(var6)) {
               var2.d(var6, Blocks.cQP.yz());
               if (!var3.cLJ.cNc) {
                  var1.dap--;
               }

               var3.a(net.minecraft.stats.n.dtU[Item.p(this)]);
            }
         }

         return var1;
      }
   }

   @Override
   public int e(ItemStack var1, int var2) {
      return Blocks.cQP.e(Blocks.cQP.aM(var1.yP()));
   }
}
