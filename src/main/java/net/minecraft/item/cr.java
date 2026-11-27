package net.minecraft.item;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;

public class cr extends Item {
   public cr() {
      this.fU(1);
   }

   @Override
   public ItemStack a(ItemStack var1, World var2, EntityPlayer var3) {
      var3.G(var1);
      var3.a(net.minecraft.stats.n.dtU[Item.p(this)]);
      return var1;
   }

   public static boolean v(net.minecraft.nbt.n var0) {
      if (var0 == null) {
         return false;
      } else if (!var0.C("pages", 9)) {
         return false;
      } else {
         net.minecraft.nbt.v var1 = var0.D("pages", 8);

         for (int var2 = 0; var2 < var1.afE(); var2++) {
            String var3 = var1.gm(var2);
            if (var3 == null) {
               return false;
            }

            if (var3.length() > 32767) {
               return false;
            }
         }

         return true;
      }
   }
}
