package net.minecraft.network.play.server;

import net.minecraft.network.Packet;

public class k implements Packet<net.minecraft.network.play.a> {
   private int dfK;

   public k() {
   }

   public k(int var1) {
      this.dfK = var1;
   }

   @Override
   public void a(net.minecraft.network.ak var1) {
      this.dfK = var1.readByte();
   }

   @Override
   public void b(net.minecraft.network.ak var1) {
      var1.writeByte(this.dfK);
   }

   public void a(net.minecraft.network.play.a var1) {
      var1.a(this);
   }

   public int getHeldItemHotbarIndex() {
      return this.dfK;
   }
}
