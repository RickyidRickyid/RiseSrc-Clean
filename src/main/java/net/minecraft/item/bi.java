package net.minecraft.item;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;

public class bi extends Item {
   private final Class<? extends net.minecraft.entity.l> cZQ;

   public bi(Class<? extends net.minecraft.entity.l> var1) {
      this.cZQ = var1;
      this.d(net.minecraft.creativetab.a.csW);
   }

   @Override
   public boolean a(ItemStack var1, EntityPlayer var2, World var3, net.minecraft.util.b var4, net.minecraft.util.ao var5, float var6, float var7, float var8) {
      if (var5 == net.minecraft.util.ao.dzG) {
         return false;
      } else if (var5 == net.minecraft.util.ao.dzH) {
         return false;
      } else {
         net.minecraft.util.b var9 = var4.x(var5);
         if (!var2.a(var9, var5, var1)) {
            return false;
         } else {
            net.minecraft.entity.l var10 = this.j(var3, var9, var5);
            if (var10 != null && var10.Vw()) {
               if (!var3.dGM) {
                  var3.H(var10);
               }

               var1.dap--;
            }

            return true;
         }
      }
   }

   private net.minecraft.entity.l j(World var1, net.minecraft.util.b var2, net.minecraft.util.ao var3) {
      return (net.minecraft.entity.l)(this.cZQ == net.minecraft.entity.item.t.class
         ? new net.minecraft.entity.item.t(var1, var2, var3)
         : (this.cZQ == net.minecraft.entity.item.j.class ? new net.minecraft.entity.item.j(var1, var2, var3) : null));
   }
}
