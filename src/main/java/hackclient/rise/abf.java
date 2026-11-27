package hackclient.rise;

import net.minecraft.network.Packet;

public final class abf extends com.alan.clients.security.a {
   public abf() {
      super("Explosion Checker", "Server attempted to crash the client with a large explosion");
   }

   @Override
   public boolean k(Packet<?> var1) {
      return !(var1 instanceof net.minecraft.network.play.server.ar var2) ? false : var2.ahY() >= 127.0F || var2.ahZ() >= 127.0F || var2.aia() >= 127.0F;
   }
}
