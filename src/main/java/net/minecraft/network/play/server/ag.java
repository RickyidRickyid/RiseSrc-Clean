package net.minecraft.network.play.server;

import net.minecraft.network.Packet;

public class ag implements Packet<net.minecraft.network.play.a> {
   private float dgw;
   private int dgx;
   private int dgy;

   public ag() {
   }

   public ag(float var1, int var2, int var3) {
      this.dgw = var1;
      this.dgx = var2;
      this.dgy = var3;
   }

   @Override
   public void a(net.minecraft.network.ak var1) {
      this.dgw = var1.readFloat();
      this.dgy = var1.agi();
      this.dgx = var1.agi();
   }

   @Override
   public void b(net.minecraft.network.ak var1) {
      var1.writeFloat(this.dgw);
      var1.gr(this.dgy);
      var1.gr(this.dgx);
   }

   public void a(net.minecraft.network.play.a var1) {
      var1.a(this);
   }

   public float ahM() {
      return this.dgw;
   }

   public int getTotalExperience() {
      return this.dgx;
   }

   public int getLevel() {
      return this.dgy;
   }
}
