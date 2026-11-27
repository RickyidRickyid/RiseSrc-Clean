package net.minecraft.network.play.server;

import net.minecraft.network.Packet;

public class cd implements Packet<net.minecraft.network.play.a> {
   private net.minecraft.util.ba buq;
   private net.minecraft.util.ba bup;

   public cd() {
   }

   public cd(net.minecraft.util.ba var1) {
      this.buq = var1;
   }

   @Override
   public void a(net.minecraft.network.ak var1) {
      this.buq = var1.agh();
      this.bup = var1.agh();
   }

   @Override
   public void b(net.minecraft.network.ak var1) {
      var1.j(this.buq);
      var1.j(this.bup);
   }

   public void a(net.minecraft.network.play.a var1) {
      var1.a(this);
   }

   public net.minecraft.util.ba ajg() {
      return this.buq;
   }

   public net.minecraft.util.ba ajh() {
      return this.bup;
   }
}
