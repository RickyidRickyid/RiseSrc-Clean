package rip.vantage.commons.util.encryption;

import java.security.SecureRandom;
import java.util.Base64;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;

public class a {
   public static SecretKey aLs() {
      KeyGenerator var0 = KeyGenerator.getInstance("AES");
      var0.init(256);
      return var0.generateKey();
   }

   public static SecretKeySpec kj(String var0) {
      SecureRandom var1 = SecureRandom.getInstanceStrong();
      byte[] var2 = new byte[100];
      var1.nextBytes(var2);
      SecretKeyFactory var3 = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");
      PBEKeySpec var4 = new PBEKeySpec(var0.toCharArray(), var2, 65536, 256);
      return new SecretKeySpec(var3.generateSecret(var4).getEncoded(), "AES");
   }

   public static IvParameterSpec aLt() {
      byte[] var0 = new byte[16];
      new SecureRandom().nextBytes(var0);
      return new IvParameterSpec(var0);
   }

   public static String a(String var0, SecretKey var1, IvParameterSpec var2) {
      Cipher var3 = Cipher.getInstance("AES/CBC/PKCS5Padding");
      var3.init(1, var1, var2);
      byte[] var4 = var3.doFinal(var0.getBytes());
      return Base64.getEncoder().encodeToString(var4);
   }

   public static String b(String var0, SecretKey var1, IvParameterSpec var2) {
      Cipher var3 = Cipher.getInstance("AES/CBC/PKCS5Padding");
      var3.init(2, var1, var2);
      byte[] var4 = var3.doFinal(Base64.getDecoder().decode(var0));
      return new String(var4);
   }
}
