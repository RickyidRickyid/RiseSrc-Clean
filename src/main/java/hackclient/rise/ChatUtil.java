package hackclient.rise;

import lombok.Generated;
import net.minecraft.util.s;

public final class ChatUtil implements aeh {
   public static void b(Object var0, Object... var1) {
      if (aHu.bki != null) {
         String var2 = String.format(aho.cf(var0.toString()), var1);
         aHu.bki.a(new s(getPrefix() + var2));
         System.out.println(var0);
      }
   }

   public static void c(Object var0, Object... var1) {
   }

   public static void d(Object var0, Object... var1) {
      if (aHu.bki != null) {
         String var2 = var1 != null && var1.length != 0 ? String.format(var0.toString(), var1) : var0.toString();
         aHu.bki.a(new s(var2));
      }
   }

   public static void i(Object var0) {
      if (aHu.bki != null) {
         ahu.m(new net.minecraft.network.play.client.b(var0.toString()));
      }
   }

   public static String getPrefix() {
      return a.b + " » ";
   }

   @Generated
   private ChatUtil() {
      throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
   }
}
