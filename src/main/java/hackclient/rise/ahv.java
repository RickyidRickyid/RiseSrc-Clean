package hackclient.rise;

import net.minecraft.network.Packet;

public class ahv {
   private final Packet<?> aQC;
   private final long aQD;

   public ahv(Packet<?> var1, long var2) {
      this.aQC = var1;
      this.aQD = var2;
   }

   public ahv(Packet<?> var1) {
      this.aQC = var1;
      this.aQD = System.currentTimeMillis();
   }

   public Packet<?> ds() {
      return this.aQC;
   }

   public long getTime() {
      return this.aQD;
   }
}
