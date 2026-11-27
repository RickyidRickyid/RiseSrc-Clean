package net.minecraft.block;

import java.util.List;
import java.util.Random;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.a;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.b;
import net.minecraft.util.av;
import net.minecraft.world.World;

public class BlockStainedGlass extends BlockBreakable {
   public static final PropertyEnum<b> bev = PropertyEnum.c("color", b.class);

   public BlockStainedGlass(Material var1) {
      super(var1, false);
      this.h(this.aWe.AE().a(bev, b.cXS));
      this.a(a.csV);
   }

   @Override
   public int d(IBlockState var1) {
      return var1.b(bev).yP();
   }

   @Override
   public void a(Item var1, a var2, List<ItemStack> var3) {
      for (b var7 : b.values()) {
         var3.add(new ItemStack(var1, 1, var7.yP()));
      }
   }

   @Override
   public MapColor b(IBlockState var1) {
      return var1.b(bev).lQ();
   }

   @Override
   public av ya() {
      return av.dBo;
   }

   @Override
   public int a(Random var1) {
      return 0;
   }

   @Override
   protected boolean yk() {
      return true;
   }

   @Override
   public boolean xS() {
      return false;
   }

   @Override
   public IBlockState aM(int var1) {
      return this.yz().a(bev, b.fS(var1));
   }

   @Override
   public void c(World var1, net.minecraft.util.b var2, IBlockState var3) {
      if (!var1.dGM) {
         BlockBeacon.m(var1, var2);
      }
   }

   @Override
   public void d(World var1, net.minecraft.util.b var2, IBlockState var3) {
      if (!var1.dGM) {
         BlockBeacon.m(var1, var2);
      }
   }

   @Override
   public int c(IBlockState var1) {
      return var1.b(bev).yP();
   }

   @Override
   protected BlockState yx() {
      return new BlockState(this, bev);
   }
}
