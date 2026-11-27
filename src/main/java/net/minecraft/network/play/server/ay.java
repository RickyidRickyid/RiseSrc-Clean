package net.minecraft.network.play.server;

import net.minecraft.network.Packet;

public class ay implements Packet<net.minecraft.network.play.a> {
   private int cWb;

   public ay() {
   }

   public ay(int var1) {
      this.cWb = var1;
   }

   public void a(net.minecraft.network.play.a var1) {
      var1.a(this);
   }

   @Override
   public void a(net.minecraft.network.ak var1) {
      this.cWb = var1.readUnsignedByte();
   }

   @Override
   public void b(net.minecraft.network.ak var1) {
      var1.writeByte(this.cWb);
   }
}
