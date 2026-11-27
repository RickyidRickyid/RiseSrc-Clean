package net.minecraft.block;

import java.util.Random;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyDirection;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.tileentity.ae;
import net.minecraft.tileentity.d;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.Vec3;
import net.minecraft.util.ao;
import net.minecraft.util.b;
import net.minecraft.util.ce;
import net.minecraft.world.World;
import net.minecraft.world.l;

public class BlockPistonMoving extends BlockContainer {
   public static final PropertyDirection bbe = BlockPistonExtension.baW;
   public static final PropertyEnum<BlockPistonExtension$EnumPistonType> bbf = BlockPistonExtension.baX;

   public BlockPistonMoving() {
      super(Material.bit);
      this.h(this.aWe.AE().a(bbe, ao.dzI).a(bbf, BlockPistonExtension$EnumPistonType.bba));
      this.L(-1.0F);
   }

   @Override
   public d a(World var1, int var2) {
      return null;
   }

   public static d a(IBlockState var0, ao var1, boolean var2, boolean var3) {
      return new ae(var0, var1, var2, var3);
   }

   @Override
   public void d(World var1, b var2, IBlockState var3) {
      d var4 = var1.K(var2);
      if (var4 instanceof ae) {
         ((ae)var4).arz();
      } else {
         super.d(var1, var2, var3);
      }
   }

   @Override
   public boolean d(World var1, b var2) {
      return false;
   }

   @Override
   public boolean a(World var1, b var2, ao var3) {
      return false;
   }

   @Override
   public void b(World var1, b var2, IBlockState var3) {
      b var4 = var2.x(var3.b(bbe).ato());
      IBlockState var5 = var1.L(var4);
      if (var5.dg() instanceof BlockPistonBase && var5.b(BlockPistonBase.baT)) {
         var1.aL(var4);
      }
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
   public boolean a(World var1, b var2, IBlockState var3, EntityPlayer var4, ao var5, float var6, float var7, float var8) {
      if (!var1.dGM && var1.K(var2) == null) {
         var1.aL(var2);
         return true;
      } else {
         return false;
      }
   }

   @Override
   public Item a(IBlockState var1, Random var2, int var3) {
      return null;
   }

   @Override
   public void a(World var1, b var2, IBlockState var3, float var4, int var5) {
      if (!var1.dGM) {
         ae var6 = this.o(var1, var2);
         if (var6 != null) {
            IBlockState var7 = var6.arw();
            var7.dg().a(var1, var2, var7, 0);
         }
      }
   }

   @Override
   public ce a(World var1, b var2, Vec3 var3, Vec3 var4) {
      return null;
   }

   @Override
   public void a(World var1, b var2, IBlockState var3, Block var4) {
      if (!var1.dGM) {
         var1.K(var2);
      }
   }

   @Override
   public AxisAlignedBB a(World var1, b var2, IBlockState var3) {
      ae var4 = this.o(var1, var2);
      if (var4 == null) {
         return null;
      } else {
         float var5 = var4.bF(0.0F);
         if (var4.arx()) {
            var5 = 1.0F - var5;
         }

         return this.a(var1, var2, var4.arw(), var5, var4.zj());
      }
   }

   @Override
   public void c(l var1, b var2) {
      ae var3 = this.o(var1, var2);
      if (var3 != null) {
         IBlockState var4 = var3.arw();
         Block var5 = var4.dg();
         if (var5 == this || var5.xO() == Material.bhM) {
            return;
         }

         float var6 = var3.bF(0.0F);
         if (var3.arx()) {
            var6 = 1.0F - var6;
         }

         var5.c(var1, var2);
         if (var5 == Blocks.cPb || var5 == Blocks.cOX) {
            var6 = 0.0F;
         }

         ao var7 = var3.zj();
         this.aVT = var5.yb() - (double)((float)var7.att() * var6);
         this.aVU = var5.yd() - (double)((float)var7.atu() * var6);
         this.aVV = var5.yf() - (double)((float)var7.atv() * var6);
         this.aVW = var5.yc() - (double)((float)var7.att() * var6);
         this.aVX = var5.ye() - (double)((float)var7.atu() * var6);
         this.aVY = var5.yg() - (double)((float)var7.atv() * var6);
      }
   }

   public AxisAlignedBB a(World var1, b var2, IBlockState var3, float var4, ao var5) {
      if (var3.dg() != this && var3.dg().xO() != Material.bhM) {
         AxisAlignedBB var6 = var3.dg().a(var1, var2, var3);
         if (var6 == null) {
            return null;
         } else {
            double var7 = var6.dwX;
            double var9 = var6.dwY;
            double var11 = var6.dwZ;
            double var13 = var6.dxa;
            double var15 = var6.dxb;
            double var17 = var6.dxc;
            if (var5.att() < 0) {
               var7 -= (double)((float)var5.att() * var4);
            } else {
               var13 -= (double)((float)var5.att() * var4);
            }

            if (var5.atu() < 0) {
               var9 -= (double)((float)var5.atu() * var4);
            } else {
               var15 -= (double)((float)var5.atu() * var4);
            }

            if (var5.atv() < 0) {
               var11 -= (double)((float)var5.atv() * var4);
            } else {
               var17 -= (double)((float)var5.atv() * var4);
            }

            return new AxisAlignedBB(var7, var9, var11, var13, var15, var17);
         }
      } else {
         return null;
      }
   }

   private ae o(l var1, b var2) {
      d var3 = var1.K(var2);
      return var3 instanceof ae ? (ae)var3 : null;
   }

   @Override
   public Item e(World var1, b var2) {
      return null;
   }

   @Override
   public IBlockState aM(int var1) {
      return this.yz()
         .a(bbe, BlockPistonExtension.aQ(var1))
         .a(bbf, (var1 & 8) > 0 ? BlockPistonExtension$EnumPistonType.bbb : BlockPistonExtension$EnumPistonType.bba);
   }

   @Override
   public int c(IBlockState var1) {
      int var2 = 0;
      var2 |= var1.b(bbe).PK();
      if (var1.b(bbf) == BlockPistonExtension$EnumPistonType.bbb) {
         var2 |= 8;
      }

      return var2;
   }

   @Override
   protected BlockState yx() {
      return new BlockState(this, bbe, bbf);
   }
}
