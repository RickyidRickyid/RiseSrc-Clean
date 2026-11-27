package net.minecraft.block;

import java.util.List;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.a;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.stats.n;
import net.minecraft.tileentity.d;
import net.minecraft.util.b;
import net.minecraft.world.World;

public class BlockNewLeaf extends BlockLeaves {
   public static final PropertyEnum<BlockPlanks$EnumType> baE = PropertyEnum.a("variant", BlockPlanks$EnumType.class, new BlockNewLeaf$1());

   public BlockNewLeaf() {
      this.h(this.aWe.AE().a(baE, BlockPlanks$EnumType.bbl).a(aZX, true).a(aZW, true));
   }

   @Override
   protected void e(World var1, b var2, IBlockState var3, int var4) {
      if (var3.b(baE) == BlockPlanks$EnumType.bbm && var1.dGA.nextInt(var4) == 0) {
         a(var1, var2, new ItemStack(Items.cSy, 1, 0));
      }
   }

   @Override
   public int d(IBlockState var1) {
      return var1.b(baE).yP();
   }

   @Override
   public int f(World var1, b var2) {
      IBlockState var3 = var1.L(var2);
      return var3.dg().c(var3) & 3;
   }

   @Override
   public void a(Item var1, a var2, List<ItemStack> var3) {
      var3.add(new ItemStack(var1, 1, 0));
      var3.add(new ItemStack(var1, 1, 1));
   }

   @Override
   protected ItemStack f(IBlockState var1) {
      return new ItemStack(Item.I(this), 1, var1.b(baE).yP() - 4);
   }

   @Override
   public IBlockState aM(int var1) {
      return this.yz().a(baE, this.aZ(var1)).a(aZW, (var1 & 4) == 0).a(aZX, (var1 & 8) > 0);
   }

   @Override
   public int c(IBlockState var1) {
      int var2 = 0;
      var2 |= var1.b(baE).yP() - 4;
      if (!var1.b(aZW)) {
         var2 |= 4;
      }

      if (var1.b(aZX)) {
         var2 |= 8;
      }

      return var2;
   }

   @Override
   public BlockPlanks$EnumType aZ(int var1) {
      return BlockPlanks$EnumType.bd((var1 & 3) + 4);
   }

   @Override
   protected BlockState yx() {
      return new BlockState(this, baE, aZX, aZW);
   }

   @Override
   public void a(World var1, EntityPlayer var2, b var3, IBlockState var4, d var5) {
      if (!var1.dGM && var2.acA() != null && var2.acA().bP() == Items.cUy) {
         var2.a(n.dtS[Block.i(this)]);
         a(var1, var3, new ItemStack(Item.I(this), 1, var4.b(baE).yP() - 4));
      } else {
         super.a(var1, var2, var3, var4, var5);
      }
   }
}
