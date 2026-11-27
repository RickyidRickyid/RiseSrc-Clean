package hackclient.rise;

import lombok.Generated;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.v;
import net.minecraft.network.play.server.x;
import net.minecraft.network.play.server.y;

public final class o {
   public static boolean b(Packet<?> var0) {
      return var0 instanceof v;
   }

   public static boolean c(Packet<?> var0) {
      return var0 instanceof y || var0 instanceof x;
   }

   @Generated
   private o() {
      throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
   }
}
