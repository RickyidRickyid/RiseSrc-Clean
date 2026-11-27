package net.minecraft.entity.monster;

import net.minecraft.entity.player.EntityPlayer;

class ad extends net.minecraft.entity.ai.ag<EntityPlayer> {
   public ad(ab var1) {
      super(var1, EntityPlayer.class, true);
   }

   @Override
   public boolean Xo() {
      return ((ab)this.cCS).aar() && super.Xo();
   }
}
