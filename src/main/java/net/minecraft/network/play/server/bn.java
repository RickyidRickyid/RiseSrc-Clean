package net.minecraft.network.play.server;

import net.minecraft.network.Packet;

public class bn implements Packet<net.minecraft.network.play.a> {
   private String dhY;
   private String dhZ;
   private net.minecraft.scoreboard.c dia;
   private int dib;

   public bn() {
   }

   public bn(net.minecraft.scoreboard.g var1, int var2) {
      this.dhY = var1.getName();
      this.dhZ = var1.getDisplayName();
      this.dia = var1.alb().akU();
      this.dib = var2;
   }

   @Override
   public void a(net.minecraft.network.ak var1) {
      this.dhY = var1.gs(16);
      this.dib = var1.readByte();
      if (this.dib == 0 || this.dib == 2) {
         this.dhZ = var1.gs(32);
         this.dia = net.minecraft.scoreboard.c.fm(var1.gs(16));
      }
   }

   @Override
   public void b(net.minecraft.network.ak var1) {
      var1.eV(this.dhY);
      var1.writeByte(this.dib);
      if (this.dib == 0 || this.dib == 2) {
         var1.eV(this.dhZ);
         var1.eV(this.dia.akV());
      }
   }

   public void a(net.minecraft.network.play.a var1) {
      var1.a(this);
   }

   public String getObjectiveName() {
      return this.dhY;
   }

   public String getObjectiveValue() {
      return this.dhZ;
   }

   public int aiE() {
      return this.dib;
   }

   public net.minecraft.scoreboard.c aiF() {
      return this.dia;
   }
}
