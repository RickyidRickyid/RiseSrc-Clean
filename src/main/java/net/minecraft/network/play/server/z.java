package net.minecraft.network.play.server;

import net.minecraft.entity.Entity;
import net.minecraft.network.Packet;

public class z implements Packet<net.minecraft.network.play.a> {
   public int cuU;
   public int dge;
   public int dgf;
   public int dgg;
   public byte dfO;
   public byte dfP;
   public boolean aO;

   public z() {
   }

   public z(Entity var1) {
      this.cuU = var1.getEntityId();
      this.dge = net.minecraft.util.bt.aI(var1.gW * 32.0);
      this.dgf = net.minecraft.util.bt.aI(var1.gX * 32.0);
      this.dgg = net.minecraft.util.bt.aI(var1.gY * 32.0);
      this.dfO = (byte)((int)(var1.pn * 256.0F / 360.0F));
      this.dfP = (byte)((int)(var1.po * 256.0F / 360.0F));
      this.aO = var1.aO;
   }

   public z(int var1, int var2, int var3, int var4, byte var5, byte var6, boolean var7) {
      this.cuU = var1;
      this.dge = var2;
      this.dgf = var3;
      this.dgg = var4;
      this.dfO = var5;
      this.dfP = var6;
      this.aO = var7;
   }

   @Override
   public void a(net.minecraft.network.ak var1) {
      this.cuU = var1.agi();
      this.dge = var1.readInt();
      this.dgf = var1.readInt();
      this.dgg = var1.readInt();
      this.dfO = var1.readByte();
      this.dfP = var1.readByte();
      this.aO = var1.readBoolean();
   }

   @Override
   public void b(net.minecraft.network.ak var1) {
      var1.gr(this.cuU);
      var1.writeInt(this.dge);
      var1.writeInt(this.dgf);
      var1.writeInt(this.dgg);
      var1.writeByte(this.dfO);
      var1.writeByte(this.dfP);
      var1.writeBoolean(this.aO);
   }

   public void a(net.minecraft.network.play.a var1) {
      var1.a(this);
   }

   public int getEntityId() {
      return this.cuU;
   }

   public int xf() {
      return this.dge;
   }

   public int xg() {
      return this.dgf;
   }

   public int xj() {
      return this.dgg;
   }

   public byte ahj() {
      return this.dfO;
   }

   public byte ahk() {
      return this.dfP;
   }

   public boolean ahH() {
      return this.aO;
   }
}
