package hackclient.rise;

import io.netty.buffer.Unpooled;
import java.util.Collection;
import java.util.HashSet;
import net.minecraft.network.Packet;
import net.minecraft.network.ak;
import net.minecraft.network.play.client.ab;

public class Disabler_TestMode extends aks<DisablerModule> {
   private final rip.vantage.commons.util.time.a yP = new rip.vantage.commons.util.time.a();
   private final Collection<Packet<?>> yQ = new HashSet<>();
   @EventLink
   public final dk<Event_fj> yR = var1x -> {
      if (var1x.ds() instanceof ab var3) {
         var3.e(this.b("eyser", false));
      }
   };

   public Disabler_TestMode(String var1, DisablerModule var2) {
      super(var1, var2);
   }

   private ak b(String var1, boolean var2) {
      return var2 ? new ak(Unpooled.buffer()).eV(var1) : new ak(Unpooled.wrappedBuffer(var1.getBytes()));
   }
}
