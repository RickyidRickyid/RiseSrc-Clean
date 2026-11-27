package net.minecraft.network.play.client;

import net.minecraft.network.Packet;
import net.minecraft.network.ak;

public class ad implements Packet<net.minecraft.network.play.b> {
   private String ih;
   private ae dfl;

   public ad() {
   }

   public ad(String var1, ae var2) {
      if (var1.length() > 40) {
         var1 = var1.substring(0, 40);
      }

      this.ih = var1;
      this.dfl = var2;
   }

   @Override
   public void a(ak var1) {
      this.ih = var1.gs(40);
      this.dfl = var1.k(ae.class);
   }

   @Override
   public void b(ak var1) {
      var1.eV(this.ih);
      var1.b(this.dfl);
   }

   public void a(net.minecraft.network.play.b var1) {
      var1.a(this);
   }
}
