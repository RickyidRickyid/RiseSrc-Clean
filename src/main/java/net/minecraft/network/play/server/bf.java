package net.minecraft.network.play.server;

import net.minecraft.network.Packet;

public class bf implements Packet<net.minecraft.network.play.a> {
   private net.minecraft.util.b jJ;
   private int aXg;
   private net.minecraft.nbt.n dhJ;

   public bf() {
   }

   public bf(net.minecraft.util.b var1, int var2, net.minecraft.nbt.n var3) {
      this.jJ = var1;
      this.aXg = var2;
      this.dhJ = var3;
   }

   @Override
   public void a(net.minecraft.network.ak var1) {
      this.jJ = var1.agg();
      this.aXg = var1.readUnsignedByte();
      this.dhJ = var1.agl();
   }

   @Override
   public void b(net.minecraft.network.ak var1) {
      var1.ak(this.jJ);
      var1.writeByte((byte)this.aXg);
      var1.y(this.dhJ);
   }

   public void a(net.minecraft.network.play.a var1) {
      var1.a(this);
   }

   public net.minecraft.util.b AN() {
      return this.jJ;
   }

   public int getTileEntityType() {
      return this.aXg;
   }

   public net.minecraft.nbt.n aiw() {
      return this.dhJ;
   }
}
