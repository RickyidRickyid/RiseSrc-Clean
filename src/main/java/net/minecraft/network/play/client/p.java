package net.minecraft.network.play.client;

import net.minecraft.network.Packet;
import net.minecraft.network.ak;

public class p implements Packet<net.minecraft.network.play.b> {
   private float deN;
   private float deO;
   private boolean deP;
   private boolean bg;

   public p() {
   }

   public p(float var1, float var2, boolean var3, boolean var4) {
      this.deN = var1;
      this.deO = var2;
      this.deP = var3;
      this.bg = var4;
   }

   @Override
   public void a(ak var1) {
      this.deN = var1.readFloat();
      this.deO = var1.readFloat();
      byte var2 = var1.readByte();
      this.deP = (var2 & 1) > 0;
      this.bg = (var2 & 2) > 0;
   }

   @Override
   public void b(ak var1) {
      var1.writeFloat(this.deN);
      var1.writeFloat(this.deO);
      byte var2 = 0;
      if (this.deP) {
         var2 = (byte)(var2 | 1);
      }

      if (this.bg) {
         var2 = (byte)(var2 | 2);
      }

      var1.writeByte(var2);
   }

   public void a(net.minecraft.network.play.b var1) {
      var1.a(this);
   }

   public float getStrafeSpeed() {
      return this.deN;
   }

   public float getForwardSpeed() {
      return this.deO;
   }

   public boolean isJumping() {
      return this.deP;
   }

   public boolean isSneaking() {
      return this.bg;
   }
}
