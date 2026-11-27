package net.minecraft.network.play.server;

import lombok.Generated;
import net.minecraft.entity.Entity;
import net.minecraft.network.Packet;
import net.minecraft.world.World;

public class aa implements Packet<net.minecraft.network.play.a> {
   private int cuU;
   private byte dfO;

   public aa() {
   }

   public aa(Entity var1, byte var2) {
      this.cuU = var1.getEntityId();
      this.dfO = var2;
   }

   @Override
   public void a(net.minecraft.network.ak var1) {
      this.cuU = var1.agi();
      this.dfO = var1.readByte();
   }

   @Override
   public void b(net.minecraft.network.ak var1) {
      var1.gr(this.cuU);
      var1.writeByte(this.dfO);
   }

   public void a(net.minecraft.network.play.a var1) {
      var1.a(this);
   }

   public Entity l(World var1) {
      return var1.cn(this.cuU);
   }

   @Generated
   public int getEntityId() {
      return this.cuU;
   }

   @Generated
   public byte ahj() {
      return this.dfO;
   }
}
