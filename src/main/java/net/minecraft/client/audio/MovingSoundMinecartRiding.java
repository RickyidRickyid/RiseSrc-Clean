package net.minecraft.client.audio;

import net.minecraft.entity.item.k;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.bt;

public class MovingSoundMinecartRiding extends MovingSound {
   private final EntityPlayer blH;
   private final k blI;

   public MovingSoundMinecartRiding(EntityPlayer var1, k var2) {
      super(new ResourceLocation("minecraft:minecart.inside"));
      this.blH = var1;
      this.blI = var2;
      this.bme = ISound$AttenuationType.blB;
      this.bmc = true;
      this.bmd = 0;
   }

   @Override
   public void jR() {
      if (!this.blI.cvw && this.blH.isRiding() && this.blH.cva == this.blI) {
         float var1 = bt.aG(this.blI.uf * this.blI.uf + this.blI.uh * this.blI.uh);
         if ((double)var1 >= 0.01) {
            this.aWm = 0.0F + bt.I(var1, 0.0F, 1.0F) * 0.75F;
         } else {
            this.aWm = 0.0F;
         }
      } else {
         this.blF = true;
      }
   }
}
