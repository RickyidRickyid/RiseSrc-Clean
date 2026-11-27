package net.minecraft.block;

import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.a;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.ao;
import net.minecraft.util.b;
import net.minecraft.world.World;

public abstract class BlockLog extends BlockRotatedPillar {
   public static final PropertyEnum<BlockLog$EnumAxis> bau = PropertyEnum.c("axis", BlockLog$EnumAxis.class);

   public BlockLog() {
      super(Material.bhP);
      this.a(a.csV);
      this.L(2.0F);
      this.a(aVx);
   }

   @Override
   public void d(World var1, b var2, IBlockState var3) {
      byte var4 = 4;
      byte var5 = 5;
      if (var1.e(var2.C(-5, -5, -5), var2.C(5, 5, 5))) {
         for (b var7 : b.b(var2.C(-4, -4, -4), var2.C(4, 4, 4))) {
            IBlockState var8 = var1.L(var7);
            if (var8.dg().xO() == Material.bhV && !var8.b(BlockLeaves.aZX)) {
               var1.a(var7, var8.a(BlockLeaves.aZX, true), 4);
            }
         }
      }
   }

   @Override
   public IBlockState a(World var1, b var2, ao var3, float var4, float var5, float var6, int var7, EntityLivingBase var8) {
      return super.a(var1, var2, var3, var4, var5, var6, var7, var8).a(bau, BlockLog$EnumAxis.a(var3.atx()));
   }
}
