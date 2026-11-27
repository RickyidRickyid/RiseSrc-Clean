package net.minecraft.network.play.server;

import net.minecraft.entity.Entity;
import net.minecraft.network.Packet;

public class t implements Packet<net.minecraft.network.play.a> {
   private int deC;
   public int dgh;
   public int dgi;
   public int dgj;

   public t() {
   }

   public t(Entity var1) {
      this(var1.getEntityId(), var1.uf, var1.ug, var1.uh);
   }

   public t(int var1, double var2, double var4, double var6) {
      this.deC = var1;
      double var8 = 3.9;
      if (var2 < -3.9) {
         var2 = -3.9;
      }

      if (var4 < -3.9) {
         var4 = -3.9;
      }

      if (var6 < -3.9) {
         var6 = -3.9;
      }

      if (var2 > 3.9) {
         var2 = 3.9;
      }

      if (var4 > 3.9) {
         var4 = 3.9;
      }

      if (var6 > 3.9) {
         var6 = 3.9;
      }

      this.dgh = (int)(var2 * 8000.0);
      this.dgi = (int)(var4 * 8000.0);
      this.dgj = (int)(var6 * 8000.0);
   }

   @Override
   public void a(net.minecraft.network.ak var1) {
      this.deC = var1.agi();
      this.dgh = var1.readShort();
      this.dgi = var1.readShort();
      this.dgj = var1.readShort();
   }

   @Override
   public void b(net.minecraft.network.ak var1) {
      var1.gr(this.deC);
      var1.writeShort(this.dgh);
      var1.writeShort(this.dgi);
      var1.writeShort(this.dgj);
   }

   public void a(net.minecraft.network.play.a var1) {
      var1.a(this);
   }

   public int getEntityID() {
      return this.deC;
   }

   public int ahz() {
      return this.dgh;
   }

   public int ahA() {
      return this.dgi;
   }

   public int ahB() {
      return this.dgj;
   }
}
