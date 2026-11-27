package net.minecraft.block;

import java.util.Random;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.Item;
import net.minecraft.util.ao;
import net.minecraft.util.b;
import net.minecraft.world.World;

public class BlockHugeMushroom extends Block {
   public static final PropertyEnum<BlockHugeMushroom$EnumType> aZy = PropertyEnum.c("variant", BlockHugeMushroom$EnumType.class);
   private final Block aZz;

   public BlockHugeMushroom(Material var1, MapColor var2, Block var3) {
      super(var1, var2);
      this.h(this.aWe.AE().a(aZy, BlockHugeMushroom$EnumType.aZL));
      this.aZz = var3;
   }

   @Override
   public int a(Random var1) {
      return Math.max(0, var1.nextInt(10) - 7);
   }

   @Override
   public MapColor b(IBlockState var1) {
      switch ((BlockHugeMushroom$EnumType)var1.b(aZy)) {
         case aZJ:
            return MapColor.bhc;
         case aZK:
            return MapColor.bhc;
         case aZL:
         default:
            return super.b(var1);
         case aZM:
            return MapColor.bhd;
      }
   }

   @Override
   public Item a(IBlockState var1, Random var2, int var3) {
      return Item.I(this.aZz);
   }

   @Override
   public Item e(World var1, b var2) {
      return Item.I(this.aZz);
   }

   @Override
   public IBlockState a(World var1, b var2, ao var3, float var4, float var5, float var6, int var7, EntityLivingBase var8) {
      return this.yz();
   }

   @Override
   public IBlockState aM(int var1) {
      return this.yz().a(aZy, BlockHugeMushroom$EnumType.aY(var1));
   }

   @Override
   public int c(IBlockState var1) {
      return var1.b(aZy).yP();
   }

   @Override
   protected BlockState yx() {
      return new BlockState(this, aZy);
   }
}
