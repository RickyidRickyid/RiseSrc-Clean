package net.minecraft.network.play.server;

import net.minecraft.entity.Entity;
import net.minecraft.network.Packet;
import net.minecraft.world.World;

public class bx implements Packet<net.minecraft.network.play.a> {
   public int cuU;

   public bx() {
   }

   public bx(Entity var1) {
      this.cuU = var1.getEntityId();
   }

   @Override
   public void a(net.minecraft.network.ak var1) {
      this.cuU = var1.agi();
   }

   @Override
   public void b(net.minecraft.network.ak var1) {
      var1.gr(this.cuU);
   }

   public void a(net.minecraft.network.play.a var1) {
      var1.a(this);
   }

   public Entity l(World var1) {
      return var1.cn(this.cuU);
   }
}
