package net.minecraft.network.play.client;

import net.minecraft.entity.Entity;
import net.minecraft.network.Packet;
import net.minecraft.network.ak;

public class n implements Packet<net.minecraft.network.play.b> {
   private int deC;
   private o deD;
   private int deE;

   public n() {
   }

   public n(Entity var1, o var2) {
      this(var1, var2, 0);
   }

   public n(Entity var1, o var2, int var3) {
      this.deC = var1.getEntityId();
      this.deD = var2;
      this.deE = var3;
   }

   @Override
   public void a(ak var1) {
      this.deC = var1.agi();
      this.deD = var1.k(o.class);
      this.deE = var1.agi();
   }

   @Override
   public void b(ak var1) {
      var1.gr(this.deC);
      var1.b(this.deD);
      var1.gr(this.deE);
   }

   public void a(net.minecraft.network.play.b var1) {
      var1.a(this);
   }

   public o agN() {
      return this.deD;
   }

   public int getAuxData() {
      return this.deE;
   }
}
