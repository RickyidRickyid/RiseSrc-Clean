package hackclient.rise;

import com.alan.clients.script.api.NetworkAPI;
import java.util.Arrays;
import lombok.Generated;
import net.minecraft.network.Packet;

public final class ahu implements aeh {
   private static net.minecraft.client.network.h vt() {
      return aHu != null ? aHu.BG() : null;
   }

   public static void m(Packet<?> var0) {
      net.minecraft.client.network.h var1 = vt();
      if (var1 != null && var0 != null) {
         var1.u(var0);
      }
   }

   public static void n(Packet<?> var0) {
      net.minecraft.client.network.h var1 = vt();
      if (var1 != null && var0 != null) {
         var1.v(var0);
      }
   }

   public static void o(Packet<?> var0) {
      if (var0 == null) {
         System.out.println("Packet is null");
      } else {
         net.minecraft.client.network.h var1 = vt();
         if (var1 != null) {
            if (t(var0)) {
               var1.u(var0);
            } else {
               var1.w(var0);
            }
         }
      }
   }

   public static void p(Packet<?> var0) {
      net.minecraft.client.network.h var1 = vt();
      if (var1 != null && var0 != null) {
         if (t(var0)) {
            var1.v(var0);
         } else {
            var1.x(var0);
         }
      }
   }

   public static void q(Packet<?> var0) {
      net.minecraft.client.network.h var1 = vt();
      if (var1 != null && var0 != null) {
         var1.w(var0);
      }
   }

   public static void r(Packet<?> var0) {
      net.minecraft.client.network.h var1 = vt();
      if (var1 != null && var0 != null) {
         var1.x(var0);
      }
   }

   public static boolean s(Packet<?> var0) {
      return !t(var0);
   }

   public static boolean t(Packet<?> var0) {
      return Arrays.stream(NetworkAPI.serverbound).anyMatch(var1 -> var1 == var0.getClass());
   }

   public static void j(Event_fi var0) {
      if (!aHu.bki.cvw) {
      }
   }

   @Generated
   private ahu() {
      throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
   }
}
