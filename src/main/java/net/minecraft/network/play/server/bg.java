package net.minecraft.network.play.server;

import net.minecraft.network.Packet;

public class bg implements Packet<net.minecraft.network.play.a> {
   private net.minecraft.util.b dhK;

   public bg() {
   }

   public bg(net.minecraft.util.b var1) {
      this.dhK = var1;
   }

   public void a(net.minecraft.network.play.a var1) {
      var1.a(this);
   }

   @Override
   public void a(net.minecraft.network.ak var1) {
      this.dhK = var1.agg();
   }

   @Override
   public void b(net.minecraft.network.ak var1) {
      var1.ak(this.dhK);
   }

   public net.minecraft.util.b aix() {
      return this.dhK;
   }
}
