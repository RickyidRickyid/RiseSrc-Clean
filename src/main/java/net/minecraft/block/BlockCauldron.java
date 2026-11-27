package net.minecraft.block;

import java.util.List;
import java.util.Random;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyInteger;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.i;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.e;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.aa;
import net.minecraft.item.ad;
import net.minecraft.item.y;
import net.minecraft.stats.n;
import net.minecraft.tileentity.h;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.ao;
import net.minecraft.util.b;
import net.minecraft.util.bt;
import net.minecraft.world.World;

public class BlockCauldron extends Block {
   public static final PropertyInteger aWP = PropertyInteger.e("level", 0, 3);

   public BlockCauldron() {
      super(Material.bhR, MapColor.bhl);
      this.h(this.aWe.AE().a(aWP, 0));
   }

   @Override
   public void a(World var1, b var2, IBlockState var3, AxisAlignedBB var4, List<AxisAlignedBB> var5, Entity var6) {
      this.a(0.0F, 0.0F, 0.0F, 1.0F, 0.3125F, 1.0F);
      super.a(var1, var2, var3, var4, var5, var6);
      float var7 = 0.125F;
      this.a(0.0F, 0.0F, 0.0F, 0.125F, 1.0F, 1.0F);
      super.a(var1, var2, var3, var4, var5, var6);
      this.a(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 0.125F);
      super.a(var1, var2, var3, var4, var5, var6);
      this.a(0.875F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F);
      super.a(var1, var2, var3, var4, var5, var6);
      this.a(0.0F, 0.0F, 0.875F, 1.0F, 1.0F, 1.0F);
      super.a(var1, var2, var3, var4, var5, var6);
      this.yj();
   }

   @Override
   public void yj() {
      this.a(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F);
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
   public void a(World var1, b var2, IBlockState var3, Entity var4) {
      int var5 = var3.b(aWP);
      float var6 = (float)var2.xg() + (6.0F + (float)(3 * var5)) / 16.0F;
      if (!var1.dGM && var4.isBurning() && var5 > 0 && var4.Ve().dwY <= (double)var6) {
         var4.Uj();
         this.c(var1, var2, var3, var5 - 1);
      }
   }

   @Override
   public boolean a(World var1, b var2, IBlockState var3, EntityPlayer var4, ao var5, float var6, float var7, float var8) {
      if (var1.dGM) {
         return true;
      } else {
         ItemStack var9 = var4.cLn.adq();
         if (var9 == null) {
            return true;
         } else {
            int var10 = var3.b(aWP);
            Item var11 = var9.bP();
            if (var11 == Items.cTR) {
               if (var10 < 3) {
                  if (!var4.cLJ.cNc) {
                     var4.cLn.g(var4.cLn.cMU, new ItemStack(Items.cTQ));
                  }

                  var4.a(n.dtz);
                  this.c(var1, var2, var3, 3);
               }

               return true;
            } else if (var11 == Items.cUU) {
               if (var10 > 0) {
                  if (!var4.cLJ.cNc) {
                     ItemStack var14 = new ItemStack(Items.cUT, 1, 0);
                     if (!var4.cLn.ah(var14)) {
                        var1.H(new i(var1, (double)var2.xf() + 0.5, (double)var2.xg() + 1.5, (double)var2.xj() + 0.5, var14));
                     } else if (var4 instanceof e) {
                        ((e)var4).d(var4.cLp);
                     }

                     var4.a(n.dtA);
                     var9.dap--;
                     if (var9.dap <= 0) {
                        var4.cLn.g(var4.cLn.cMU, null);
                     }
                  }

                  this.c(var1, var2, var3, var10 - 1);
               }

               return true;
            } else {
               if (var10 > 0 && var11 instanceof y var12 && var12.aez() == aa.cZb && var12.ay(var9)) {
                  var12.aA(var9);
                  this.c(var1, var2, var3, var10 - 1);
                  var4.a(n.dtB);
                  return true;
               }

               if (var10 > 0 && var11 instanceof ad && h.aS(var9) > 0) {
                  ItemStack var13 = var9.aeS();
                  var13.dap = 1;
                  h.aT(var13);
                  if (var9.dap <= 1 && !var4.cLJ.cNc) {
                     var4.cLn.g(var4.cLn.cMU, var13);
                  } else {
                     if (!var4.cLn.ah(var13)) {
                        var1.H(new i(var1, (double)var2.xf() + 0.5, (double)var2.xg() + 1.5, (double)var2.xj() + 0.5, var13));
                     } else if (var4 instanceof e) {
                        ((e)var4).d(var4.cLp);
                     }

                     var4.a(n.dtC);
                     if (!var4.cLJ.cNc) {
                        var9.dap--;
                     }
                  }

                  if (!var4.cLJ.cNc) {
                     this.c(var1, var2, var3, var10 - 1);
                  }

                  return true;
               } else {
                  return false;
               }
            }
         }
      }
   }

   public void c(World var1, b var2, IBlockState var3, int var4) {
      var1.a(var2, var3.a(aWP, bt.F(var4, 0, 3)), 2);
      var1.f(var2, this);
   }

   @Override
   public void g(World var1, b var2) {
      if (var1.dGA.nextInt(20) == 1) {
         IBlockState var3 = var1.L(var2);
         if (var3.b(aWP) < 3) {
            var1.a(var2, var3.c(aWP), 2);
         }
      }
   }

   @Override
   public Item a(IBlockState var1, Random var2, int var3) {
      return Items.cVa;
   }

   @Override
   public Item e(World var1, b var2) {
      return Items.cVa;
   }

   @Override
   public boolean yw() {
      return true;
   }

   @Override
   public int h(World var1, b var2) {
      return var1.L(var2).b(aWP);
   }

   @Override
   public IBlockState aM(int var1) {
      return this.yz().a(aWP, var1);
   }

   @Override
   public int c(IBlockState var1) {
      return var1.b(aWP);
   }

   @Override
   protected BlockState yx() {
      return new BlockState(this, aWP);
   }
}
