package net.minecraft.network.play.client;

import net.minecraft.network.Packet;
import net.minecraft.network.ak;

public class q implements Packet<net.minecraft.network.play.b> {
   private int cWb;

   public q() {
   }

   public q(int var1) {
      this.cWb = var1;
   }

   public void a(net.minecraft.network.play.b var1) {
      var1.a(this);
   }

   @Override
   public void a(ak var1) {
      this.cWb = var1.readByte();
   }

   @Override
   public void b(ak var1) {
      var1.writeByte(this.cWb);
   }
}
