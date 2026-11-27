package net.minecraft.server.management;

import net.minecraft.network.play.server.by;
import net.minecraft.network.play.server.bz;
import net.minecraft.world.border.b;
import net.minecraft.world.border.c;

class ServerConfigurationManager$1 implements b {
   ServerConfigurationManager$1(ServerConfigurationManager var1) {
      this.dqn = var1;
   }

   @Override
   public void a(c var1, double var2) {
      this.dqn.H(new by(var1, bz.diL));
   }

   @Override
   public void a(c var1, double var2, double var4, long var6) {
      this.dqn.H(new by(var1, bz.diM));
   }

   @Override
   public void a(c var1, double var2, double var4) {
      this.dqn.H(new by(var1, bz.diN));
   }

   @Override
   public void a(c var1, int var2) {
      this.dqn.H(new by(var1, bz.diP));
   }

   @Override
   public void b(c var1, int var2) {
      this.dqn.H(new by(var1, bz.diQ));
   }

   @Override
   public void b(c var1, double var2) {
   }

   @Override
   public void c(c var1, double var2) {
   }
}
