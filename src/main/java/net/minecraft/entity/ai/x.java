package net.minecraft.entity.ai;

import net.minecraft.entity.player.EntityPlayer;

public class x extends be {
   private final net.minecraft.entity.passive.z cBD;

   public x(net.minecraft.entity.passive.z var1) {
      super(var1, EntityPlayer.class, 8.0F);
      this.cBD = var1;
   }

   @Override
   public boolean Xo() {
      if (this.cBD.acf()) {
         this.cDB = this.cBD.Xn();
         return true;
      } else {
         return false;
      }
   }
}
