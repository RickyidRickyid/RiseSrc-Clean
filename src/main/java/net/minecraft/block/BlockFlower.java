package net.minecraft.block;

import java.util.List;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.a;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

public abstract class BlockFlower extends BlockBush {
   protected PropertyEnum<BlockFlower$EnumFlowerType> aYt;

   protected BlockFlower() {
      this.h(this.aWe.AE().a(this.zc(), this.zb() == BlockFlower$EnumFlowerColor.aYw ? BlockFlower$EnumFlowerType.aYz : BlockFlower$EnumFlowerType.aYy));
   }

   @Override
   public int d(IBlockState var1) {
      return var1.b(this.zc()).yV();
   }

   @Override
   public void a(Item var1, a var2, List<ItemStack> var3) {
      for (BlockFlower$EnumFlowerType var7 : BlockFlower$EnumFlowerType.a(this.zb())) {
         var3.add(new ItemStack(var1, 1, var7.yV()));
      }
   }

   @Override
   public IBlockState aM(int var1) {
      return this.yz().a(this.zc(), BlockFlower$EnumFlowerType.a(this.zb(), var1));
   }

   public abstract BlockFlower$EnumFlowerColor zb();

   public IProperty<BlockFlower$EnumFlowerType> zc() {
      if (this.aYt == null) {
         this.aYt = PropertyEnum.a("type", BlockFlower$EnumFlowerType.class, new BlockFlower$1(this));
      }

      return this.aYt;
   }

   @Override
   public int c(IBlockState var1) {
      return var1.b(this.zc()).yV();
   }

   @Override
   protected BlockState yx() {
      return new BlockState(this, this.zc());
   }

   @Override
   public Block$EnumOffsetType yA() {
      return Block$EnumOffsetType.aWi;
   }
}
