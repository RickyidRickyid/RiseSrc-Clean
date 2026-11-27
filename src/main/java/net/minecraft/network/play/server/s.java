package net.minecraft.network.play.server;

import net.minecraft.network.Packet;

public class s implements Packet<net.minecraft.network.play.a> {
   private int deC;
   private int dge;
   private int dgf;
   private int dgg;
   private int cHf;

   public s() {
   }

   public s(net.minecraft.entity.item.w var1) {
      this.deC = var1.getEntityId();
      this.dge = net.minecraft.util.bt.aI(var1.gW * 32.0);
      this.dgf = net.minecraft.util.bt.aI(var1.gX * 32.0);
      this.dgg = net.minecraft.util.bt.aI(var1.gY * 32.0);
      this.cHf = var1.ZJ();
   }

   @Override
   public void a(net.minecraft.network.ak var1) {
      this.deC = var1.agi();
      this.dge = var1.readInt();
      this.dgf = var1.readInt();
      this.dgg = var1.readInt();
      this.cHf = var1.readShort();
   }

   @Override
   public void b(net.minecraft.network.ak var1) {
      var1.gr(this.deC);
      var1.writeInt(this.dge);
      var1.writeInt(this.dgf);
      var1.writeInt(this.dgg);
      var1.writeShort(this.cHf);
   }

   public void a(net.minecraft.network.play.a var1) {
      var1.a(this);
   }

   public int getEntityID() {
      return this.deC;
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

   public int getXPValue() {
      return this.cHf;
   }
}
