package net.minecraft.item;

import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.block.BlockPlanks;
import net.minecraft.block.BlockPlanks$EnumType;
import net.minecraft.block.IGrowable;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;

public class ar extends Item {
   public static final int[] cZs = new int[]{
      1973019, 11743532, 3887386, 5320730, 2437522, 8073150, 2651799, 11250603, 4408131, 14188952, 4312372, 14602026, 6719955, 12801229, 15435844, 15790320
   };

   public ar() {
      this.bN(true);
      this.fW(0);
      this.d(net.minecraft.creativetab.a.ctf);
   }

   @Override
   public String ao(ItemStack var1) {
      int var2 = var1.yP();
      return super.yo() + "." + b.fR(var2).yo();
   }

   @Override
   public boolean a(ItemStack var1, EntityPlayer var2, World var3, net.minecraft.util.b var4, net.minecraft.util.ao var5, float var6, float var7, float var8) {
      if (!var2.a(var4.x(var5), var5, var1)) {
         return false;
      } else {
         b var9 = b.fR(var1.yP());
         if (var9 == b.cXS) {
            if (a(var1, var3, var4)) {
               if (!var3.dGM) {
                  var3.e(2005, var4, 0);
               }

               return true;
            }
         } else if (var9 == b.cYe) {
            IBlockState var10 = var3.L(var4);
            Block var11 = var10.dg();
            if (var11 == Blocks.cOJ && var10.b(BlockPlanks.bbg) == BlockPlanks$EnumType.bbk) {
               if (var5 == net.minecraft.util.ao.dzG) {
                  return false;
               }

               if (var5 == net.minecraft.util.ao.dzH) {
                  return false;
               }

               var4 = var4.x(var5);
               if (var3.aG(var4)) {
                  IBlockState var12 = Blocks.cRf.a(var3, var4, var5, var6, var7, var8, 0, var2);
                  var3.a(var4, var12, 2);
                  if (!var2.cLJ.cNc) {
                     var1.dap--;
                  }
               }

               return true;
            }
         }

         return false;
      }
   }

   public static boolean a(ItemStack var0, World var1, net.minecraft.util.b var2) {
      IBlockState var3 = var1.L(var2);
      if (var3.dg() instanceof IGrowable) {
         IGrowable var4 = (IGrowable)var3.dg();
         if (var4.a(var1, var2, var3, var1.dGM)) {
            if (!var1.dGM) {
               if (var4.a(var1, var1.dGA, var2, var3)) {
                  var4.b(var1, var1.dGA, var2, var3);
               }

               var0.dap--;
            }

            return true;
         }
      }

      return false;
   }

   public static void e(World var0, net.minecraft.util.b var1, int var2) {
      if (var2 == 0) {
         var2 = 15;
      }

      Block var3 = var0.L(var1).dg();
      if (var3.xO() != Material.bhM) {
         var3.c((net.minecraft.world.l)var0, var1);

         for (int var4 = 0; var4 < var2; var4++) {
            double var5 = cYC.nextGaussian() * 0.02;
            double var7 = cYC.nextGaussian() * 0.02;
            double var9 = cYC.nextGaussian() * 0.02;
            var0.a(
               net.minecraft.util.as.dAH,
               (double)((float)var1.xf() + cYC.nextFloat()),
               (double)var1.xg() + (double)cYC.nextFloat() * var3.ye(),
               (double)((float)var1.xj() + cYC.nextFloat()),
               var5,
               var7,
               var9
            );
         }
      }
   }

   @Override
   public boolean a(ItemStack var1, EntityPlayer var2, EntityLivingBase var3) {
      if (var3 instanceof net.minecraft.entity.passive.u var4) {
         b var5 = b.fR(var1.yP());
         if (!var4.abV() && var4.abU() != var5) {
            var4.b(var5);
            var1.dap--;
         }

         return true;
      } else {
         return false;
      }
   }

   @Override
   public void b(Item var1, net.minecraft.creativetab.a var2, List<ItemStack> var3) {
      for (int var4 = 0; var4 < 16; var4++) {
         var3.add(new ItemStack(var1, 1, var4));
      }
   }
}
