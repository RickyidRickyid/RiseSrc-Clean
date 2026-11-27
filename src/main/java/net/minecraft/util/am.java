package net.minecraft.util;

import com.google.common.base.Predicate;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.item.a;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;

public class am implements Predicate<Entity> {
   private final ItemStack dza;

   public am(ItemStack var1) {
      this.dza = var1;
   }

   public boolean C(Entity var1) {
      if (!var1.UE()) {
         return false;
      } else {
         return !(var1 instanceof EntityLivingBase var2)
            ? false
            : var2.eG(net.minecraft.entity.p.W(this.dza)) == null
               && (var2 instanceof net.minecraft.entity.p ? ((net.minecraft.entity.p)var2).VZ() : var2 instanceof a || var2 instanceof EntityPlayer);
      }
   }
}
