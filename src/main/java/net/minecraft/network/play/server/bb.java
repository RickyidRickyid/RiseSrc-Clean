package net.minecraft.network.play.server;

import net.minecraft.network.Packet;

public class bb implements Packet<net.minecraft.network.play.a> {
   private int cWb;
   private int dhz;
   private int dhA;

   public bb() {
   }

   public bb(int var1, int var2, int var3) {
      this.cWb = var1;
      this.dhz = var2;
      this.dhA = var3;
   }

   public void a(net.minecraft.network.play.a var1) {
      var1.a(this);
   }

   @Override
   public void a(net.minecraft.network.ak var1) {
      this.cWb = var1.readUnsignedByte();
      this.dhz = var1.readShort();
      this.dhA = var1.readShort();
   }

   @Override
   public void b(net.minecraft.network.ak var1) {
      var1.writeByte(this.cWb);
      var1.writeShort(this.dhz);
      var1.writeShort(this.dhA);
   }

   public int getWindowId() {
      return this.cWb;
   }

   public int ait() {
      return this.dhz;
   }

   public int aiu() {
      return this.dhA;
   }
}
