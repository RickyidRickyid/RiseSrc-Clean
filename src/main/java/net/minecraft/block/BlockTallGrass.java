package net.minecraft.block;

import java.util.List;
import java.util.Random;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.a;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.stats.n;
import net.minecraft.util.b;
import net.minecraft.world.World;
import net.minecraft.world.d;
import net.minecraft.world.l;

public class BlockTallGrass extends BlockBush implements IGrowable {
   public static final PropertyEnum<BlockTallGrass$EnumType> bfV = PropertyEnum.c("type", BlockTallGrass$EnumType.class);

   protected BlockTallGrass() {
      super(Material.bhX);
      this.h(this.aWe.AE().a(bfV, BlockTallGrass$EnumType.bfW));
      float var1 = 0.4F;
      this.a(0.099999994F, 0.0F, 0.099999994F, 0.9F, 0.8F, 0.9F);
   }

   @Override
   public int yh() {
      return d.B(0.5, 1.0);
   }

   @Override
   public boolean f(World var1, b var2, IBlockState var3) {
      return this.l(var1.L(var2.arK()).dg());
   }

   @Override
   public boolean a(World var1, b var2) {
      return true;
   }

   @Override
   public int e(IBlockState var1) {
      if (var1.dg() != this) {
         return super.e(var1);
      } else {
         BlockTallGrass$EnumType var2 = var1.b(bfV);
         return var2 == BlockTallGrass$EnumType.bfW ? 16777215 : d.B(0.5, 1.0);
      }
   }

   @Override
   public int a(l var1, b var2, int var3) {
      return var1.aF(var2).bj(var2);
   }

   @Override
   public Item a(IBlockState var1, Random var2, int var3) {
      return var2.nextInt(8) == 0 ? Items.cTh : null;
   }

   @Override
   public int a(int var1, Random var2) {
      return 1 + var2.nextInt(var1 * 2 + 1);
   }

   @Override
   public void a(World var1, EntityPlayer var2, b var3, IBlockState var4, net.minecraft.tileentity.d var5) {
      if (!var1.dGM && var2.acA() != null && var2.acA().bP() == Items.cUy) {
         var2.a(n.dtS[Block.i(this)]);
         a(var1, var3, new ItemStack(Blocks.cOZ, 1, var4.b(bfV).yV()));
      } else {
         super.a(var1, var2, var3, var4, var5);
      }
   }

   @Override
   public int f(World var1, b var2) {
      IBlockState var3 = var1.L(var2);
      return var3.dg().c(var3);
   }

   @Override
   public void a(Item var1, a var2, List<ItemStack> var3) {
      for (int var4 = 1; var4 < 3; var4++) {
         var3.add(new ItemStack(var1, 1, var4));
      }
   }

   @Override
   public boolean a(World var1, b var2, IBlockState var3, boolean var4) {
      return var3.b(bfV) != BlockTallGrass$EnumType.bfW;
   }

   @Override
   public boolean a(World var1, Random var2, b var3, IBlockState var4) {
      return true;
   }

   @Override
   public void b(World var1, Random var2, b var3, IBlockState var4) {
      BlockDoublePlant$EnumPlantType var5 = BlockDoublePlant$EnumPlantType.aXH;
      if (var4.b(bfV) == BlockTallGrass$EnumType.bfY) {
         var5 = BlockDoublePlant$EnumPlantType.aXI;
      }

      if (Blocks.cRX.d(var1, var3)) {
         Blocks.cRX.a(var1, var3, var5, 2);
      }
   }

   @Override
   public IBlockState aM(int var1) {
      return this.yz().a(bfV, BlockTallGrass$EnumType.bs(var1));
   }

   @Override
   public int c(IBlockState var1) {
      return var1.b(bfV).yV();
   }

   @Override
   protected BlockState yx() {
      return new BlockState(this, bfV);
   }

   @Override
   public Block$EnumOffsetType yA() {
      return Block$EnumOffsetType.aWj;
   }
}
