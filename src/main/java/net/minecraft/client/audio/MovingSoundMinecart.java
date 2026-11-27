package net.minecraft.client.audio;

import net.minecraft.entity.item.k;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.bt;

public class MovingSoundMinecart extends MovingSound {
   private final k blG;
   private float cY = 0.0F;

   public MovingSoundMinecart(k var1) {
      super(new ResourceLocation("minecraft:minecart.base"));
      this.blG = var1;
      this.bmc = true;
      this.bmd = 0;
   }

   @Override
   public void jR() {
      if (this.blG.cvw) {
         this.blF = true;
      } else {
         this.blZ = (float)this.blG.gW;
         this.bma = (float)this.blG.gX;
         this.bmb = (float)this.blG.gY;
         float var1 = bt.aG(this.blG.uf * this.blG.uf + this.blG.uh * this.blG.uh);
         if ((double)var1 >= 0.01) {
            this.cY = bt.I(this.cY + 0.0025F, 0.0F, 1.0F);
            this.aWm = 0.0F + bt.I(var1, 0.0F, 0.5F) * 0.7F;
         } else {
            this.cY = 0.0F;
            this.aWm = 0.0F;
         }
      }
   }
}
