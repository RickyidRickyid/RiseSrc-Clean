package net.minecraft.network.play.client;

import net.minecraft.network.Packet;
import net.minecraft.network.ak;

public class b implements Packet<net.minecraft.network.play.b> {
   private String jc;

   public b() {
   }

   public b(String var1) {
      if (var1.length() > 100) {
         var1 = var1.substring(0, 100);
      }

      this.jc = var1;
   }

   @Override
   public void a(ak var1) {
      this.jc = var1.gs(100);
   }

   @Override
   public void b(ak var1) {
      var1.eV(this.jc);
   }

   public void a(net.minecraft.network.play.b var1) {
      var1.a(this);
   }

   public String getMessage() {
      return this.jc;
   }
}
