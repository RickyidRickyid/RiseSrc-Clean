package net.minecraft.item;

import com.google.common.base.Predicates;
import java.util.List;
import net.minecraft.block.BlockDispenser;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.AxisAlignedBB;

class z extends net.minecraft.dispenser.a {
   @Override
   protected ItemStack b(net.minecraft.dispenser.e var1, ItemStack var2) {
      net.minecraft.util.b var3 = var1.dh().x(BlockDispenser.aQ(var1.zS()));
      int var4 = var3.xf();
      int var5 = var3.xg();
      int var6 = var3.xj();
      AxisAlignedBB var7 = new AxisAlignedBB((double)var4, (double)var5, (double)var6, (double)(var4 + 1), (double)(var5 + 1), (double)(var6 + 1));
      List var8 = var1.df().a(EntityLivingBase.class, var7, Predicates.and(net.minecraft.util.ah.dyZ, new net.minecraft.util.am(var2)));
      if (var8.size() > 0) {
         EntityLivingBase var9 = (EntityLivingBase)var8.get(0);
         int var10 = var9 instanceof EntityPlayer ? 1 : 0;
         int var11 = net.minecraft.entity.p.W(var2);
         ItemStack var12 = var2.aeS();
         var12.dap = 1;
         var9.c(var11 - var10, var12);
         if (var9 instanceof net.minecraft.entity.p) {
            ((net.minecraft.entity.p)var9).f(var11, 2.0F);
         }

         var2.dap--;
         return var2;
      } else {
         return super.b(var1, var2);
      }
   }
}
