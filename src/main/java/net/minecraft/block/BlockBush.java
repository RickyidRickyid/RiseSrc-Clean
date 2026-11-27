package net.minecraft.block;

import java.util.Random;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.a;
import net.minecraft.init.Blocks;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.av;
import net.minecraft.util.b;
import net.minecraft.world.World;

public class BlockBush extends Block {
   protected BlockBush() {
      this(Material.bhW);
   }

   protected BlockBush(Material var1) {
      this(var1, var1.Aw());
   }

   protected BlockBush(Material var1, MapColor var2) {
      super(var1, var2);
      this.P(true);
      float var3 = 0.2F;
      this.a(0.3F, 0.0F, 0.3F, 0.7F, 0.6F, 0.7F);
      this.a(a.csW);
   }

   @Override
   public boolean d(World var1, b var2) {
      return super.d(var1, var2) && this.l(var1.L(var2.arK()).dg());
   }

   protected boolean l(Block var1) {
      return var1 == Blocks.cOu || var1 == Blocks.cOv || var1 == Blocks.cPC;
   }

   @Override
   public void a(World var1, b var2, IBlockState var3, Block var4) {
      super.a(var1, var2, var3, var4);
      this.e(var1, var2, var3);
   }

   @Override
   public void b(World var1, b var2, IBlockState var3, Random var4) {
      this.e(var1, var2, var3);
   }

   protected void e(World var1, b var2, IBlockState var3) {
      if (!this.f(var1, var2, var3)) {
         this.a(var1, var2, var3, 0);
         var1.a(var2, Blocks.cOs.yz(), 3);
      }
   }

   public boolean f(World var1, b var2, IBlockState var3) {
      return this.l(var1.L(var2.arK()).dg());
   }

   @Override
   public AxisAlignedBB a(World var1, b var2, IBlockState var3) {
      return null;
   }

   @Override
   public boolean xX() {
      return false;
   }

   @Override
   public boolean xS() {
      return false;
   }

   @Override
   public av ya() {
      return av.dBn;
   }
}
