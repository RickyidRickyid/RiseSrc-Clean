package net.minecraft.item;

import java.lang.invoke.StringConcatFactory;
import java.util.List;
import net.minecraft.block.BlockFence;
import net.minecraft.block.BlockLiquid;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.tileentity.d;
import net.minecraft.world.World;

public class bs extends Item {
   public bs() {
      this.bN(true);
      this.d(net.minecraft.creativetab.a.csZ);
   }

   @Override
   public String at(ItemStack var1) {
      String var2 = ("" + net.minecraft.util.cr.go(this.yo() + ".name")).trim();
      String var3 = net.minecraft.entity.n.eF(var1.yP());
      if (var3 != null) {
         var2 = var2 + " " + net.minecraft.util.cr.go("entity." + var3 + ".name");
      }

      return var2;
   }

   @Override
   public int e(ItemStack var1, int var2) {
      net.minecraft.entity.o var3 = net.minecraft.entity.n.cxa.get(var1.yP());
      return var3 != null ? (var2 == 0 ? var3.cxc : var3.cxd) : 16777215;
   }

   @Override
   public boolean a(ItemStack var1, EntityPlayer var2, World var3, net.minecraft.util.b var4, net.minecraft.util.ao var5, float var6, float var7, float var8) {
      if (var3.dGM) {
         return true;
      } else if (!var2.a(var4.x(var5), var5, var1)) {
         return false;
      } else {
         IBlockState var9 = var3.L(var4);
         if (var9.dg() == Blocks.cPu) {
            d var10 = var3.K(var4);
            if (var10 instanceof net.minecraft.tileentity.ab) {
               net.minecraft.tileentity.b var11 = ((net.minecraft.tileentity.ab)var10).aru();
               var11.fY(net.minecraft.entity.n.eF(var1.yP()));
               var10.Mi();
               var3.P(var4);
               if (!var2.cLJ.cNc) {
                  var1.dap--;
               }

               return true;
            }
         }

         var4 = var4.x(var5);
         double var14 = 0.0;
         if (var5 == net.minecraft.util.ao.dzH && var9 instanceof BlockFence) {
            var14 = 0.5;
         }

         Entity var12 = a(var3, var1.yP(), (double)var4.xf() + 0.5, (double)var4.xg() + var14, (double)var4.xj() + 0.5);
         if (var12 != null) {
            if (var12 instanceof EntityLivingBase && var1.aeZ()) {
               var12.ef(var1.getDisplayName());
            }

            if (!var2.cLJ.cNc) {
               var1.dap--;
            }
         }

         return true;
      }
   }

   @Override
   public ItemStack a(ItemStack var1, World var2, EntityPlayer var3) {
      if (var2.dGM) {
         return var1;
      } else {
         net.minecraft.util.ce var4 = this.a(var2, var3, true);
         if (var4 == null) {
            return var1;
         } else {
            if (var4.dCK == net.minecraft.util.cf.dCO) {
               net.minecraft.util.b var5 = var4.dh();
               if (!var2.a(var3, var5)) {
                  return var1;
               }

               if (!var3.a(var5, var4.dCL, var1)) {
                  return var1;
               }

               if (var2.L(var5).dg() instanceof BlockLiquid) {
                  Entity var6 = a(var2, var1.yP(), (double)var5.xf() + 0.5, (double)var5.xg() + 0.5, (double)var5.xj() + 0.5);
                  if (var6 != null) {
                     if (var6 instanceof EntityLivingBase && var1.aeZ()) {
                        var6.ef(var1.getDisplayName());
                     }

                     if (!var3.cLJ.cNc) {
                        var1.dap--;
                     }

                     var3.a(net.minecraft.stats.n.dtU[Item.p(this)]);
                  }
               }
            }

            return var1;
         }
      }
   }

   public static Entity a(World var0, int var1, double var2, double var4, double var6) {
      if (!net.minecraft.entity.n.cxa.containsKey(var1)) {
         return null;
      } else {
         Entity var8 = null;

         for (int var9 = 0; var9 < 1; var9++) {
            var8 = net.minecraft.entity.n.a(var1, var0);
            if (var8 instanceof EntityLivingBase) {
               net.minecraft.entity.p var10 = (net.minecraft.entity.p)var8;
               var8.b(var2, var4, var6, net.minecraft.util.bt.bN(var0.dGA.nextFloat() * 360.0F), 0.0F);
               var10.pp = var10.pn;
               var10.cxY = var10.pn;
               var10.a(var0.bg(new net.minecraft.util.b(var10)), null);
               var0.H(var8);
               var10.VL();
            }
         }

         return var8;
      }
   }

   @Override
   public void b(Item var1, net.minecraft.creativetab.a var2, List<ItemStack> var3) {
      for (net.minecraft.entity.o var5 : net.minecraft.entity.n.cxa.values()) {
         var3.add(new ItemStack(var1, 1, var5.cxb));
      }
   }
}
