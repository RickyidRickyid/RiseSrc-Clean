package net.minecraft.network.play.server;

import net.minecraft.network.Packet;

public class bu implements Packet<net.minecraft.network.play.a> {
   private net.minecraft.world.f cll;
   private boolean dit;

   public bu() {
   }

   public bu(net.minecraft.world.f var1, boolean var2) {
      this.cll = var1;
      this.dit = var2;
   }

   public void a(net.minecraft.network.play.a var1) {
      var1.a(this);
   }

   @Override
   public void a(net.minecraft.network.ak var1) {
      this.cll = net.minecraft.world.f.ib(var1.readUnsignedByte());
   }

   @Override
   public void b(net.minecraft.network.ak var1) {
      var1.writeByte(this.cll.avL());
   }

   public boolean isDifficultyLocked() {
      return this.dit;
   }

   public net.minecraft.world.f agY() {
      return this.cll;
   }
}
