package net.minecraft.network.play.server;

import net.minecraft.entity.Entity;
import net.minecraft.network.Packet;

public class aw implements Packet<net.minecraft.network.play.a> {
   private int cuU;
   private int aom;
   private int aon;
   private int aUP;
   private int blD;

   public aw() {
   }

   public aw(Entity var1) {
      this.cuU = var1.getEntityId();
      this.aom = net.minecraft.util.bt.aI(var1.gW * 32.0);
      this.aon = net.minecraft.util.bt.aI(var1.gX * 32.0);
      this.aUP = net.minecraft.util.bt.aI(var1.gY * 32.0);
      if (var1 instanceof net.minecraft.entity.effect.a) {
         this.blD = 1;
      }
   }

   @Override
   public void a(net.minecraft.network.ak var1) {
      this.cuU = var1.agi();
      this.blD = var1.readByte();
      this.aom = var1.readInt();
      this.aon = var1.readInt();
      this.aUP = var1.readInt();
   }

   @Override
   public void b(net.minecraft.network.ak var1) {
      var1.gr(this.cuU);
      var1.writeByte(this.blD);
      var1.writeInt(this.aom);
      var1.writeInt(this.aon);
      var1.writeInt(this.aUP);
   }

   public void a(net.minecraft.network.play.a var1) {
      var1.a(this);
   }

   public int aii() {
      return this.cuU;
   }

   public int aij() {
      return this.aom;
   }

   public int aik() {
      return this.aon;
   }

   public int ail() {
      return this.aUP;
   }

   public int aim() {
      return this.blD;
   }
}
