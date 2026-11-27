package net.minecraft.block;

import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.tileentity.d;
import net.minecraft.util.ao;
import net.minecraft.util.b;
import net.minecraft.world.World;

public abstract class BlockContainer extends Block implements ITileEntityProvider {
   protected BlockContainer(Material var1) {
      this(var1, var1.Aw());
   }

   protected BlockContainer(Material var1, MapColor var2) {
      super(var1, var2);
      this.aVS = true;
   }

   protected boolean d(World var1, b var2, ao var3) {
      return var1.L(var2.x(var3)).dg().xO() == Material.bim;
   }

   protected boolean v(World var1, b var2) {
      return this.d(var1, var2, ao.dzI) || this.d(var1, var2, ao.dzJ) || this.d(var1, var2, ao.dzK) || this.d(var1, var2, ao.dzL);
   }

   @Override
   public int xT() {
      return -1;
   }

   @Override
   public void d(World var1, b var2, IBlockState var3) {
      super.d(var1, var2, var3);
      var1.aU(var2);
   }

   @Override
   public boolean a(World var1, b var2, IBlockState var3, int var4, int var5) {
      super.a(var1, var2, var3, var4, var5);
      d var6 = var1.K(var2);
      return var6 != null && var6.aE(var4, var5);
   }
}
