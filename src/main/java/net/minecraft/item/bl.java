package net.minecraft.item;

import net.minecraft.block.Block;
import net.minecraft.block.BlockFence;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.world.World;

public class bl extends Item {
   public bl() {
      this.d(net.minecraft.creativetab.a.ctc);
   }

   @Override
   public boolean a(ItemStack var1, EntityPlayer var2, World var3, net.minecraft.util.b var4, net.minecraft.util.ao var5, float var6, float var7, float var8) {
      Block var9 = var3.L(var4).dg();
      if (var9 instanceof BlockFence) {
         if (var3.dGM) {
            return true;
         } else {
            b(var2, var3, var4);
            return true;
         }
      } else {
         return false;
      }
   }

   public static boolean b(EntityPlayer var0, World var1, net.minecraft.util.b var2) {
      net.minecraft.entity.m var3 = net.minecraft.entity.m.aa(var1, var2);
      boolean var4 = false;
      double var5 = 7.0;
      int var7 = var2.xf();
      int var8 = var2.xg();
      int var9 = var2.xj();

      for (net.minecraft.entity.p var11 : var1.a(
         net.minecraft.entity.p.class,
         new AxisAlignedBB((double)var7 - 7.0, (double)var8 - 7.0, (double)var9 - 7.0, (double)var7 + 7.0, (double)var8 + 7.0, (double)var9 + 7.0)
      )) {
         if (var11.Wc() && var11.Wd() == var0) {
            if (var3 == null) {
               var3 = net.minecraft.entity.m.Z(var1, var2);
            }

            var11.a(var3, true);
            var4 = true;
         }
      }

      return var4;
   }
}
