package net.minecraft.world;

class af extends net.minecraft.world.border.c {
   af(ae var1) {
   }

   @Override
   public double getCenterX() {
      return super.getCenterX() / 8.0;
   }

   @Override
   public double getCenterZ() {
      return super.getCenterZ() / 8.0;
   }
}
