package rip.vantage.commons.util.encryption;

import java.nio.charset.StandardCharsets;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.Base64;
import javax.crypto.Cipher;

public class w {
   private static final String eVd = "RSA/ECB/PKCS1Padding";

   public static KeyPair aLv() {
      SecureRandom var0 = new SecureRandom();
      KeyPairGenerator var1 = KeyPairGenerator.getInstance("RSA");
      var1.initialize(2048, var0);
      return var1.generateKeyPair();
   }

   public static String aF(String var0, String var1) {
      try {
         byte[] var2 = var0.getBytes();
         byte[] var3 = var1.getBytes();
         PublicKey var4 = KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.getDecoder().decode(var3)));
         Cipher var5 = Cipher.getInstance("RSA/ECB/PKCS1Padding");
         var5.init(1, var4);
         byte[] var6 = Base64.getEncoder().encode(var5.doFinal(var2));
         return new String(var6);
      } catch (Exception var7) {
         return null;
      }
   }

   public static String aG(String var0, String var1) {
      try {
         byte[] var2 = Base64.getDecoder().decode(var0);
         byte[] var3 = var1.getBytes();
         PrivateKey var4 = KeyFactory.getInstance("RSA").generatePrivate(new PKCS8EncodedKeySpec(Base64.getDecoder().decode(var3)));
         Cipher var5 = Cipher.getInstance("RSA/ECB/PKCS1Padding");
         var5.init(2, var4);
         byte[] var6 = var5.doFinal(var2);
         return new String(var6, StandardCharsets.UTF_8);
      } catch (Exception var7) {
         return null;
      }
   }
}
