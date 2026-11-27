package net.minecraft.item;

import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;

public class cf extends Item {
   public cf() {
      this.fU(1);
      this.fW(238);
      this.d(net.minecraft.creativetab.a.ctc);
   }

   @Override
   public boolean a(ItemStack var1, World var2, Block var3, net.minecraft.util.b var4, EntityLivingBase var5) {
      if (var3.xO() != Material.bhV && var3 != Blocks.cOY && var3 != Blocks.cOZ && var3 != Blocks.cQF && var3 != Blocks.cRk && var3 != Blocks.cPd) {
         return super.a(var1, var2, var3, var4, var5);
      } else {
         var1.b(1, var5);
         return true;
      }
   }

   @Override
   public boolean F(Block var1) {
      return var1 == Blocks.cOY || var1 == Blocks.cPx || var1 == Blocks.cRk;
   }

   @Override
   public float a(ItemStack var1, Block var2) {
      return var2 != Blocks.cOY && var2.xO() != Material.bhV ? (var2 == Blocks.cPd ? 5.0F : super.a(var1, var2)) : 15.0F;
   }
}
