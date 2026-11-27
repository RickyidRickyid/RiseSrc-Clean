package net.minecraft.network.status.client;

import net.minecraft.network.Packet;
import net.minecraft.network.ak;

public class b implements Packet<net.minecraft.network.status.b> {
   private long djg;

   public b() {
   }

   public b(long var1) {
      this.djg = var1;
   }

   @Override
   public void a(ak var1) {
      this.djg = var1.readLong();
   }

   @Override
   public void b(ak var1) {
      var1.writeLong(this.djg);
   }

   public void a(net.minecraft.network.status.b var1) {
      var1.a(this);
   }

   public long aji() {
      return this.djg;
   }
}
