package net.minecraft.network.play.server;

import net.minecraft.network.Packet;

public class u implements Packet<net.minecraft.network.play.a> {
   private int[] dgk;

   public u() {
   }

   public u(int... var1) {
      this.dgk = var1;
   }

   @Override
   public void a(net.minecraft.network.ak var1) {
      this.dgk = new int[var1.agi()];

      for (int var2 = 0; var2 < this.dgk.length; var2++) {
         this.dgk[var2] = var1.agi();
      }
   }

   @Override
   public void b(net.minecraft.network.ak var1) {
      var1.gr(this.dgk.length);

      for (int var2 = 0; var2 < this.dgk.length; var2++) {
         var1.gr(this.dgk[var2]);
      }
   }

   public void a(net.minecraft.network.play.a var1) {
      var1.a(this);
   }

   public int[] ahC() {
      return this.dgk;
   }
}
