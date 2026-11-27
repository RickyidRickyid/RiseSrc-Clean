package net.minecraft.network.play.server;

import net.minecraft.entity.Entity;
import net.minecraft.network.Packet;

public class m implements Packet<net.minecraft.network.play.a> {
   private int cuU;
   private int blD;

   public m() {
   }

   public m(Entity var1, int var2) {
      this.cuU = var1.getEntityId();
      this.blD = var2;
   }

   @Override
   public void a(net.minecraft.network.ak var1) {
      this.cuU = var1.agi();
      this.blD = var1.readUnsignedByte();
   }

   @Override
   public void b(net.minecraft.network.ak var1) {
      var1.gr(this.cuU);
      var1.writeByte(this.blD);
   }

   public void a(net.minecraft.network.play.a var1) {
      var1.a(this);
   }

   public int getEntityID() {
      return this.cuU;
   }

   public int getAnimationType() {
      return this.blD;
   }
}
