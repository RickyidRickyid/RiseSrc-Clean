package hackclient.rise;

import net.minecraft.network.Packet;

public final class abj extends com.alan.clients.security.a {
   public abj() {
      super("Large Teleport", "Detects ridiculous teleports");
   }

   @Override
   public boolean k(Packet<?> var1) {
      return !(var1 instanceof net.minecraft.network.play.server.i var2)
         ? false
         : Math.abs(var2.x) > 1.0E9 || Math.abs(var2.y) > 1.0E9 || Math.abs(var2.z) > 1.0E9;
   }
}
