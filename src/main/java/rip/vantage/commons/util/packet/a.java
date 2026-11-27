package rip.vantage.commons.util.packet;

import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;
import rip.vantage.commons.packet.api.interfaces.b;

public class a {
   public static String a(b<?> var0, SecretKey var1, IvParameterSpec var2) {
      try {
         String var3 = var0.aKl();
         return rip.vantage.commons.util.encryption.a.a(var3, var1, var2);
      } catch (Exception var4) {
         System.out.println("Failed to encrypt packet, usually this is because Rise doesn't have access to the internet.");
         return "";
      }
   }
}
