package net.minecraft.util;

public class ca {
   private float dCC;
   private float dCD;
   private float dCE;

   public float z(float var1, float var2) {
      this.dCC += var1;
      var1 = (this.dCC - this.dCD) * var2;
      this.dCE = this.dCE + (var1 - this.dCE) * 0.5F;
      if (var1 > 0.0F && var1 > this.dCE || var1 < 0.0F && var1 < this.dCE) {
         var1 = this.dCE;
      }

      this.dCD += var1;
      return var1;
   }

   public void aX() {
      this.dCC = 0.0F;
      this.dCD = 0.0F;
      this.dCE = 0.0F;
   }
}
