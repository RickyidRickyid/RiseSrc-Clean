package hackclient.rise;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import lombok.Generated;

public final class b {
   public final Map<UUID, m> M = new ConcurrentHashMap<>();
   private final n N = new n();
   private final c O = new c();

   public b() {
      l.U();
   }

   public void F() {
      for (m var2 : this.M.values()) {
         if (net.minecraft.client.d.BL().bkd.dGo.contains(var2.Y())) {
            var2.F();
         } else {
            this.N.a(var2.Y().UX());
         }
      }
   }

   @Generated
   public Map<UUID, m> G() {
      return this.M;
   }

   @Generated
   public n H() {
      return this.N;
   }

   @Generated
   public c I() {
      return this.O;
   }
}
