package net.minecraft.network.play.server;

import net.minecraft.network.Packet;

public class ce implements Packet<net.minecraft.network.play.a> {
   private String aus;
   private String ih;

   public ce() {
   }

   public ce(String var1, String var2) {
      this.aus = var1;
      this.ih = var2;
      if (var2.length() > 40) {
         throw new IllegalArgumentException("Hash is too long (max 40, was " + var2.length() + ")");
      }
   }

   @Override
   public void a(net.minecraft.network.ak var1) {
      this.aus = var1.gs(32767);
      this.ih = var1.gs(40);
   }

   @Override
   public void b(net.minecraft.network.ak var1) {
      var1.eV(this.aus);
      var1.eV(this.ih);
   }

   public void a(net.minecraft.network.play.a var1) {
      var1.a(this);
   }

   public String getURL() {
      return this.aus;
   }

   public String getHash() {
      return this.ih;
   }
}
