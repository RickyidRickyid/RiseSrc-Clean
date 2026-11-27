package hackclient.rise;

import net.minecraft.network.Packet;

public final class abh extends com.alan.clients.security.a {
   private int aAu;

   public abh() {
      super("ParticleCheck", "Server attempted to crash the client with a large amount of particles");
   }

   @Override
   public boolean k(Packet<?> var1) {
      if (!(var1 instanceof net.minecraft.network.play.server.au var2)) {
         return false;
      } else {
         this.aAu = this.aAu + var2.getParticleCount();
         this.aAu -= 6;
         this.aAu = Math.min(this.aAu, 150);
         return this.aAu > 100
            || var2.getParticleCount() < 1
            || Math.abs(var2.getParticleCount()) > 20
            || var2.getParticleSpeed() < 0.0F
            || var2.getParticleSpeed() > 1000.0F;
      }
   }
}
