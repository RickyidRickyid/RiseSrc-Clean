package net.minecraft.item;

import java.util.List;
import java.util.Random;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.world.World;

public class ab extends Item {
   public ab() {
      this.d(net.minecraft.creativetab.a.csW);
   }

   @Override
   public boolean a(ItemStack var1, EntityPlayer var2, World var3, net.minecraft.util.b var4, net.minecraft.util.ao var5, float var6, float var7, float var8) {
      if (var5 == net.minecraft.util.ao.dzG) {
         return false;
      } else {
         boolean var9 = var3.L(var4).dg().a(var3, var4);
         net.minecraft.util.b var10 = var9 ? var4 : var4.x(var5);
         if (!var2.a(var10, var5, var1)) {
            return false;
         } else {
            net.minecraft.util.b var11 = var10.arJ();
            boolean var12 = !var3.aG(var10) && !var3.L(var10).dg().a(var3, var10);
            var12 |= !var3.aG(var11) && !var3.L(var11).dg().a(var3, var11);
            if (var12) {
               return false;
            } else {
               double var13 = (double)var10.xf();
               double var15 = (double)var10.xg();
               double var17 = (double)var10.xj();
               List var19 = var3.b(null, AxisAlignedBB.h(var13, var15, var17, var13 + 1.0, var15 + 2.0, var17 + 1.0));
               if (var19.size() > 0) {
                  return false;
               } else {
                  if (!var3.dGM) {
                     var3.aL(var10);
                     var3.aL(var11);
                     net.minecraft.entity.item.a var20 = new net.minecraft.entity.item.a(var3, var13 + 0.5, var15, var17 + 0.5);
                     float var21 = (float)net.minecraft.util.bt.bL((net.minecraft.util.bt.bN(var2.pn - 180.0F) + 22.5F) / 45.0F) * 45.0F;
                     var20.b(var13 + 0.5, var15, var17 + 0.5, var21, 0.0F);
                     this.a(var20, var3.dGA);
                     net.minecraft.nbt.n var22 = var1.aeW();
                     if (var22 != null && var22.C("EntityTag", 10)) {
                        net.minecraft.nbt.n var23 = new net.minecraft.nbt.n();
                        var20.k(var23);
                        var23.w(var22.eQ("EntityTag"));
                        var20.a(var23);
                     }

                     var3.H(var20);
                  }

                  var1.dap--;
                  return true;
               }
            }
         }
      }
   }

   private void a(net.minecraft.entity.item.a var1, Random var2) {
      net.minecraft.util.cn var3 = var1.YG();
      float var4 = var2.nextFloat() * 5.0F;
      float var5 = var2.nextFloat() * 20.0F - 10.0F;
      net.minecraft.util.cn var6 = new net.minecraft.util.cn(var3.getX() + var4, var3.getY() + var5, var3.getZ());
      var1.a(var6);
      var3 = var1.YH();
      var4 = var2.nextFloat() * 10.0F - 5.0F;
      var6 = new net.minecraft.util.cn(var3.getX(), var3.getY() + var4, var3.getZ());
      var1.b(var6);
   }
}
