package net.minecraft.init;

import net.minecraft.block.Block;
import net.minecraft.block.BlockDispenser;
import net.minecraft.block.BlockLiquid;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.dispenser.a;
import net.minecraft.dispenser.e;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.s;
import net.minecraft.util.b;
import net.minecraft.world.World;

class Bootstrap$11 extends a {
   private final a cSm = new a();

   @Override
   public ItemStack b(e var1, ItemStack var2) {
      World var3 = var1.df();
      b var4 = var1.dh().x(BlockDispenser.aQ(var1.zS()));
      IBlockState var5 = var3.L(var4);
      Block var6 = var5.dg();
      Material var7 = var6.xO();
      Item var8;
      if (Material.bhT.equals(var7) && var6 instanceof BlockLiquid && var5.b(BlockLiquid.bat) == 0) {
         var8 = Items.cTR;
      } else {
         if (!Material.bhU.equals(var7) || !(var6 instanceof BlockLiquid) || var5.b(BlockLiquid.bat) != 0) {
            return super.b(var1, var2);
         }

         var8 = Items.cTS;
      }

      var3.aL(var4);
      if (--var2.dap == 0) {
         var2.r(var8);
         var2.dap = 1;
      } else if (var1.<s>zT().aU(new ItemStack(var8)) < 0) {
         this.cSm.a(var1, new ItemStack(var8));
      }

      return var2;
   }
}
