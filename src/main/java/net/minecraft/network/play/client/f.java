package net.minecraft.network.play.client;

import net.minecraft.network.ak;

public class f extends e {
   public f() {
      this.den = true;
   }

   public f(double var1, double var3, double var5, boolean var7) {
      this.x = var1;
      this.y = var3;
      this.z = var5;
      this.aO = var7;
      this.den = true;
   }

   @Override
   public void a(ak var1) {
      this.x = var1.readDouble();
      this.y = var1.readDouble();
      this.z = var1.readDouble();
      super.a(var1);
   }

   @Override
   public void b(ak var1) {
      var1.writeDouble(this.x);
      var1.writeDouble(this.y);
      var1.writeDouble(this.z);
      super.b(var1);
   }
}
