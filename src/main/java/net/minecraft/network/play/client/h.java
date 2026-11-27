package net.minecraft.network.play.client;

import net.minecraft.network.ak;

public class h extends e {
   public h() {
      this.den = true;
      this.nU = true;
   }

   public h(double var1, double var3, double var5, float var7, float var8, boolean var9) {
      this.x = var1;
      this.y = var3;
      this.z = var5;
      this.gZ = var7;
      this.ha = var8;
      this.aO = var9;
      this.nU = true;
      this.den = true;
   }

   @Override
   public void a(ak var1) {
      this.x = var1.readDouble();
      this.y = var1.readDouble();
      this.z = var1.readDouble();
      this.gZ = var1.readFloat();
      this.ha = var1.readFloat();
      super.a(var1);
   }

   @Override
   public void b(ak var1) {
      var1.writeDouble(this.x);
      var1.writeDouble(this.y);
      var1.writeDouble(this.z);
      var1.writeFloat(this.gZ);
      var1.writeFloat(this.ha);
      super.b(var1);
   }
}
