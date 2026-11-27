package net.minecraft.network.play.client;

import net.minecraft.network.Packet;
import net.minecraft.network.ak;

public class a implements Packet<net.minecraft.network.play.b> {
   public int key;

   public a() {
   }

   public a(int var1) {
      this.key = var1;
   }

   public void a(net.minecraft.network.play.b var1) {
      var1.a(this);
   }

   @Override
   public void a(ak var1) {
      this.key = var1.agi();
   }

   @Override
   public void b(ak var1) {
      var1.gr(this.key);
   }

   public int getKey() {
      return this.key;
   }
}
