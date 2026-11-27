package net.minecraft.network.play.client;

import net.minecraft.network.ak;

public class g extends e {
   public g() {
      this.nU = true;
   }

   public g(float var1, float var2, boolean var3) {
      this.gZ = var1;
      this.ha = var2;
      this.aO = var3;
      this.nU = true;
   }

   @Override
   public void a(ak var1) {
      this.gZ = var1.readFloat();
      this.ha = var1.readFloat();
      super.a(var1);
   }

   @Override
   public void b(ak var1) {
      var1.writeFloat(this.gZ);
      var1.writeFloat(this.ha);
      super.b(var1);
   }
}
