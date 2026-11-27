package net.minecraft.network.play.server;

import net.minecraft.network.Packet;

public class g implements Packet<net.minecraft.network.play.a> {
   private float bM;
   private int dfy;
   private float dfz;

   public g() {
   }

   public g(float var1, int var2, float var3) {
      this.bM = var1;
      this.dfy = var2;
      this.dfz = var3;
   }

   @Override
   public void a(net.minecraft.network.ak var1) {
      this.bM = var1.readFloat();
      this.dfy = var1.agi();
      this.dfz = var1.readFloat();
   }

   @Override
   public void b(net.minecraft.network.ak var1) {
      var1.writeFloat(this.bM);
      var1.gr(this.dfy);
      var1.writeFloat(this.dfz);
   }

   public void a(net.minecraft.network.play.a var1) {
      var1.a(this);
   }

   public float getHealth() {
      return this.bM;
   }

   public int getFoodLevel() {
      return this.dfy;
   }

   public float getSaturationLevel() {
      return this.dfz;
   }
}
