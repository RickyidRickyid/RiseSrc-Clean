package net.minecraft.block;

import net.minecraft.util.bg;

public enum BlockTrapDoor$DoorHalf implements bg {
   bgj("top"),
   bgk("bottom");

   private final String bgl;

   private BlockTrapDoor$DoorHalf(String var3) {
      this.bgl = var3;
   }

   @Override
   public String toString() {
      return this.bgl;
   }

   @Override
   public String getName() {
      return this.bgl;
   }
}
