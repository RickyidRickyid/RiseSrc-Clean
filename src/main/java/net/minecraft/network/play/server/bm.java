package net.minecraft.network.play.server;

import net.minecraft.network.Packet;

public class bm implements Packet<net.minecraft.network.play.a> {
   private String[] dhX;

   public bm() {
   }

   public bm(String[] var1) {
      this.dhX = var1;
   }

   @Override
   public void a(net.minecraft.network.ak var1) {
      this.dhX = new String[var1.agi()];

      for (int var2 = 0; var2 < this.dhX.length; var2++) {
         this.dhX[var2] = var1.gs(32767);
      }
   }

   @Override
   public void b(net.minecraft.network.ak var1) {
      var1.gr(this.dhX.length);

      for (String var5 : this.dhX) {
         var1.eV(var5);
      }
   }

   public void a(net.minecraft.network.play.a var1) {
      var1.a(this);
   }

   public String[] aiD() {
      return this.dhX;
   }
}
