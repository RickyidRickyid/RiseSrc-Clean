package net.minecraft.network.play.client;

import net.minecraft.network.Packet;
import net.minecraft.network.ak;

public class l implements Packet<net.minecraft.network.play.b> {
   private int deB;

   public l() {
   }

   public l(int var1) {
      this.deB = var1;
   }

   @Override
   public void a(ak var1) {
      this.deB = var1.readShort();
   }

   @Override
   public void b(ak var1) {
      var1.writeShort(this.deB);
   }

   public void a(net.minecraft.network.play.b var1) {
      var1.a(this);
   }

   public int getSlotId() {
      return this.deB;
   }
}
