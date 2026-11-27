package net.minecraft.block;

import java.util.List;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.b;
import net.minecraft.world.World;

public class BlockPressurePlate extends BlockBasePressurePlate {
   public static final PropertyBool bbC = PropertyBool.cv("powered");
   private final BlockPressurePlate$Sensitivity bbD;

   protected BlockPressurePlate(Material var1, BlockPressurePlate$Sensitivity var2) {
      super(var1);
      this.h(this.aWe.AE().a(bbC, false));
      this.bbD = var2;
   }

   @Override
   protected int j(IBlockState var1) {
      return var1.b(bbC) ? 15 : 0;
   }

   @Override
   protected IBlockState a(IBlockState var1, int var2) {
      return var1.a(bbC, var2 > 0);
   }

   @Override
   protected int l(World var1, b var2) {
      AxisAlignedBB var3 = this.x(var2);
      List var4;
      switch (this.bbD) {
         case bbE:
            var4 = var1.b(null, var3);
            break;
         case bbF:
            var4 = var1.a(EntityLivingBase.class, var3);
            break;
         default:
            return 0;
      }

      if (!var4.isEmpty()) {
         for (Entity var6 : var4) {
            if (!var6.UV()) {
               return 15;
            }
         }
      }

      return 0;
   }

   @Override
   public IBlockState aM(int var1) {
      return this.yz().a(bbC, var1 == 1);
   }

   @Override
   public int c(IBlockState var1) {
      return var1.b(bbC) ? 1 : 0;
   }

   @Override
   protected BlockState yx() {
      return new BlockState(this, bbC);
   }
}
