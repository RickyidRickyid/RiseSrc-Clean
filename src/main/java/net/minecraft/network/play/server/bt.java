package net.minecraft.network.play.server;

import net.minecraft.network.Packet;

public class bt implements Packet<net.minecraft.network.play.a> {
   private net.minecraft.util.ba dec;

   public bt() {
   }

   public bt(net.minecraft.util.ba var1) {
      this.dec = var1;
   }

   @Override
   public void a(net.minecraft.network.ak var1) {
      this.dec = var1.agh();
   }

   @Override
   public void b(net.minecraft.network.ak var1) {
      var1.j(this.dec);
   }

   public void a(net.minecraft.network.play.a var1) {
      var1.a(this);
   }

   public net.minecraft.util.ba aiY() {
      return this.dec;
   }
}
