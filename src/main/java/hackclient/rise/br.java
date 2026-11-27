package hackclient.rise;

import java.util.Set;
import net.minecraft.network.Packet;

final class br extends ahv {
   private final Set<bn> eu;

   br(Packet<?> var1, Set<bn> var2) {
      super(var1);
      this.eu = var2;
   }

   boolean a(bn var1) {
      return this.eu.remove(var1);
   }

   void c(long var1) {
      this.eu.removeIf(var3 -> var3.a(this.getTime(), var1));
   }

   boolean b(bn var1) {
      return this.eu.contains(var1);
   }

   boolean bt() {
      return this.eu.stream().anyMatch(bn::bd);
   }
}
