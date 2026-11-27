package net.minecraft.block;

import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyDirection;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.a;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.passive.j;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.ab;
import net.minecraft.inventory.ah;
import net.minecraft.inventory.ai;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.d;
import net.minecraft.tileentity.m;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.ao;
import net.minecraft.util.ap;
import net.minecraft.util.ar;
import net.minecraft.util.b;
import net.minecraft.util.bt;
import net.minecraft.world.World;
import net.minecraft.world.l;
import net.minecraft.world.n;

public class BlockChest extends BlockContainer {
   public static final PropertyDirection aWQ = PropertyDirection.a("facing", ar.dAj);
   public final int aWR;

   protected BlockChest(int var1) {
      super(Material.bhP);
      this.h(this.aWe.AE().a(aWQ, ao.dzI));
      this.aWR = var1;
      this.a(a.csW);
      this.a(0.0625F, 0.0F, 0.0625F, 0.9375F, 0.875F, 0.9375F);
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
   public int xT() {
      return 2;
   }

   @Override
   public void c(l var1, b var2) {
      if (var1.L(var2.arL()).dg() == this) {
         this.a(0.0625F, 0.0F, 0.0F, 0.9375F, 0.875F, 0.9375F);
      } else if (var1.L(var2.arM()).dg() == this) {
         this.a(0.0625F, 0.0F, 0.0625F, 0.9375F, 0.875F, 1.0F);
      } else if (var1.L(var2.arN()).dg() == this) {
         this.a(0.0F, 0.0F, 0.0625F, 0.9375F, 0.875F, 0.9375F);
      } else if (var1.L(var2.arO()).dg() == this) {
         this.a(0.0625F, 0.0F, 0.0625F, 1.0F, 0.875F, 0.9375F);
      } else {
         this.a(0.0625F, 0.0F, 0.0625F, 0.9375F, 0.875F, 0.9375F);
      }
   }

   @Override
   public void c(World var1, b var2, IBlockState var3) {
      this.i(var1, var2, var3);

      for (ao var5 : ar.dAj) {
         b var6 = var2.x(var5);
         IBlockState var7 = var1.L(var6);
         if (var7.dg() == this) {
            this.i(var1, var6, var7);
         }
      }
   }

   @Override
   public IBlockState a(World var1, b var2, ao var3, float var4, float var5, float var6, int var7, EntityLivingBase var8) {
      return this.yz().a(aWQ, var8.Vc());
   }

   @Override
   public void a(World var1, b var2, IBlockState var3, EntityLivingBase var4, ItemStack var5) {
      ao var6 = ao.hz(bt.aI((double)(var4.pn * 4.0F / 360.0F) + 0.5) & 3).ato();
      var3 = var3.a(aWQ, var6);
      b var7 = var2.arL();
      b var8 = var2.arM();
      b var9 = var2.arN();
      b var10 = var2.arO();
      boolean var11 = this == var1.L(var7).dg();
      boolean var12 = this == var1.L(var8).dg();
      boolean var13 = this == var1.L(var9).dg();
      boolean var14 = this == var1.L(var10).dg();
      if (!var11 && !var12 && !var13 && !var14) {
         var1.a(var2, var3, 3);
      } else if (var6.atx() != ap.dzX || !var11 && !var12) {
         if (var6.atx() == ap.dzZ && (var13 || var14)) {
            if (var13) {
               var1.a(var9, var3, 3);
            } else {
               var1.a(var10, var3, 3);
            }

            var1.a(var2, var3, 3);
         }
      } else {
         if (var11) {
            var1.a(var7, var3, 3);
         } else {
            var1.a(var8, var3, 3);
         }

         var1.a(var2, var3, 3);
      }

      if (var5.aeZ()) {
         d var15 = var1.K(var2);
         if (var15 instanceof m) {
            ((m)var15).ev(var5.getDisplayName());
         }
      }
   }

   public IBlockState i(World var1, b var2, IBlockState var3) {
      if (var1.dGM) {
         return var3;
      } else {
         IBlockState var4 = var1.L(var2.arL());
         IBlockState var5 = var1.L(var2.arM());
         IBlockState var6 = var1.L(var2.arN());
         IBlockState var7 = var1.L(var2.arO());
         ao var8 = var3.b(aWQ);
         Block var9 = var4.dg();
         Block var10 = var5.dg();
         Block var11 = var6.dg();
         Block var12 = var7.dg();
         if (var9 != this && var10 != this) {
            boolean var22 = var9.isFullBlock();
            boolean var23 = var10.isFullBlock();
            if (var11 == this || var12 == this) {
               b var24 = var11 == this ? var2.arN() : var2.arO();
               IBlockState var25 = var1.L(var24.arL());
               IBlockState var26 = var1.L(var24.arM());
               var8 = ao.dzJ;
               ao var27;
               if (var11 == this) {
                  var27 = var6.b(aWQ);
               } else {
                  var27 = var7.b(aWQ);
               }

               if (var27 == ao.dzI) {
                  var8 = ao.dzI;
               }

               Block var19 = var25.dg();
               Block var20 = var26.dg();
               if ((var22 || var19.isFullBlock()) && !var23 && !var20.isFullBlock()) {
                  var8 = ao.dzJ;
               }

               if ((var23 || var20.isFullBlock()) && !var22 && !var19.isFullBlock()) {
                  var8 = ao.dzI;
               }
            }
         } else {
            b var13 = var9 == this ? var2.arL() : var2.arM();
            IBlockState var14 = var1.L(var13.arN());
            IBlockState var15 = var1.L(var13.arO());
            var8 = ao.dzL;
            ao var16;
            if (var9 == this) {
               var16 = var4.b(aWQ);
            } else {
               var16 = var5.b(aWQ);
            }

            if (var16 == ao.dzK) {
               var8 = ao.dzK;
            }

            Block var17 = var14.dg();
            Block var18 = var15.dg();
            if ((var11.isFullBlock() || var17.isFullBlock()) && !var12.isFullBlock() && !var18.isFullBlock()) {
               var8 = ao.dzL;
            }

            if ((var12.isFullBlock() || var18.isFullBlock()) && !var11.isFullBlock() && !var17.isFullBlock()) {
               var8 = ao.dzK;
            }
         }

         var3 = var3.a(aWQ, var8);
         var1.a(var2, var3, 3);
         return var3;
      }
   }

   public IBlockState j(World var1, b var2, IBlockState var3) {
      ao var4 = null;

      for (ao var6 : ar.dAj) {
         IBlockState var7 = var1.L(var2.x(var6));
         if (var7.dg() == this) {
            return var3;
         }

         if (var7.dg().isFullBlock()) {
            if (var4 != null) {
               var4 = null;
               break;
            }

            var4 = var6;
         }
      }

      if (var4 != null) {
         return var3.a(aWQ, var4.ato());
      } else {
         ao var8 = var3.b(aWQ);
         if (var1.L(var2.x(var8)).dg().isFullBlock()) {
            var8 = var8.ato();
         }

         if (var1.L(var2.x(var8)).dg().isFullBlock()) {
            var8 = var8.atp();
         }

         if (var1.L(var2.x(var8)).dg().isFullBlock()) {
            var8 = var8.ato();
         }

         return var3.a(aWQ, var8);
      }
   }

   @Override
   public boolean d(World var1, b var2) {
      int var3 = 0;
      b var4 = var2.arN();
      b var5 = var2.arO();
      b var6 = var2.arL();
      b var7 = var2.arM();
      if (var1.L(var4).dg() == this) {
         if (this.q(var1, var4)) {
            return false;
         }

         var3++;
      }

      if (var1.L(var5).dg() == this) {
         if (this.q(var1, var5)) {
            return false;
         }

         var3++;
      }

      if (var1.L(var6).dg() == this) {
         if (this.q(var1, var6)) {
            return false;
         }

         var3++;
      }

      if (var1.L(var7).dg() == this) {
         if (this.q(var1, var7)) {
            return false;
         }

         var3++;
      }

      return var3 <= 1;
   }

   private boolean q(World var1, b var2) {
      if (var1.L(var2).dg() != this) {
         return false;
      } else {
         for (ao var4 : ar.dAj) {
            if (var1.L(var2.x(var4)).dg() == this) {
               return true;
            }
         }

         return false;
      }
   }

   @Override
   public void a(World var1, b var2, IBlockState var3, Block var4) {
      super.a(var1, var2, var3, var4);
      d var5 = var1.K(var2);
      if (var5 instanceof m) {
         var5.aqG();
      }
   }

   @Override
   public void d(World var1, b var2, IBlockState var3) {
      d var4 = var1.K(var2);
      if (var4 instanceof ab) {
         ah.a(var1, var2, (ab)var4);
         var1.f(var2, this);
      }

      super.d(var1, var2, var3);
   }

   @Override
   public boolean a(World var1, b var2, IBlockState var3, EntityPlayer var4, ao var5, float var6, float var7, float var8) {
      if (var1.dGM) {
         return true;
      } else {
         n var9 = this.r(var1, var2);
         if (var9 != null) {
            var4.a((ab)var9);
            if (this.aWR == 0) {
               var4.a(net.minecraft.stats.n.dtR);
            } else if (this.aWR == 1) {
               var4.a(net.minecraft.stats.n.dtL);
            }
         }

         return true;
      }
   }

   public n r(World var1, b var2) {
      d var3 = var1.K(var2);
      if (!(var3 instanceof m)) {
         return null;
      } else {
         Object var4 = (m)var3;
         if (this.s(var1, var2)) {
            return null;
         } else {
            for (ao var6 : ar.dAj) {
               b var7 = var2.x(var6);
               Block var8 = var1.L(var7).dg();
               if (var8 == this) {
                  if (this.s(var1, var7)) {
                     return null;
                  }

                  d var9 = var1.K(var7);
                  if (var9 instanceof m) {
                     if (var6 != ao.dzK && var6 != ao.dzI) {
                        var4 = new ai("container.chestDouble", (n)var4, (m)var9);
                     } else {
                        var4 = new ai("container.chestDouble", (m)var9, (n)var4);
                     }
                  }
               }
            }

            return (n)var4;
         }
      }
   }

   @Override
   public d a(World var1, int var2) {
      return new m();
   }

   @Override
   public boolean yi() {
      return this.aWR == 1;
   }

   @Override
   public int a(l var1, b var2, IBlockState var3, ao var4) {
      if (!this.yi()) {
         return 0;
      } else {
         int var5 = 0;
         d var6 = var1.K(var2);
         if (var6 instanceof m) {
            var5 = ((m)var6).dvU;
         }

         return bt.F(var5, 0, 15);
      }
   }

   @Override
   public int b(l var1, b var2, IBlockState var3, ao var4) {
      return var4 == ao.dzH ? this.a(var1, var2, var3, var4) : 0;
   }

   private boolean s(World var1, b var2) {
      return this.t(var1, var2) || this.u(var1, var2);
   }

   private boolean t(World var1, b var2) {
      return var1.L(var2.arJ()).dg().xQ();
   }

   private boolean u(World var1, b var2) {
      for (Entity var4 : var1.a(
         j.class,
         new AxisAlignedBB(
            (double)var2.xf(), (double)(var2.xg() + 1), (double)var2.xj(), (double)(var2.xf() + 1), (double)(var2.xg() + 2), (double)(var2.xj() + 1)
         )
      )) {
         j var5 = (j)var4;
         if (var5.abY()) {
            return true;
         }
      }

      return false;
   }

   @Override
   public boolean yw() {
      return true;
   }

   @Override
   public int h(World var1, b var2) {
      return net.minecraft.inventory.b.c(this.r(var1, var2));
   }

   @Override
   public IBlockState aM(int var1) {
      ao var2 = ao.hy(var1);
      if (var2.atx() == ap.dzY) {
         var2 = ao.dzI;
      }

      return this.yz().a(aWQ, var2);
   }

   @Override
   public int c(IBlockState var1) {
      return var1.b(aWQ).PK();
   }

   @Override
   protected BlockState yx() {
      return new BlockState(this, aWQ);
   }
}
