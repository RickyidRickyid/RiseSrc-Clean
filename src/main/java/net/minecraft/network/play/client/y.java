package net.minecraft.network.play.client;

import net.minecraft.network.Packet;
import net.minecraft.network.ak;

public class y implements Packet<net.minecraft.network.play.b> {
   private String dfa;
   private int dfb;
   private net.minecraft.entity.player.c cjX;
   private boolean dfc;
   private int dfd;

   public y() {
   }

   public y(String var1, int var2, net.minecraft.entity.player.c var3, boolean var4, int var5) {
      this.dfa = var1;
      this.dfb = var2;
      this.cjX = var3;
      this.dfc = var4;
      this.dfd = var5;
   }

   @Override
   public void a(ak var1) {
      this.dfa = var1.gs(7);
      this.dfb = var1.readByte();
      this.cjX = net.minecraft.entity.player.c.fH(var1.readByte());
      this.dfc = var1.readBoolean();
      this.dfd = var1.readUnsignedByte();
   }

   @Override
   public void b(ak var1) {
      var1.eV(this.dfa);
      var1.writeByte(this.dfb);
      var1.writeByte(this.cjX.acQ());
      var1.writeBoolean(this.dfc);
      var1.writeByte(this.dfd);
   }

   public void a(net.minecraft.network.play.b var1) {
      var1.b(this);
   }

   public String agS() {
      return this.dfa;
   }

   public net.minecraft.entity.player.c adf() {
      return this.cjX;
   }

   public boolean isColorsEnabled() {
      return this.dfc;
   }

   public int getModelPartFlags() {
      return this.dfd;
   }
}
