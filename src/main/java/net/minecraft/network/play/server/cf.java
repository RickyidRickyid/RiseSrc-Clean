package net.minecraft.network.play.server;

import net.minecraft.entity.Entity;
import net.minecraft.network.Packet;
import net.minecraft.world.World;

public class cf implements Packet<net.minecraft.network.play.a> {
   private int cuU;
   private net.minecraft.nbt.n djd;

   public cf() {
   }

   public cf(int var1, net.minecraft.nbt.n var2) {
      this.cuU = var1;
      this.djd = var2;
   }

   @Override
   public void a(net.minecraft.network.ak var1) {
      this.cuU = var1.agi();
      this.djd = var1.agl();
   }

   @Override
   public void b(net.minecraft.network.ak var1) {
      var1.gr(this.cuU);
      var1.y(this.djd);
   }

   public void a(net.minecraft.network.play.a var1) {
      var1.a(this);
   }

   public net.minecraft.nbt.n aeW() {
      return this.djd;
   }

   public Entity l(World var1) {
      return var1.cn(this.cuU);
   }
}
