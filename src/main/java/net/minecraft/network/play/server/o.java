package net.minecraft.network.play.server;

import net.minecraft.network.Packet;

public class o implements Packet<net.minecraft.network.play.a> {
   private int dfS;
   private int cuU;

   public o() {
   }

   public o(int var1, int var2) {
      this.dfS = var1;
      this.cuU = var2;
   }

   @Override
   public void a(net.minecraft.network.ak var1) {
      this.dfS = var1.agi();
      this.cuU = var1.agi();
   }

   @Override
   public void b(net.minecraft.network.ak var1) {
      var1.gr(this.dfS);
      var1.gr(this.cuU);
   }

   public void a(net.minecraft.network.play.a var1) {
      var1.a(this);
   }

   public int ahm() {
      return this.dfS;
   }

   public int getEntityID() {
      return this.cuU;
   }
}
