package net.minecraft.block;

import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyInteger;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.util.b;
import net.minecraft.util.bt;
import net.minecraft.world.World;

public class BlockPressurePlateWeighted extends BlockBasePressurePlate {
   public static final PropertyInteger bbH = PropertyInteger.e("power", 0, 15);
   private final int bbI;

   protected BlockPressurePlateWeighted(Material var1, int var2) {
      this(var1, var2, var1.Aw());
   }

   protected BlockPressurePlateWeighted(Material var1, int var2, MapColor var3) {
      super(var1, var3);
      this.h(this.aWe.AE().a(bbH, 0));
      this.bbI = var2;
   }

   @Override
   protected int l(World var1, b var2) {
      int var3 = Math.min(var1.a(Entity.class, this.x(var2)).size(), this.bbI);
      if (var3 > 0) {
         float var4 = (float)Math.min(this.bbI, var3) / (float)this.bbI;
         return bt.bM(var4 * 15.0F);
      } else {
         return 0;
      }
   }

   @Override
   protected int j(IBlockState var1) {
      return var1.b(bbH);
   }

   @Override
   protected IBlockState a(IBlockState var1, int var2) {
      return var1.a(bbH, var2);
   }

   @Override
   public int c(World var1) {
      return 10;
   }

   @Override
   public IBlockState aM(int var1) {
      return this.yz().a(bbH, var1);
   }

   @Override
   public int c(IBlockState var1) {
      return var1.b(bbH);
   }

   @Override
   protected BlockState yx() {
      return new BlockState(this, bbH);
   }
}
