package net.minecraft.network.play.server;

import net.minecraft.entity.Entity;
import net.minecraft.network.Packet;

public class ac implements Packet<net.minecraft.network.play.a> {
   private int dgq;
   private int cuU;
   private int dgr;

   public ac() {
   }

   public ac(int var1, Entity var2, Entity var3) {
      this.dgq = var1;
      this.cuU = var2.getEntityId();
      this.dgr = var3 != null ? var3.getEntityId() : -1;
   }

   @Override
   public void a(net.minecraft.network.ak var1) {
      this.cuU = var1.readInt();
      this.dgr = var1.readInt();
      this.dgq = var1.readUnsignedByte();
   }

   @Override
   public void b(net.minecraft.network.ak var1) {
      var1.writeInt(this.cuU);
      var1.writeInt(this.dgr);
      var1.writeByte(this.dgq);
   }

   public void a(net.minecraft.network.play.a var1) {
      var1.a(this);
   }

   public int getLeash() {
      return this.dgq;
   }

   public int getEntityId() {
      return this.cuU;
   }

   public int getVehicleEntityId() {
      return this.dgr;
   }
}
