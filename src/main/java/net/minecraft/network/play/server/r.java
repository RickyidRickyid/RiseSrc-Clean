package net.minecraft.network.play.server;

import net.minecraft.network.Packet;

public class r implements Packet<net.minecraft.network.play.a> {
   private int deC;
   private net.minecraft.util.b aes;
   private net.minecraft.util.ao bar;
   private String aDm;

   public r() {
   }

   public r(net.minecraft.entity.item.t var1) {
      this.deC = var1.getEntityId();
      this.aes = var1.Vz();
      this.bar = var1.cwT;
      this.aDm = var1.cGs.cGU;
   }

   @Override
   public void a(net.minecraft.network.ak var1) {
      this.deC = var1.agi();
      this.aDm = var1.gs(net.minecraft.entity.item.u.cGT);
      this.aes = var1.agg();
      this.bar = net.minecraft.util.ao.hz(var1.readUnsignedByte());
   }

   @Override
   public void b(net.minecraft.network.ak var1) {
      var1.gr(this.deC);
      var1.eV(this.aDm);
      var1.ak(this.aes);
      var1.writeByte(this.bar.atm());
   }

   public void a(net.minecraft.network.play.a var1) {
      var1.a(this);
   }

   public int getEntityID() {
      return this.deC;
   }

   public net.minecraft.util.b yY() {
      return this.aes;
   }

   public net.minecraft.util.ao zj() {
      return this.bar;
   }

   public String getTitle() {
      return this.aDm;
   }
}
