package net.minecraft.entity;

import io.netty.buffer.ByteBuf;
import net.minecraft.util.Vec3;
import net.minecraft.util.bb;
import net.minecraft.world.World;

class u extends net.minecraft.command.server.e {
   u(t var1) {
      this.cyI = var1;
   }

   @Override
   public void Tl() {
      this.cyI.Ub().b(23, this.Tk());
      this.cyI.Ub().b(24, bb.q(this.Tj()));
   }

   @Override
   public int Tm() {
      return 1;
   }

   @Override
   public void b(ByteBuf var1) {
      var1.writeInt(this.cyI.getEntityId());
   }

   @Override
   public net.minecraft.util.b yY() {
      return new net.minecraft.util.b(this.cyI.gW, this.cyI.gX + 0.5, this.cyI.gY);
   }

   @Override
   public Vec3 SP() {
      return new Vec3(this.cyI.gW, this.cyI.gX, this.cyI.gY);
   }

   @Override
   public World SQ() {
      return this.cyI.bes;
   }

   @Override
   public Entity SR() {
      return this.cyI;
   }
}
