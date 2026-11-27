package net.minecraft.network.play.server;

import net.minecraft.network.Packet;

public class af implements Packet<net.minecraft.network.play.a> {
   private int cuU;
   private int ctU;

   public af() {
   }

   public af(int var1, net.minecraft.potion.d var2) {
      this.cuU = var1;
      this.ctU = var2.ajQ();
   }

   @Override
   public void a(net.minecraft.network.ak var1) {
      this.cuU = var1.agi();
      this.ctU = var1.readUnsignedByte();
   }

   @Override
   public void b(net.minecraft.network.ak var1) {
      var1.gr(this.cuU);
      var1.writeByte(this.ctU);
   }

   public void a(net.minecraft.network.play.a var1) {
      var1.a(this);
   }

   public int getEntityId() {
      return this.cuU;
   }

   public int getEffectId() {
      return this.ctU;
   }
}
