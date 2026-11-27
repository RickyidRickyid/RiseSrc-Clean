package hackclient.rise;

import java.util.regex.Pattern;
import net.minecraft.network.Packet;

public final class abg extends com.alan.clients.security.a {
   private static final Pattern aAt = Pattern.compile(".*\\$\\{[^}]*}.*");

   public abg() {
      super("Log4J RCE Check", "Someone attempted to utilize the Log4J exploit");
   }

   @Override
   public boolean k(Packet<?> var1) {
      if (var1 instanceof net.minecraft.network.play.server.at var4) {
         String var5 = var4.getSoundName();
         return aAt.matcher(var5).matches();
      } else if (!(var1 instanceof net.minecraft.network.play.server.c var2)) {
         return false;
      } else {
         net.minecraft.util.ba var3 = var2.Ey();
         return aAt.matcher(var3.asc()).matches() || aAt.matcher(var3.getFormattedText()).matches();
      }
   }
}
