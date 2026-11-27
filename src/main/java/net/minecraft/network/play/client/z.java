package net.minecraft.network.play.client;

import net.minecraft.network.Packet;
import net.minecraft.network.ak;

public class z implements Packet<net.minecraft.network.play.b> {
   private aa dfe;

   public z() {
   }

   public z(aa var1) {
      this.dfe = var1;
   }

   @Override
   public void a(ak var1) {
      this.dfe = var1.k(aa.class);
   }

   @Override
   public void b(ak var1) {
      var1.b(this.dfe);
   }

   public void a(net.minecraft.network.play.b var1) {
      var1.a(this);
   }

   public aa agT() {
      return this.dfe;
   }
}
