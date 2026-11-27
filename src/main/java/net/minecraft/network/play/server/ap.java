package net.minecraft.network.play.server;

import net.minecraft.network.Packet;

public class ap implements Packet<net.minecraft.network.play.a> {
   private int dgQ;
   private net.minecraft.util.b aes;
   private int bqg;

   public ap() {
   }

   public ap(int var1, net.minecraft.util.b var2, int var3) {
      this.dgQ = var1;
      this.aes = var2;
      this.bqg = var3;
   }

   @Override
   public void a(net.minecraft.network.ak var1) {
      this.dgQ = var1.agi();
      this.aes = var1.agg();
      this.bqg = var1.readUnsignedByte();
   }

   @Override
   public void b(net.minecraft.network.ak var1) {
      var1.gr(this.dgQ);
      var1.ak(this.aes);
      var1.writeByte(this.bqg);
   }

   public void a(net.minecraft.network.play.a var1) {
      var1.a(this);
   }

   public int getBreakerId() {
      return this.dgQ;
   }

   public net.minecraft.util.b yY() {
      return this.aes;
   }

   public int getProgress() {
      return this.bqg;
   }
}
