package net.minecraft.tileentity;

import io.netty.buffer.ByteBuf;
import net.minecraft.entity.Entity;
import net.minecraft.util.Vec3;
import net.minecraft.world.World;

class p extends net.minecraft.command.server.e {
   p(o var1) {
      this.dvZ = var1;
   }

   @Override
   public net.minecraft.util.b yY() {
      return this.dvZ.bcD;
   }

   @Override
   public Vec3 SP() {
      return new Vec3((double)this.dvZ.bcD.xf() + 0.5, (double)this.dvZ.bcD.xg() + 0.5, (double)this.dvZ.bcD.xj() + 0.5);
   }

   @Override
   public World SQ() {
      return this.dvZ.df();
   }

   @Override
   public void dZ(String var1) {
      super.dZ(var1);
      this.dvZ.Mi();
   }

   @Override
   public void Tl() {
      this.dvZ.df().P(this.dvZ.bcD);
   }

   @Override
   public int Tm() {
      return 0;
   }

   @Override
   public void b(ByteBuf var1) {
      var1.writeInt(this.dvZ.bcD.xf());
      var1.writeInt(this.dvZ.bcD.xg());
      var1.writeInt(this.dvZ.bcD.xj());
   }

   @Override
   public Entity SR() {
      return null;
   }
}
