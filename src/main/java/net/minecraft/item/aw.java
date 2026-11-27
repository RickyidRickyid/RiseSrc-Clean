package net.minecraft.item;

import net.minecraft.block.BlockEndPortalFrame;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.d;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;

public class aw extends Item {
   public aw() {
      this.d(net.minecraft.creativetab.a.csZ);
   }

   @Override
   public boolean a(ItemStack var1, EntityPlayer var2, World var3, net.minecraft.util.b var4, net.minecraft.util.ao var5, float var6, float var7, float var8) {
      IBlockState var9 = var3.L(var4);
      if (!var2.a(var4.x(var5), var5, var1) || var9.dg() != Blocks.cQY || var9.b(BlockEndPortalFrame.aXT)) {
         return false;
      } else if (var3.dGM) {
         return true;
      } else {
         var3.a(var4, var9.a(BlockEndPortalFrame.aXT, true), 2);
         var3.f(var4, Blocks.cQY);
         var1.dap--;

         for (int var10 = 0; var10 < 16; var10++) {
            double var11 = (double)((float)var4.xf() + (5.0F + cYC.nextFloat() * 6.0F) / 16.0F);
            double var13 = (double)((float)var4.xg() + 0.8125F);
            double var15 = (double)((float)var4.xj() + (5.0F + cYC.nextFloat() * 6.0F) / 16.0F);
            double var17 = 0.0;
            double var19 = 0.0;
            double var21 = 0.0;
            var3.a(net.minecraft.util.as.dAx, var11, var13, var15, 0.0, 0.0, 0.0);
         }

         net.minecraft.util.ao var23 = var9.b(BlockEndPortalFrame.aXS);
         int var24 = 0;
         int var12 = 0;
         boolean var25 = false;
         boolean var14 = true;
         net.minecraft.util.ao var26 = var23.atp();

         for (int var16 = -2; var16 <= 2; var16++) {
            net.minecraft.util.b var30 = var4.d(var26, var16);
            IBlockState var18 = var3.L(var30);
            if (var18.dg() == Blocks.cQY) {
               if (!var18.b(BlockEndPortalFrame.aXT)) {
                  var14 = false;
                  break;
               }

               var12 = var16;
               if (!var25) {
                  var24 = var16;
                  var25 = true;
               }
            }
         }

         if (var14 && var12 == var24 + 2) {
            net.minecraft.util.b var27 = var4.d(var23, 4);

            for (int var31 = var24; var31 <= var12; var31++) {
               net.minecraft.util.b var34 = var27.d(var26, var31);
               IBlockState var37 = var3.L(var34);
               if (var37.dg() != Blocks.cQY || !var37.b(BlockEndPortalFrame.aXT)) {
                  var14 = false;
                  break;
               }
            }

            for (int var32 = var24 - 1; var32 <= var12 + 1; var32 += 4) {
               var27 = var4.d(var26, var32);

               for (int var35 = 1; var35 <= 3; var35++) {
                  net.minecraft.util.b var38 = var27.d(var23, var35);
                  IBlockState var20 = var3.L(var38);
                  if (var20.dg() != Blocks.cQY || !var20.b(BlockEndPortalFrame.aXT)) {
                     var14 = false;
                     break;
                  }
               }
            }

            if (var14) {
               for (int var33 = var24; var33 <= var12; var33++) {
                  var27 = var4.d(var26, var33);

                  for (int var36 = 1; var36 <= 3; var36++) {
                     net.minecraft.util.b var39 = var27.d(var23, var36);
                     var3.a(var39, Blocks.cQX.yz(), 2);
                  }
               }
            }
         }

         return true;
      }
   }

   @Override
   public ItemStack a(ItemStack var1, World var2, EntityPlayer var3) {
      net.minecraft.util.ce var4 = this.a(var2, var3, false);
      if (var4 != null && var4.dCK == net.minecraft.util.cf.dCO && var2.L(var4.dh()).dg() == Blocks.cQY) {
         return var1;
      } else {
         if (!var2.dGM) {
            net.minecraft.util.b var5 = var2.b("Stronghold", new net.minecraft.util.b(var3));
            if (var5 != null) {
               d var6 = new d(var2, var3.gW, var3.gX, var3.gY);
               var6.ai(var5);
               var2.H(var6);
               var2.a((Entity)var3, "random.bow", 0.5F, 0.4F / (cYC.nextFloat() * 0.4F + 0.8F));
               var2.b(null, 1002, new net.minecraft.util.b(var3), 0);
               if (!var3.cLJ.cNc) {
                  var1.dap--;
               }

               var3.a(net.minecraft.stats.n.dtU[Item.p(this)]);
            }
         }

         return var1;
      }
   }
}
