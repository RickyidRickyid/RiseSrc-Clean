package hackclient.rise;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.network.Packet;

public class bw extends am {
   private Map<Integer, cd> gk = new HashMap<>();
   private final Map<Class<? extends Packet<?>>, cc> gl = new HashMap<>();
   @EventLink
   public final dk<Event_fi> gm = var1 -> {
      if (!var1.isCancelled()) {
         Packet var2 = var1.ds();
         cc var3 = this.gl.get(var2.getClass());
         if (var3 != null) {
            Map var4 = var3.a(var2, this.gk);
            if (var4 != null) {
               this.gk = var4;
            }
         }
      }
   };

   @Override
   public void aT() {
      for (cc var4 : cc.values()) {
         this.gl.put(var4.ce(), var4);
      }
   }

   public cd i(int var1) {
      return this.gk.get(var1);
   }
}
