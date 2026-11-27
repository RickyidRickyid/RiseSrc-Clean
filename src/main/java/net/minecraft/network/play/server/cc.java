package net.minecraft.network.play.server;

import net.minecraft.network.Packet;

public class cc implements Packet<net.minecraft.network.play.a> {
   private int djc;

   @Override
   public void a(net.minecraft.network.ak var1) {
      this.djc = var1.agi();
   }

   @Override
   public void b(net.minecraft.network.ak var1) {
      var1.gr(this.djc);
   }

   public void a(net.minecraft.network.play.a var1) {
      var1.a(this);
   }

   public int ajf() {
      return this.djc;
   }
}
