package hackclient.rise;

import java.net.URI;
import java.net.URISyntaxException;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.ad;
import net.minecraft.network.play.client.ae;

public final class abi extends com.alan.clients.security.a {
   public abi() {
      super("Resource Pack Check", "Server attempted to view files on the computer");
   }

   @Override
   public boolean k(Packet<?> var1) {
      if (var1 instanceof net.minecraft.network.play.server.ce var2) {
         String var3 = var2.getURL();
         String var4 = var2.getHash();
         if (var3.toLowerCase().startsWith("level://")) {
            return this.q(var3, var4);
         }
      }

      return false;
   }

   private boolean q(String var1, String var2) {
      try {
         URI var3 = new URI(var1);
         String var4 = var3.getScheme();
         boolean var5 = "level".equals(var4);
         if (!"http".equals(var4) && !"https".equals(var4) && !var5) {
            throw new URISyntaxException(var1, "Wrong protocol");
         } else {
            var1 = URLDecoder.decode(var1.substring("level://".length()), StandardCharsets.UTF_8.toString());
            if (!var5 || !var1.contains("..") && var1.endsWith("/resources.zip")) {
               return false;
            } else {
               System.out.println("Server tried to access the path: " + var1);
               throw new URISyntaxException(var1, "Invalid levelstorage resource pack path");
            }
         }
      } catch (Exception var6) {
         ahu.n(new ad(var2, ae.dfo));
         return true;
      }
   }
}
