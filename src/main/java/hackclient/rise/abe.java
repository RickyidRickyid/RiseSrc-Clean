package hackclient.rise;

import net.minecraft.network.Packet;

public final class abe extends com.alan.clients.security.a {
   public abe() {
      super("Demo Check", "Server attempted to prevent gameplay with a demo screen");
   }

   @Override
   public boolean k(Packet<?> var1) {
      return !(var1 instanceof net.minecraft.network.play.server.av var2) ? false : var2.getGameState() == 5 && var2.aih() == 0.0F;
   }
}
