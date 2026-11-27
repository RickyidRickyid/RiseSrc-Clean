package net.minecraft.tileentity;

import net.minecraft.network.Packet;
import net.minecraft.network.play.server.bf;

public class o extends d {
   private final net.minecraft.command.server.e dvY = new p(this);

   @Override
   public void b(net.minecraft.nbt.n var1) {
      super.b(var1);
      this.dvY.h(var1);
   }

   @Override
   public void a(net.minecraft.nbt.n var1) {
      super.a(var1);
      this.dvY.i(var1);
   }

   @Override
   public Packet aqC() {
      net.minecraft.nbt.n var1 = new net.minecraft.nbt.n();
      this.b(var1);
      return new bf(this.bcD, 2, var1);
   }

   @Override
   public boolean aqH() {
      return true;
   }

   public net.minecraft.command.server.e Xa() {
      return this.dvY;
   }

   public net.minecraft.command.ab To() {
      return this.dvY.To();
   }
}
