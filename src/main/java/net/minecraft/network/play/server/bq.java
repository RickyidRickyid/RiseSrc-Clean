package net.minecraft.network.play.server;

import lombok.Generated;
import net.minecraft.network.Packet;

public class bq implements Packet<net.minecraft.network.play.a> {
   private int dii;
   private String dij;

   public bq() {
   }

   public bq(int var1, net.minecraft.scoreboard.g var2) {
      this.dii = var1;
      if (var2 == null) {
         this.dij = "";
      } else {
         this.dij = var2.getName();
      }
   }

   @Override
   public void a(net.minecraft.network.ak var1) {
      this.dii = var1.readByte();
      this.dij = var1.gs(16);
   }

   @Override
   public void b(net.minecraft.network.ak var1) {
      var1.writeByte(this.dii);
      var1.eV(this.dij);
   }

   public void a(net.minecraft.network.play.a var1) {
      var1.a(this);
   }

   public int getPosition() {
      return this.dii;
   }

   public String getScoreName() {
      return this.dij;
   }

   @Generated
   public void setPosition(int var1) {
      this.dii = var1;
   }

   @Generated
   public void setScoreName(String var1) {
      this.dij = var1;
   }
}
