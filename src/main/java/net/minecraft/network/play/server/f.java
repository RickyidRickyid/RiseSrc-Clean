package net.minecraft.network.play.server;

import net.minecraft.network.Packet;

public class f implements Packet<net.minecraft.network.play.a> {
   private net.minecraft.util.b dfx;

   public f() {
   }

   public f(net.minecraft.util.b var1) {
      this.dfx = var1;
   }

   @Override
   public void a(net.minecraft.network.ak var1) {
      this.dfx = var1.agg();
   }

   @Override
   public void b(net.minecraft.network.ak var1) {
      var1.ak(this.dfx);
   }

   public void a(net.minecraft.network.play.a var1) {
      var1.a(this);
   }

   public net.minecraft.util.b ahb() {
      return this.dfx;
   }
}
