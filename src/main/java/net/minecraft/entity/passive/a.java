package net.minecraft.entity.passive;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;

public abstract class a extends net.minecraft.entity.p implements ak {
   public a(World var1) {
      super(var1);
   }

   @Override
   public boolean Wb() {
      return false;
   }

   @Override
   protected boolean q(EntityPlayer var1) {
      return false;
   }
}
