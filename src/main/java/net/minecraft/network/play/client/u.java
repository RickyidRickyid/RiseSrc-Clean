package net.minecraft.network.play.client;

import net.minecraft.network.Packet;
import net.minecraft.network.ak;

public class u implements Packet<net.minecraft.network.play.b> {
   private int cWb;
   private int deV;

   public u() {
   }

   public u(int var1, int var2) {
      this.cWb = var1;
      this.deV = var2;
   }

   public void a(net.minecraft.network.play.b var1) {
      var1.a(this);
   }

   @Override
   public void a(ak var1) {
      this.cWb = var1.readByte();
      this.deV = var1.readByte();
   }

   @Override
   public void b(ak var1) {
      var1.writeByte(this.cWb);
      var1.writeByte(this.deV);
   }

   public int getWindowId() {
      return this.cWb;
   }

   public int getButton() {
      return this.deV;
   }
}
