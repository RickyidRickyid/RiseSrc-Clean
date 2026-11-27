package rip.vantage.commons.util.encryption;

import java.nio.charset.StandardCharsets;
import java.util.Base64;

public class u {
   private static final String eVb = "かふぎんぁふふぃふにいかじざ";

   public static String kk(String var0) {
      byte[] var1 = "かふぎんぁふふぃふにいかじざ".getBytes(StandardCharsets.UTF_8);
      byte[] var2 = var0.getBytes(StandardCharsets.UTF_8);
      byte[] var3 = new byte[var2.length];

      for (int var4 = 0; var4 < var2.length; var4++) {
         var3[var4] = (byte)(var2[var4] ^ var1[var4 % var1.length]);
      }

      return Base64.getEncoder().encodeToString(var3);
   }

   public static String kl(String var0) {
      byte[] var1 = "かふぎんぁふふぃふにいかじざ".getBytes(StandardCharsets.UTF_8);
      byte[] var2 = Base64.getDecoder().decode(var0);
      byte[] var3 = new byte[var2.length];

      for (int var4 = 0; var4 < var2.length; var4++) {
         var3[var4] = (byte)(var2[var4] ^ var1[var4 % var1.length]);
      }

      return new String(var3, StandardCharsets.UTF_8);
   }
}
