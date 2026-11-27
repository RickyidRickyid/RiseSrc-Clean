package net.minecraft.network.play.server;

import net.minecraft.entity.Entity;
import net.minecraft.network.Packet;
import net.minecraft.world.World;

public class ab implements Packet<net.minecraft.network.play.a> {
   private int cuU;
   private byte dgp;

   public ab() {
   }

   public ab(Entity var1, byte var2) {
      this.cuU = var1.getEntityId();
      this.dgp = var2;
   }

   @Override
   public void a(net.minecraft.network.ak var1) {
      this.cuU = var1.readInt();
      this.dgp = var1.readByte();
   }

   @Override
   public void b(net.minecraft.network.ak var1) {
      var1.writeInt(this.cuU);
      var1.writeByte(this.dgp);
   }

   public void a(net.minecraft.network.play.a var1) {
      var1.a(this);
   }

   public Entity l(World var1) {
      return var1.cn(this.cuU);
   }

   public byte getOpCode() {
      return this.dgp;
   }
}
