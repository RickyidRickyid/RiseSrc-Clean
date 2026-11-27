package net.minecraft.block;

import java.util.List;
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

public class BlockStainedGlassPane extends BlockPane {
   public static final PropertyEnum<b> bew = PropertyEnum.c("color", b.class);

   public BlockStainedGlassPane() {
      super(Material.bie, false);
      this.h(this.aWe.AE().a(baN, false).a(baO, false).a(baP, false).a(baQ, false).a(bew, b.cXS));
      this.a(a.csW);
   }

   @Override
   public int d(IBlockState var1) {
      return var1.b(bew).yP();
   }

   @Override
   public void a(Item var1, a var2, List<ItemStack> var3) {
      for (int var4 = 0; var4 < b.values().length; var4++) {
         var3.add(new ItemStack(var1, 1, var4));
      }
   }

   @Override
   public MapColor b(IBlockState var1) {
      return var1.b(bew).lQ();
   }

   @Override
   public av ya() {
      return av.dBo;
   }

   @Override
   public IBlockState aM(int var1) {
      return this.yz().a(bew, b.fS(var1));
   }

   @Override
   public int c(IBlockState var1) {
      return var1.b(bew).yP();
   }

   @Override
   protected BlockState yx() {
      return new BlockState(this, baN, baO, baQ, baP, bew);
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
}
