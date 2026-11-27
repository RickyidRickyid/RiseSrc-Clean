package net.minecraft.network.play.client;

import net.minecraft.network.Packet;
import net.minecraft.network.ak;
import net.minecraft.util.ao;

public class i implements Packet<net.minecraft.network.play.b> {
   private net.minecraft.util.b aes;
   private ao bar;
   private j deo;

   public i() {
   }

   public i(j var1, net.minecraft.util.b var2, ao var3) {
      this.deo = var1;
      this.aes = var2;
      this.bar = var3;
   }

   @Override
   public void a(ak var1) {
      this.deo = var1.k(j.class);
      this.aes = var1.agg();
      this.bar = ao.hy(var1.readUnsignedByte());
   }

   @Override
   public void b(ak var1) {
      var1.b(this.deo);
      var1.ak(this.aes);
      var1.writeByte(this.bar.PK());
   }

   public void a(net.minecraft.network.play.b var1) {
      var1.a(this);
   }

   public net.minecraft.util.b yY() {
      return this.aes;
   }

   public ao zj() {
      return this.bar;
   }

   public j agI() {
      return this.deo;
   }
}
