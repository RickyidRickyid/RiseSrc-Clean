package net.minecraft.item;

import java.util.List;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.potion.d;
import net.minecraft.world.World;

public class x extends bg {
   public x(int var1, float var2, boolean var3) {
      super(var1, var2, var3);
      this.bN(true);
   }

   @Override
   public boolean au(ItemStack var1) {
      return var1.yP() > 0;
   }

   @Override
   public c av(ItemStack var1) {
      return var1.yP() == 0 ? c.cYt : c.cYu;
   }

   @Override
   protected void d(ItemStack var1, World var2, EntityPlayer var3) {
      if (!var2.dGM) {
         var3.b(new d(net.minecraft.potion.a.dkh.dkr, 2400, 0));
      }

      if (var1.yP() > 0) {
         if (!var2.dGM) {
            var3.b(new d(net.minecraft.potion.a.djV.dkr, 600, 4));
            var3.b(new d(net.minecraft.potion.a.djW.dkr, 6000, 0));
            var3.b(new d(net.minecraft.potion.a.djX.dkr, 6000, 0));
         }
      } else {
         super.d(var1, var2, var3);
      }
   }

   @Override
   public void b(Item var1, net.minecraft.creativetab.a var2, List<ItemStack> var3) {
      var3.add(new ItemStack(var1, 1, 0));
      var3.add(new ItemStack(var1, 1, 1));
   }
}
