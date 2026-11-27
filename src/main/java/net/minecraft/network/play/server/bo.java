package net.minecraft.network.play.server;

import net.minecraft.network.Packet;

public class bo implements Packet<net.minecraft.network.play.a> {
   private String gK = "";
   private String dic = "";
   private int did;
   private bp die;

   public bo() {
   }

   public bo(net.minecraft.scoreboard.d var1) {
      this.gK = var1.getPlayerName();
      this.dic = var1.akZ().getName();
      this.did = var1.akY();
      this.die = bp.dif;
   }

   public bo(String var1) {
      this.gK = var1;
      this.dic = "";
      this.did = 0;
      this.die = bp.dig;
   }

   public bo(String var1, net.minecraft.scoreboard.g var2) {
      this.gK = var1;
      this.dic = var2.getName();
      this.did = 0;
      this.die = bp.dig;
   }

   @Override
   public void a(net.minecraft.network.ak var1) {
      this.gK = var1.gs(40);
      this.die = var1.k(bp.class);
      this.dic = var1.gs(16);
      if (this.die != bp.dig) {
         this.did = var1.agi();
      }
   }

   @Override
   public void b(net.minecraft.network.ak var1) {
      var1.eV(this.gK);
      var1.b(this.die);
      var1.eV(this.dic);
      if (this.die != bp.dig) {
         var1.gr(this.did);
      }
   }

   public void a(net.minecraft.network.play.a var1) {
      var1.a(this);
   }

   public String getPlayerName() {
      return this.gK;
   }

   public String getObjectiveName() {
      return this.dic;
   }

   public int getScoreValue() {
      return this.did;
   }

   public bp aiG() {
      return this.die;
   }
}
