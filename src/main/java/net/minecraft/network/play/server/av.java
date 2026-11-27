package net.minecraft.network.play.server;

import net.minecraft.network.Packet;

public class av implements Packet<net.minecraft.network.play.a> {
   public static final String[] dhr = new String[]{"tile.bed.notValid"};
   private int dhs;
   private float dht;

   public av() {
   }

   public av(int var1, float var2) {
      this.dhs = var1;
      this.dht = var2;
   }

   @Override
   public void a(net.minecraft.network.ak var1) {
      this.dhs = var1.readUnsignedByte();
      this.dht = var1.readFloat();
   }

   @Override
   public void b(net.minecraft.network.ak var1) {
      var1.writeByte(this.dhs);
      var1.writeFloat(this.dht);
   }

   public void a(net.minecraft.network.play.a var1) {
      var1.a(this);
   }

   public int getGameState() {
      return this.dhs;
   }

   public float aih() {
      return this.dht;
   }
}
