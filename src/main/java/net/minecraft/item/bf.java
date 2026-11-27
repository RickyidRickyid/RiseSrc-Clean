package net.minecraft.item;

import net.minecraft.block.material.Material;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;

public class bf extends Item {
   public bf() {
      this.cYD = 1;
      this.fW(64);
      this.d(net.minecraft.creativetab.a.ctc);
   }

   @Override
   public boolean a(ItemStack var1, EntityPlayer var2, World var3, net.minecraft.util.b var4, net.minecraft.util.ao var5, float var6, float var7, float var8) {
      var4 = var4.x(var5);
      if (!var2.a(var4, var5, var1)) {
         return false;
      } else {
         if (var3.L(var4).dg().xO() == Material.bhM) {
            var3.a((double)var4.xf() + 0.5, (double)var4.xg() + 0.5, (double)var4.xj() + 0.5, "fire.ignite", 1.0F, cYC.nextFloat() * 0.4F + 0.8F);
            var3.d(var4, Blocks.cPt.yz());
         }

         var1.b(1, var2);
         return true;
      }
   }
}
