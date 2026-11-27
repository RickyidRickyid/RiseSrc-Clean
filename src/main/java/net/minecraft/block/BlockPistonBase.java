package net.minecraft.block;

import java.util.List;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.properties.PropertyDirection;
import net.minecraft.block.state.BlockPistonStructureHelper;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.a;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.ae;
import net.minecraft.tileentity.d;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.ao;
import net.minecraft.util.b;
import net.minecraft.util.bt;
import net.minecraft.world.World;
import net.minecraft.world.l;

public class BlockPistonBase extends Block {
   public static final PropertyDirection baS = PropertyDirection.cw("facing");
   public static final PropertyBool baT = PropertyBool.cv("extended");
   private final boolean baU;

   public BlockPistonBase(boolean var1) {
      super(Material.bit);
      this.h(this.aWe.AE().a(baS, ao.dzI).a(baT, false));
      this.baU = var1;
      this.a(aVA);
      this.L(0.5F);
      this.a(a.csX);
   }

   @Override
   public boolean xX() {
      return false;
   }

   @Override
   public void a(World var1, b var2, IBlockState var3, EntityLivingBase var4, ItemStack var5) {
      var1.a(var2, var3.a(baS, a(var1, var2, var4)), 2);
      if (!var1.dGM) {
         this.v(var1, var2, var3);
      }
   }

   @Override
   public void a(World var1, b var2, IBlockState var3, Block var4) {
      if (!var1.dGM) {
         this.v(var1, var2, var3);
      }
   }

   @Override
   public void c(World var1, b var2, IBlockState var3) {
      if (!var1.dGM && var1.K(var2) == null) {
         this.v(var1, var2, var3);
      }
   }

   @Override
   public IBlockState a(World var1, b var2, ao var3, float var4, float var5, float var6, int var7, EntityLivingBase var8) {
      return this.yz().a(baS, a(var1, var2, var8)).a(baT, false);
   }

   private void v(World var1, b var2, IBlockState var3) {
      ao var4 = var3.b(baS);
      boolean var5 = this.g(var1, var2, var4);
      if (var5 && !var3.b(baT)) {
         if (new BlockPistonStructureHelper(var1, var2, var4, true).Az()) {
            var1.c(var2, this, 0, var4.PK());
         }
      } else if (!var5 && var3.b(baT)) {
         var1.a(var2, var3.a(baT, false), 2);
         var1.c(var2, this, 1, var4.PK());
      }
   }

   private boolean g(World var1, b var2, ao var3) {
      for (ao var7 : ao.values()) {
         if (var7 != var3 && var1.j(var2.x(var7), var7)) {
            return true;
         }
      }

      if (var1.j(var2, ao.dzG)) {
         return true;
      } else {
         b var9 = var2.arJ();

         for (ao var8 : ao.values()) {
            if (var8 != ao.dzG && var1.j(var9.x(var8), var8)) {
               return true;
            }
         }

         return false;
      }
   }

   @Override
   public boolean a(World var1, b var2, IBlockState var3, int var4, int var5) {
      ao var6 = var3.b(baS);
      if (!var1.dGM) {
         boolean var7 = this.g(var1, var2, var6);
         if (var7 && var4 == 1) {
            var1.a(var2, var3.a(baT, true), 2);
            return false;
         }

         if (!var7 && var4 == 0) {
            return false;
         }
      }

      if (var4 == 0) {
         if (!this.a(var1, var2, var6, true)) {
            return false;
         }

         var1.a(var2, var3.a(baT, true), 2);
         var1.a((double)var2.xf() + 0.5, (double)var2.xg() + 0.5, (double)var2.xj() + 0.5, "tile.piston.out", 0.5F, var1.dGA.nextFloat() * 0.25F + 0.6F);
      } else if (var4 == 1) {
         d var13 = var1.K(var2.x(var6));
         if (var13 instanceof ae) {
            ((ae)var13).arz();
         }

         var1.a(
            var2,
            Blocks.cPe
               .yz()
               .a(BlockPistonMoving.bbe, var6)
               .a(BlockPistonMoving.bbf, this.baU ? BlockPistonExtension$EnumPistonType.bbb : BlockPistonExtension$EnumPistonType.bba),
            3
         );
         var1.a(var2, BlockPistonMoving.a(this.aM(var5), var6, false, true));
         if (this.baU) {
            b var8 = var2.C(var6.att() * 2, var6.atu() * 2, var6.atv() * 2);
            Block var9 = var1.L(var8).dg();
            boolean var10 = false;
            if (var9 == Blocks.cPe && var1.K(var8) instanceof ae var12 && var12.zj() == var6 && var12.arx()) {
               var12.arz();
               var10 = true;
            }

            if (!var10 && var9.xO() != Material.bhM && a(var9, var1, var8, var6.ato(), false) && (var9.yr() == 0 || var9 == Blocks.cPb || var9 == Blocks.cOX)) {
               this.a(var1, var2, var6, false);
            }
         } else {
            var1.aL(var2.x(var6));
         }

         var1.a((double)var2.xf() + 0.5, (double)var2.xg() + 0.5, (double)var2.xj() + 0.5, "tile.piston.in", 0.5F, var1.dGA.nextFloat() * 0.15F + 0.6F);
      }

      return true;
   }

   @Override
   public void c(l var1, b var2) {
      IBlockState var3 = var1.L(var2);
      if (var3.dg() == this && var3.b(baT)) {
         float var4 = 0.25F;
         ao var5 = var3.b(baS);
         if (var5 != null) {
            switch (var5) {
               case dzG:
                  this.a(0.0F, 0.25F, 0.0F, 1.0F, 1.0F, 1.0F);
                  break;
               case dzH:
                  this.a(0.0F, 0.0F, 0.0F, 1.0F, 0.75F, 1.0F);
                  break;
               case dzI:
                  this.a(0.0F, 0.0F, 0.25F, 1.0F, 1.0F, 1.0F);
                  break;
               case dzJ:
                  this.a(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 0.75F);
                  break;
               case dzK:
                  this.a(0.25F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F);
                  break;
               case dzL:
                  this.a(0.0F, 0.0F, 0.0F, 0.75F, 1.0F, 1.0F);
            }
         }
      } else {
         this.a(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F);
      }
   }

   @Override
   public void yj() {
      this.a(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F);
   }

   @Override
   public void a(World var1, b var2, IBlockState var3, AxisAlignedBB var4, List<AxisAlignedBB> var5, Entity var6) {
      this.a(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F);
      super.a(var1, var2, var3, var4, var5, var6);
   }

   @Override
   public AxisAlignedBB a(World var1, b var2, IBlockState var3) {
      this.c(var1, var2);
      return super.a(var1, var2, var3);
   }

   @Override
   public boolean xS() {
      return false;
   }

   public static ao aQ(int var0) {
      int var1 = var0 & 7;
      return var1 > 5 ? null : ao.hy(var1);
   }

   public static ao a(World var0, b var1, EntityLivingBase var2) {
      if (bt.bz((float)var2.gW - (float)var1.xf()) < 2.0F && bt.bz((float)var2.gY - (float)var1.xj()) < 2.0F) {
         double var3 = var2.gX + (double)var2.getEyeHeight();
         if (var3 - (double)var1.xg() > 2.0) {
            return ao.dzH;
         }

         if ((double)var1.xg() - var3 > 0.0) {
            return ao.dzG;
         }
      }

      return var2.Vc().ato();
   }

   public static boolean a(Block var0, World var1, b var2, ao var3, boolean var4) {
      if (var0 == Blocks.cPr) {
         return false;
      } else if (!var1.Th().bm(var2)) {
         return false;
      } else if (var2.xg() >= 0 && (var3 != ao.dzG || var2.xg() != 0)) {
         if (var2.xg() <= var1.getHeight() - 1 && (var3 != ao.dzH || var2.xg() != var1.getHeight() - 1)) {
            if (var0 != Blocks.cPb && var0 != Blocks.cOX) {
               if (var0.b(var1, var2) == -1.0F) {
                  return false;
               }

               if (var0.yr() == 2) {
                  return false;
               }

               if (var0.yr() == 1) {
                  return var4;
               }
            } else if (var1.L(var2).b(baT)) {
               return false;
            }

            return !(var0 instanceof ITileEntityProvider);
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private boolean a(World var1, b var2, ao var3, boolean var4) {
      if (!var4) {
         var1.aL(var2.x(var3));
      }

      BlockPistonStructureHelper var5 = new BlockPistonStructureHelper(var1, var2, var3, var4);
      List var6 = var5.AA();
      List var7 = var5.AB();
      if (!var5.Az()) {
         return false;
      } else {
         int var8 = var6.size() + var7.size();
         Block[] var9 = new Block[var8];
         ao var10 = var4 ? var3 : var3.ato();

         for (int var11 = var7.size() - 1; var11 >= 0; var11--) {
            b var12 = (b)var7.get(var11);
            Block var13 = var1.L(var12).dg();
            var13.a(var1, var12, var1.L(var12), 0);
            var1.aL(var12);
            var8--;
            var9[var8] = var13;
         }

         for (int var15 = var6.size() - 1; var15 >= 0; var15--) {
            b var17 = (b)var6.get(var15);
            IBlockState var22 = var1.L(var17);
            Block var14 = var22.dg();
            var14.c(var22);
            var1.aL(var17);
            var17 = var17.x(var10);
            var1.a(var17, Blocks.cPe.yz().a(baS, var3), 4);
            var1.a(var17, BlockPistonMoving.a(var22, var3, var4, false));
            var8--;
            var9[var8] = var14;
         }

         b var16 = var2.x(var3);
         if (var4) {
            BlockPistonExtension$EnumPistonType var19 = this.baU ? BlockPistonExtension$EnumPistonType.bbb : BlockPistonExtension$EnumPistonType.bba;
            IBlockState var23 = Blocks.cPc.yz().a(BlockPistonExtension.baW, var3).a(BlockPistonExtension.baX, var19);
            IBlockState var24 = Blocks.cPe
               .yz()
               .a(BlockPistonMoving.bbe, var3)
               .a(BlockPistonMoving.bbf, this.baU ? BlockPistonExtension$EnumPistonType.bbb : BlockPistonExtension$EnumPistonType.bba);
            var1.a(var16, var24, 4);
            var1.a(var16, BlockPistonMoving.a(var23, var3, true, false));
         }

         for (int var20 = var7.size() - 1; var20 >= 0; var20--) {
            var1.c((b)var7.get(var20), var9[var8++]);
         }

         for (int var21 = var6.size() - 1; var21 >= 0; var21--) {
            var1.c((b)var6.get(var21), var9[var8++]);
         }

         if (var4) {
            var1.c(var16, Blocks.cPc);
            var1.c(var2, this);
         }

         return true;
      }
   }

   @Override
   public IBlockState g(IBlockState var1) {
      return this.yz().a(baS, ao.dzH);
   }

   @Override
   public IBlockState aM(int var1) {
      return this.yz().a(baS, aQ(var1)).a(baT, (var1 & 8) > 0);
   }

   @Override
   public int c(IBlockState var1) {
      int var2 = 0;
      var2 |= var1.b(baS).PK();
      if (var1.b(baT)) {
         var2 |= 8;
      }

      return var2;
   }

   @Override
   protected BlockState yx() {
      return new BlockState(this, baS, baT);
   }
}
