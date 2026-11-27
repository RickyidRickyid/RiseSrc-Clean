package net.minecraft.entity.monster;

import com.google.common.base.Predicate;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;

class v implements Predicate<EntityLivingBase> {
   private final r cHV;

   public v(r var1) {
      this.cHV = var1;
   }

   public boolean W(EntityLivingBase var1) {
      return (var1 instanceof EntityPlayer || var1 instanceof net.minecraft.entity.passive.w) && var1.U(this.cHV) > 9.0;
   }
}
