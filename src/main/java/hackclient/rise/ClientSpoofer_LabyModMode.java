package hackclient.rise;

import io.netty.buffer.Unpooled;
import net.minecraft.network.Packet;
import net.minecraft.network.ak;
import net.minecraft.network.play.client.ab;

public class ClientSpoofer_LabyModMode extends aks<ClientSpooferModule> {
   final StringValue acj = new StringValue("Spoofed Version, Latest would be preferred", this, "4.2.31");
   @EventLink
   public final dk<Event_fj> ack = var1x -> {
      Packet var2x = var1x.ds();
      if (var2x instanceof ab) {
         sy var3 = new sy(this);
         var1x.cF();

         for (aki var5 : var3) {
            ak var6 = new ak(Unpooled.buffer());
            if ((Boolean)var5.wW()) {
               var6.eV((String)var5.wV());
            } else {
               var6.writeBytes(((String)var5.wV()).getBytes());
            }

            ab var7 = new ab((String)var5.wU(), var6);
            ahu.n(var7);
         }
      }
   };

   public ClientSpoofer_LabyModMode(String var1, ClientSpooferModule var2) {
      super(var1, var2);
   }
}
