package net.minecraft.client.audio;

import net.minecraft.entity.monster.r;
import net.minecraft.util.ResourceLocation;

public class GuardianSound extends MovingSound {
   private final r blA;

   public GuardianSound(r var1) {
      super(new ResourceLocation("minecraft:mob.guardian.attack"));
      this.blA = var1;
      this.bme = ISound$AttenuationType.blB;
      this.bmc = true;
      this.bmd = 0;
   }

   @Override
   public void jR() {
      if (!this.blA.cvw && this.blA.aac()) {
         this.blZ = (float)this.blA.gW;
         this.bma = (float)this.blA.gX;
         this.bmb = (float)this.blA.gY;
         float var1 = this.blA.bi(0.0F);
         this.aWm = 0.0F + 1.0F * var1 * var1;
         this.ha = 0.7F + 0.5F * var1;
      } else {
         this.blF = true;
      }
   }
}
