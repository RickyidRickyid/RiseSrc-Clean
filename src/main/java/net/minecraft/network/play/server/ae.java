package net.minecraft.network.play.server;

import net.minecraft.network.Packet;

public class ae implements Packet<net.minecraft.network.play.a> {
   private int cuU;
   private byte dgt;
   private byte dgu;
   private int cKg;
   private byte dgv;

   public ae() {
   }

   public ae(int var1, net.minecraft.potion.d var2) {
      this.cuU = var1;
      this.dgt = (byte)(var2.ajQ() & 0xFF);
      this.dgu = (byte)(var2.ajR() & 0xFF);
      if (var2.getDuration() > 32767) {
         this.cKg = 32767;
      } else {
         this.cKg = var2.getDuration();
      }

      this.dgv = (byte)(var2.ajT() ? 1 : 0);
   }

   @Override
   public void a(net.minecraft.network.ak var1) {
      this.cuU = var1.agi();
      this.dgt = var1.readByte();
      this.dgu = var1.readByte();
      this.cKg = var1.agi();
      this.dgv = var1.readByte();
   }

   @Override
   public void b(net.minecraft.network.ak var1) {
      var1.gr(this.cuU);
      var1.writeByte(this.dgt);
      var1.writeByte(this.dgu);
      var1.gr(this.cKg);
      var1.writeByte(this.dgv);
   }

   public boolean ahK() {
      return this.cKg == 32767;
   }

   public void a(net.minecraft.network.play.a var1) {
      var1.a(this);
   }

   public int getEntityId() {
      return this.cuU;
   }

   public byte getEffectId() {
      return this.dgt;
   }

   public byte getAmplifier() {
      return this.dgu;
   }

   public int getDuration() {
      return this.cKg;
   }

   public boolean ahL() {
      return this.dgv != 0;
   }
}
