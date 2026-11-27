package net.minecraft.block;

import java.util.Arrays;
import java.util.List;
import java.util.Random;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.properties.PropertyDirection;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.a;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.Vec3;
import net.minecraft.util.ao;
import net.minecraft.util.ar;
import net.minecraft.util.av;
import net.minecraft.util.b;
import net.minecraft.util.ce;
import net.minecraft.world.World;
import net.minecraft.world.h;
import net.minecraft.world.l;

public class BlockStairs extends Block {
   public static final PropertyDirection bex = PropertyDirection.a("facing", ar.dAj);
   public static final PropertyEnum<BlockStairs$EnumHalf> bey = PropertyEnum.c("half", BlockStairs$EnumHalf.class);
   public static final PropertyEnum<BlockStairs$EnumShape> bez = PropertyEnum.c("shape", BlockStairs$EnumShape.class);
   private static final int[][] beA = new int[][]{{4, 5}, {5, 7}, {6, 7}, {4, 6}, {0, 1}, {1, 3}, {2, 3}, {0, 2}};
   private final Block beB;
   private final IBlockState beC;
   private boolean beD;
   private int beE;

   protected BlockStairs(IBlockState var1) {
      super(var1.dg().aWb);
      this.h(this.aWe.AE().a(bex, ao.dzI).a(bey, BlockStairs$EnumHalf.beG).a(bez, BlockStairs$EnumShape.beJ));
      this.beB = var1.dg();
      this.beC = var1;
      this.L(this.beB.aVO);
      this.K(this.beB.aVP / 3.0F);
      this.a(this.beB.aVZ);
      this.aN(255);
      this.a(a.csV);
   }

   @Override
   public void c(l var1, b var2) {
      if (this.beD) {
         this.a(
            0.5F * (float)(this.beE % 2),
            0.5F * (float)(this.beE / 4 % 2),
            0.5F * (float)(this.beE / 2 % 2),
            0.5F + 0.5F * (float)(this.beE % 2),
            0.5F + 0.5F * (float)(this.beE / 4 % 2),
            0.5F + 0.5F * (float)(this.beE / 2 % 2)
         );
      } else {
         this.a(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F);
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

   public void q(l var1, b var2) {
      if (var1.L(var2).b(bey) == BlockStairs$EnumHalf.beF) {
         this.a(0.0F, 0.5F, 0.0F, 1.0F, 1.0F, 1.0F);
      } else {
         this.a(0.0F, 0.0F, 0.0F, 1.0F, 0.5F, 1.0F);
      }
   }

   public static boolean u(Block var0) {
      return var0 instanceof BlockStairs;
   }

   public static boolean d(l var0, b var1, IBlockState var2) {
      IBlockState var3 = var0.L(var1);
      Block var4 = var3.dg();
      return u(var4) && var3.b(bey) == var2.b(bey) && var3.b(bex) == var2.b(bex);
   }

   public int r(l var1, b var2) {
      IBlockState var3 = var1.L(var2);
      ao var4 = var3.b(bex);
      BlockStairs$EnumHalf var5 = var3.b(bey);
      boolean var6 = var5 == BlockStairs$EnumHalf.beF;
      if (var4 == ao.dzL) {
         IBlockState var7 = var1.L(var2.arO());
         Block var8 = var7.dg();
         if (u(var8) && var5 == var7.b(bey)) {
            ao var9 = var7.b(bex);
            if (var9 == ao.dzI && !d(var1, var2.arM(), var3)) {
               return var6 ? 1 : 2;
            }

            if (var9 == ao.dzJ && !d(var1, var2.arL(), var3)) {
               return var6 ? 2 : 1;
            }
         }
      } else if (var4 == ao.dzK) {
         IBlockState var10 = var1.L(var2.arN());
         Block var13 = var10.dg();
         if (u(var13) && var5 == var10.b(bey)) {
            ao var16 = var10.b(bex);
            if (var16 == ao.dzI && !d(var1, var2.arM(), var3)) {
               return var6 ? 2 : 1;
            }

            if (var16 == ao.dzJ && !d(var1, var2.arL(), var3)) {
               return var6 ? 1 : 2;
            }
         }
      } else if (var4 == ao.dzJ) {
         IBlockState var11 = var1.L(var2.arM());
         Block var14 = var11.dg();
         if (u(var14) && var5 == var11.b(bey)) {
            ao var17 = var11.b(bex);
            if (var17 == ao.dzK && !d(var1, var2.arO(), var3)) {
               return var6 ? 2 : 1;
            }

            if (var17 == ao.dzL && !d(var1, var2.arN(), var3)) {
               return var6 ? 1 : 2;
            }
         }
      } else if (var4 == ao.dzI) {
         IBlockState var12 = var1.L(var2.arL());
         Block var15 = var12.dg();
         if (u(var15) && var5 == var12.b(bey)) {
            ao var18 = var12.b(bex);
            if (var18 == ao.dzK && !d(var1, var2.arO(), var3)) {
               return var6 ? 1 : 2;
            }

            if (var18 == ao.dzL && !d(var1, var2.arN(), var3)) {
               return var6 ? 2 : 1;
            }
         }
      }

      return 0;
   }

   public int s(l var1, b var2) {
      IBlockState var3 = var1.L(var2);
      ao var4 = var3.b(bex);
      BlockStairs$EnumHalf var5 = var3.b(bey);
      boolean var6 = var5 == BlockStairs$EnumHalf.beF;
      if (var4 == ao.dzL) {
         IBlockState var7 = var1.L(var2.arN());
         Block var8 = var7.dg();
         if (u(var8) && var5 == var7.b(bey)) {
            ao var9 = var7.b(bex);
            if (var9 == ao.dzI && !d(var1, var2.arL(), var3)) {
               return var6 ? 1 : 2;
            }

            if (var9 == ao.dzJ && !d(var1, var2.arM(), var3)) {
               return var6 ? 2 : 1;
            }
         }
      } else if (var4 == ao.dzK) {
         IBlockState var10 = var1.L(var2.arO());
         Block var13 = var10.dg();
         if (u(var13) && var5 == var10.b(bey)) {
            ao var16 = var10.b(bex);
            if (var16 == ao.dzI && !d(var1, var2.arL(), var3)) {
               return var6 ? 2 : 1;
            }

            if (var16 == ao.dzJ && !d(var1, var2.arM(), var3)) {
               return var6 ? 1 : 2;
            }
         }
      } else if (var4 == ao.dzJ) {
         IBlockState var11 = var1.L(var2.arL());
         Block var14 = var11.dg();
         if (u(var14) && var5 == var11.b(bey)) {
            ao var17 = var11.b(bex);
            if (var17 == ao.dzK && !d(var1, var2.arN(), var3)) {
               return var6 ? 2 : 1;
            }

            if (var17 == ao.dzL && !d(var1, var2.arO(), var3)) {
               return var6 ? 1 : 2;
            }
         }
      } else if (var4 == ao.dzI) {
         IBlockState var12 = var1.L(var2.arM());
         Block var15 = var12.dg();
         if (u(var15) && var5 == var12.b(bey)) {
            ao var18 = var12.b(bex);
            if (var18 == ao.dzK && !d(var1, var2.arN(), var3)) {
               return var6 ? 1 : 2;
            }

            if (var18 == ao.dzL && !d(var1, var2.arO(), var3)) {
               return var6 ? 2 : 1;
            }
         }
      }

      return 0;
   }

   public boolean t(l var1, b var2) {
      IBlockState var3 = var1.L(var2);
      ao var4 = var3.b(bex);
      BlockStairs$EnumHalf var5 = var3.b(bey);
      boolean var6 = var5 == BlockStairs$EnumHalf.beF;
      float var7 = 0.5F;
      float var8 = 1.0F;
      if (var6) {
         var7 = 0.0F;
         var8 = 0.5F;
      }

      float var9 = 0.0F;
      float var10 = 1.0F;
      float var11 = 0.0F;
      float var12 = 0.5F;
      boolean var13 = true;
      if (var4 == ao.dzL) {
         var9 = 0.5F;
         var12 = 1.0F;
         IBlockState var14 = var1.L(var2.arO());
         Block var15 = var14.dg();
         if (u(var15) && var5 == var14.b(bey)) {
            ao var16 = var14.b(bex);
            if (var16 == ao.dzI && !d(var1, var2.arM(), var3)) {
               var12 = 0.5F;
               var13 = false;
            } else if (var16 == ao.dzJ && !d(var1, var2.arL(), var3)) {
               var11 = 0.5F;
               var13 = false;
            }
         }
      } else if (var4 == ao.dzK) {
         var10 = 0.5F;
         var12 = 1.0F;
         IBlockState var17 = var1.L(var2.arN());
         Block var20 = var17.dg();
         if (u(var20) && var5 == var17.b(bey)) {
            ao var23 = var17.b(bex);
            if (var23 == ao.dzI && !d(var1, var2.arM(), var3)) {
               var12 = 0.5F;
               var13 = false;
            } else if (var23 == ao.dzJ && !d(var1, var2.arL(), var3)) {
               var11 = 0.5F;
               var13 = false;
            }
         }
      } else if (var4 == ao.dzJ) {
         var11 = 0.5F;
         var12 = 1.0F;
         IBlockState var18 = var1.L(var2.arM());
         Block var21 = var18.dg();
         if (u(var21) && var5 == var18.b(bey)) {
            ao var24 = var18.b(bex);
            if (var24 == ao.dzK && !d(var1, var2.arO(), var3)) {
               var10 = 0.5F;
               var13 = false;
            } else if (var24 == ao.dzL && !d(var1, var2.arN(), var3)) {
               var9 = 0.5F;
               var13 = false;
            }
         }
      } else if (var4 == ao.dzI) {
         IBlockState var19 = var1.L(var2.arL());
         Block var22 = var19.dg();
         if (u(var22) && var5 == var19.b(bey)) {
            ao var25 = var19.b(bex);
            if (var25 == ao.dzK && !d(var1, var2.arO(), var3)) {
               var10 = 0.5F;
               var13 = false;
            } else if (var25 == ao.dzL && !d(var1, var2.arN(), var3)) {
               var9 = 0.5F;
               var13 = false;
            }
         }
      }

      this.a(var9, var7, var11, var10, var8, var12);
      return var13;
   }

   public boolean u(l var1, b var2) {
      IBlockState var3 = var1.L(var2);
      ao var4 = var3.b(bex);
      BlockStairs$EnumHalf var5 = var3.b(bey);
      boolean var6 = var5 == BlockStairs$EnumHalf.beF;
      float var7 = 0.5F;
      float var8 = 1.0F;
      if (var6) {
         var7 = 0.0F;
         var8 = 0.5F;
      }

      float var9 = 0.0F;
      float var10 = 0.5F;
      float var11 = 0.5F;
      float var12 = 1.0F;
      boolean var13 = false;
      if (var4 == ao.dzL) {
         IBlockState var14 = var1.L(var2.arN());
         Block var15 = var14.dg();
         if (u(var15) && var5 == var14.b(bey)) {
            ao var16 = var14.b(bex);
            if (var16 == ao.dzI && !d(var1, var2.arL(), var3)) {
               var11 = 0.0F;
               var12 = 0.5F;
               var13 = true;
            } else if (var16 == ao.dzJ && !d(var1, var2.arM(), var3)) {
               var11 = 0.5F;
               var12 = 1.0F;
               var13 = true;
            }
         }
      } else if (var4 == ao.dzK) {
         IBlockState var17 = var1.L(var2.arO());
         Block var20 = var17.dg();
         if (u(var20) && var5 == var17.b(bey)) {
            var9 = 0.5F;
            var10 = 1.0F;
            ao var23 = var17.b(bex);
            if (var23 == ao.dzI && !d(var1, var2.arL(), var3)) {
               var11 = 0.0F;
               var12 = 0.5F;
               var13 = true;
            } else if (var23 == ao.dzJ && !d(var1, var2.arM(), var3)) {
               var11 = 0.5F;
               var12 = 1.0F;
               var13 = true;
            }
         }
      } else if (var4 == ao.dzJ) {
         IBlockState var18 = var1.L(var2.arL());
         Block var21 = var18.dg();
         if (u(var21) && var5 == var18.b(bey)) {
            var11 = 0.0F;
            var12 = 0.5F;
            ao var24 = var18.b(bex);
            if (var24 == ao.dzK && !d(var1, var2.arN(), var3)) {
               var13 = true;
            } else if (var24 == ao.dzL && !d(var1, var2.arO(), var3)) {
               var9 = 0.5F;
               var10 = 1.0F;
               var13 = true;
            }
         }
      } else if (var4 == ao.dzI) {
         IBlockState var19 = var1.L(var2.arM());
         Block var22 = var19.dg();
         if (u(var22) && var5 == var19.b(bey)) {
            ao var25 = var19.b(bex);
            if (var25 == ao.dzK && !d(var1, var2.arN(), var3)) {
               var13 = true;
            } else if (var25 == ao.dzL && !d(var1, var2.arO(), var3)) {
               var9 = 0.5F;
               var10 = 1.0F;
               var13 = true;
            }
         }
      }

      if (var13) {
         this.a(var9, var7, var11, var10, var8, var12);
      }

      return var13;
   }

   @Override
   public void a(World var1, b var2, IBlockState var3, AxisAlignedBB var4, List<AxisAlignedBB> var5, Entity var6) {
      this.q(var1, var2);
      super.a(var1, var2, var3, var4, var5, var6);
      boolean var7 = this.t(var1, var2);
      super.a(var1, var2, var3, var4, var5, var6);
      if (var7 && this.u(var1, var2)) {
         super.a(var1, var2, var3, var4, var5, var6);
      }

      this.a(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F);
   }

   @Override
   public void c(World var1, b var2, IBlockState var3, Random var4) {
      this.beB.c(var1, var2, var3, var4);
   }

   @Override
   public void a(World var1, b var2, EntityPlayer var3) {
      this.beB.a(var1, var2, var3);
   }

   @Override
   public void b(World var1, b var2, IBlockState var3) {
      this.beB.b(var1, var2, var3);
   }

   @Override
   public int b(l var1, b var2) {
      return this.beB.b(var1, var2);
   }

   @Override
   public float B(Entity var1) {
      return this.beB.B(var1);
   }

   @Override
   public av ya() {
      return this.beB.ya();
   }

   @Override
   public int c(World var1) {
      return this.beB.c(var1);
   }

   @Override
   public AxisAlignedBB c(World var1, b var2) {
      return this.beB.c(var1, var2);
   }

   @Override
   public Vec3 a(World var1, b var2, Entity var3, Vec3 var4) {
      return this.beB.a(var1, var2, var3, var4);
   }

   @Override
   public boolean xY() {
      return this.beB.xY();
   }

   @Override
   public boolean a(IBlockState var1, boolean var2) {
      return this.beB.a(var1, var2);
   }

   @Override
   public boolean d(World var1, b var2) {
      return this.beB.d(var1, var2);
   }

   @Override
   public void c(World var1, b var2, IBlockState var3) {
      this.a(var1, var2, this.beC, Blocks.cOs);
      this.beB.c(var1, var2, this.beC);
   }

   @Override
   public void d(World var1, b var2, IBlockState var3) {
      this.beB.d(var1, var2, this.beC);
   }

   @Override
   public void a(World var1, b var2, Entity var3) {
      this.beB.a(var1, var2, var3);
   }

   @Override
   public void b(World var1, b var2, IBlockState var3, Random var4) {
      this.beB.b(var1, var2, var3, var4);
   }

   @Override
   public boolean a(World var1, b var2, IBlockState var3, EntityPlayer var4, ao var5, float var6, float var7, float var8) {
      return this.beB.a(var1, var2, this.beC, var4, ao.dzG, 0.0F, 0.0F, 0.0F);
   }

   @Override
   public void a(World var1, b var2, h var3) {
      this.beB.a(var1, var2, var3);
   }

   @Override
   public MapColor b(IBlockState var1) {
      return this.beB.b(this.beC);
   }

   @Override
   public IBlockState a(World var1, b var2, ao var3, float var4, float var5, float var6, int var7, EntityLivingBase var8) {
      IBlockState var9 = super.a(var1, var2, var3, var4, var5, var6, var7, var8);
      var9 = var9.a(bex, var8.Vc()).a(bez, BlockStairs$EnumShape.beJ);
      return var3 == ao.dzG || var3 != ao.dzH && !((double)var5 <= 0.5) ? var9.a(bey, BlockStairs$EnumHalf.beF) : var9.a(bey, BlockStairs$EnumHalf.beG);
   }

   @Override
   public ce a(World var1, b var2, Vec3 var3, Vec3 var4) {
      ce[] var5 = new ce[8];
      IBlockState var6 = var1.L(var2);
      int var7 = var6.b(bex).atm();
      boolean var8 = var6.b(bey) == BlockStairs$EnumHalf.beF;
      int[] var9 = beA[var7 + (var8 ? 4 : 0)];
      this.beD = true;

      for (int var10 = 0; var10 < 8; var10++) {
         this.beE = var10;
         if (Arrays.binarySearch(var9, var10) < 0) {
            var5[var10] = super.a(var1, var2, var3, var4);
         }
      }

      for (int var13 : var9) {
         var5[var13] = null;
      }

      ce var20 = null;
      double var21 = 0.0;

      for (ce var16 : var5) {
         if (var16 != null) {
            double var17 = var16.dei.y(var4);
            if (var17 > var21) {
               var20 = var16;
               var21 = var17;
            }
         }
      }

      return var20;
   }

   @Override
   public IBlockState aM(int var1) {
      IBlockState var2 = this.yz().a(bey, (var1 & 4) > 0 ? BlockStairs$EnumHalf.beF : BlockStairs$EnumHalf.beG);
      return var2.a(bex, ao.hy(5 - (var1 & 3)));
   }

   @Override
   public int c(IBlockState var1) {
      byte var2 = 0;
      if (var1.b(bey) == BlockStairs$EnumHalf.beF) {
         var2 |= 4;
      }

      return var2 | 5 - var1.b(bex).PK();
   }

   @Override
   public IBlockState a(IBlockState var1, l var2, b var3) {
      if (this.t(var2, var3)) {
         switch (this.s(var2, var3)) {
            case 0:
               var1 = var1.a(bez, BlockStairs$EnumShape.beJ);
               break;
            case 1:
               var1 = var1.a(bez, BlockStairs$EnumShape.beL);
               break;
            case 2:
               var1 = var1.a(bez, BlockStairs$EnumShape.beK);
         }
      } else {
         switch (this.r(var2, var3)) {
            case 0:
               var1 = var1.a(bez, BlockStairs$EnumShape.beJ);
               break;
            case 1:
               var1 = var1.a(bez, BlockStairs$EnumShape.beN);
               break;
            case 2:
               var1 = var1.a(bez, BlockStairs$EnumShape.beM);
         }
      }

      return var1;
   }

   @Override
   protected BlockState yx() {
      return new BlockState(this, bex, bey, bez);
   }
}
