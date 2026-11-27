package net.minecraft.network.play.server;

import net.minecraft.network.Packet;

public class a implements Packet<net.minecraft.network.play.a> {
   private int id;

   public a() {
   }

   public a(int var1) {
      this.id = var1;
   }

   public void a(net.minecraft.network.play.a var1) {
      var1.a(this);
   }

   @Override
   public void a(net.minecraft.network.ak var1) {
      this.id = var1.agi();
   }

   @Override
   public void b(net.minecraft.network.ak var1) {
      var1.gr(this.id);
   }

   public int agX() {
      return this.id;
   }
}
