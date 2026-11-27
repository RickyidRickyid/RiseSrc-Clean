package net.minecraft.network.login.server;

import net.minecraft.network.Packet;
import net.minecraft.network.ak;

public class d implements Packet<net.minecraft.network.login.a> {
   private int deg;

   public d() {
   }

   public d(int var1) {
      this.deg = var1;
   }

   @Override
   public void a(ak var1) {
      this.deg = var1.agi();
   }

   @Override
   public void b(ak var1) {
      var1.gr(this.deg);
   }

   public void a(net.minecraft.network.login.a var1) {
      var1.a(this);
   }

   public int agB() {
      return this.deg;
   }
}
