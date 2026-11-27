package net.minecraft.network.play.server;

import net.minecraft.network.Packet;

public class ca implements Packet<net.minecraft.network.play.a> {
   private cb diS;
   private net.minecraft.util.ba bqa;
   private int diT;
   private int diU;
   private int diV;

   public ca() {
   }

   public ca(cb var1, net.minecraft.util.ba var2) {
      this(var1, var2, -1, -1, -1);
   }

   public ca(int var1, int var2, int var3) {
      this(cb.diY, null, var1, var2, var3);
   }

   public ca(cb var1, net.minecraft.util.ba var2, int var3, int var4, int var5) {
      this.diS = var1;
      this.bqa = var2;
      this.diT = var3;
      this.diU = var4;
      this.diV = var5;
   }

   @Override
   public void a(net.minecraft.network.ak var1) {
      this.diS = var1.k(cb.class);
      if (this.diS == cb.diW || this.diS == cb.diX) {
         this.bqa = var1.agh();
      }

      if (this.diS == cb.diY) {
         this.diT = var1.readInt();
         this.diU = var1.readInt();
         this.diV = var1.readInt();
      }
   }

   @Override
   public void b(net.minecraft.network.ak var1) {
      var1.b(this.diS);
      if (this.diS == cb.diW || this.diS == cb.diX) {
         var1.j(this.bqa);
      }

      if (this.diS == cb.diY) {
         var1.writeInt(this.diT);
         var1.writeInt(this.diU);
         var1.writeInt(this.diV);
      }
   }

   public void a(net.minecraft.network.play.a var1) {
      var1.a(this);
   }

   public cb ajb() {
      return this.diS;
   }

   public net.minecraft.util.ba ajc() {
      return this.bqa;
   }

   public int getFadeInTime() {
      return this.diT;
   }

   public int getDisplayTime() {
      return this.diU;
   }

   public int getFadeOutTime() {
      return this.diV;
   }
}
