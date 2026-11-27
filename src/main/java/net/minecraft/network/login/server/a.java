package net.minecraft.network.login.server;

import net.minecraft.network.Packet;
import net.minecraft.network.ak;
import net.minecraft.util.ba;

public class a implements Packet<net.minecraft.network.login.a> {
   private ba dec;

   public a() {
   }

   public a(ba var1) {
      this.dec = var1;
   }

   @Override
   public void a(ak var1) {
      this.dec = var1.agh();
   }

   @Override
   public void b(ak var1) {
      var1.j(this.dec);
   }

   public void a(net.minecraft.network.login.a var1) {
      var1.a(this);
   }

   public ba agx() {
      return this.dec;
   }
}
