package net.minecraft.block;

import net.minecraft.block.material.Material;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.a;
import net.minecraft.init.Blocks;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.Vec3;
import net.minecraft.util.av;
import net.minecraft.util.b;
import net.minecraft.util.ce;
import net.minecraft.world.World;
import net.minecraft.world.l;

public abstract class BlockRailBase extends Block {
   protected final boolean bcn;

   public static boolean P(World var0, b var1) {
      return p(var0.L(var1));
   }

   public static boolean p(IBlockState var0) {
      Block var1 = var0.dg();
      return var1 == Blocks.cPN || var1 == Blocks.cOV || var1 == Blocks.cOW || var1 == Blocks.cRK;
   }

   protected BlockRailBase(boolean var1) {
      super(Material.bic);
      this.bcn = var1;
      this.a(0.0F, 0.0F, 0.0F, 1.0F, 0.125F, 1.0F);
      this.a(a.csY);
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
   public ce a(World var1, b var2, Vec3 var3, Vec3 var4) {
      this.c(var1, var2);
      return super.a(var1, var2, var3, var4);
   }

   @Override
   public void c(l var1, b var2) {
      IBlockState var3 = var1.L(var2);
      BlockRailBase$EnumRailDirection var4 = var3.dg() == this ? var3.b(this.zB()) : null;
      if (var4 != null && var4.zC()) {
         this.a(0.0F, 0.0F, 0.0F, 1.0F, 0.625F, 1.0F);
      } else {
         this.a(0.0F, 0.0F, 0.0F, 1.0F, 0.125F, 1.0F);
      }
   }

   @Override
   public boolean xS() {
      return false;
   }

   @Override
   public boolean d(World var1, b var2) {
      return World.v(var1, var2.arK());
   }

   @Override
   public void c(World var1, b var2, IBlockState var3) {
      if (!var1.dGM) {
         var3 = this.b(var1, var2, var3, true);
         if (this.bcn) {
            this.a(var1, var2, var3, this);
         }
      }
   }

   @Override
   public void a(World var1, b var2, IBlockState var3, Block var4) {
      if (!var1.dGM) {
         BlockRailBase$EnumRailDirection var5 = var3.b(this.zB());
         boolean var6 = !World.v(var1, var2.arK());
         if (var5 == BlockRailBase$EnumRailDirection.bcq && !World.v(var1, var2.arO())) {
            var6 = true;
         } else if (var5 == BlockRailBase$EnumRailDirection.bcr && !World.v(var1, var2.arN())) {
            var6 = true;
         } else if (var5 == BlockRailBase$EnumRailDirection.bcs && !World.v(var1, var2.arL())) {
            var6 = true;
         } else if (var5 == BlockRailBase$EnumRailDirection.bct && !World.v(var1, var2.arM())) {
            var6 = true;
         }

         if (var6) {
            this.a(var1, var2, var3, 0);
            var1.aL(var2);
         } else {
            this.b(var1, var2, var3, var4);
         }
      }
   }

   protected void b(World var1, b var2, IBlockState var3, Block var4) {
   }

   protected IBlockState b(World var1, b var2, IBlockState var3, boolean var4) {
      return var1.dGM ? var3 : new BlockRailBase$Rail(this, var1, var2, var3).c(var1.bb(var2), var4).zG();
   }

   @Override
   public int yr() {
      return 0;
   }

   @Override
   public av ya() {
      return av.dBn;
   }

   @Override
   public void d(World var1, b var2, IBlockState var3) {
      super.d(var1, var2, var3);
      if (var3.b(this.zB()).zC()) {
         var1.c(var2.arJ(), this);
      }

      if (this.bcn) {
         var1.c(var2, this);
         var1.c(var2.arK(), this);
      }
   }

   public abstract IProperty<BlockRailBase$EnumRailDirection> zB();
}
