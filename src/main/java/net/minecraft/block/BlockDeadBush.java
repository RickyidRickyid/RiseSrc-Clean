package net.minecraft.block;

import java.util.Random;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.stats.n;
import net.minecraft.tileentity.d;
import net.minecraft.util.b;
import net.minecraft.world.World;

public class BlockDeadBush extends BlockBush {
   protected BlockDeadBush() {
      super(Material.bhX);
      float var1 = 0.4F;
      this.a(0.099999994F, 0.0F, 0.099999994F, 0.9F, 0.8F, 0.9F);
   }

   @Override
   public MapColor b(IBlockState var1) {
      return MapColor.bhn;
   }

   @Override
   protected boolean l(Block var1) {
      return var1 == Blocks.cOE || var1 == Blocks.cRR || var1 == Blocks.cRM || var1 == Blocks.cOv;
   }

   @Override
   public boolean a(World var1, b var2) {
      return true;
   }

   @Override
   public Item a(IBlockState var1, Random var2, int var3) {
      return null;
   }

   @Override
   public void a(World var1, EntityPlayer var2, b var3, IBlockState var4, d var5) {
      if (!var1.dGM && var2.acA() != null && var2.acA().bP() == Items.cUy) {
         var2.a(n.dtS[Block.i(this)]);
         a(var1, var3, new ItemStack(Blocks.cPa, 1, 0));
      } else {
         super.a(var1, var2, var3, var4, var5);
      }
   }
}
