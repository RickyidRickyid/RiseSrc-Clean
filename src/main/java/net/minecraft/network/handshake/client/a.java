package net.minecraft.network.handshake.client;

import net.minecraft.network.Packet;
import net.minecraft.network.ak;

public class a implements Packet<net.minecraft.network.handshake.a> {
   private int ddY;
   private String dx;
   private int dy;
   private net.minecraft.network.a ddZ;

   public a() {
   }

   public a(int var1, String var2, int var3, net.minecraft.network.a var4) {
      this.ddY = var1;
      this.dx = var2;
      this.dy = var3;
      this.ddZ = var4;
   }

   @Override
   public void a(ak var1) {
      this.ddY = var1.agi();
      this.dx = var1.gs(255);
      this.dy = var1.readUnsignedShort();
      this.ddZ = net.minecraft.network.a.go(var1.agi());
   }

   @Override
   public void b(ak var1) {
      var1.gr(this.ddY);
      var1.eV(this.dx);
      var1.writeShort(this.dy);
      var1.gr(this.ddZ.getId());
   }

   public void a(net.minecraft.network.handshake.a var1) {
      var1.a(this);
   }

   public net.minecraft.network.a agu() {
      return this.ddZ;
   }

   public int agv() {
      return this.ddY;
   }
}
