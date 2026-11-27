package rip.vantage.commons.util.encryption;

import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;
import java.util.Base64;
import javax.crypto.Cipher;
import javax.crypto.Mac;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;

public final class x {
   public static final int eVe = 32;
   private static final int eVf = 12;
   private static final int eVg = 128;
   private static final byte[] eVh = "rise-ws-v1".getBytes(StandardCharsets.UTF_8);
   private static final SecureRandom eVi = new SecureRandom();

   private x() {
   }

   private static byte[] aLw() {
      return new byte[]{
         56, -48, 104, 40, -91, -6, -24, 25, 54, -74, -18, 6, -86, 27, -110, -17, -16, -31, -91, -123, -38, 22, 6, 118, -76, 48, -47, 125, -44, -62, -98, -39
      };
   }

   public static byte[] aLx() {
      byte[] var0 = new byte[32];
      eVi.nextBytes(var0);
      return var0;
   }

   public static byte[] b(byte[] var0, byte[] var1) {
      byte[] var2 = new byte[var0.length + var1.length];
      System.arraycopy(var0, 0, var2, 0, var0.length);
      System.arraycopy(var1, 0, var2, var0.length, var1.length);
      byte[] var3 = e(var2, aLw());
      byte[] var4 = new byte[eVh.length + 1];
      System.arraycopy(eVh, 0, var4, 0, eVh.length);
      var4[eVh.length] = 1;
      return e(var3, var4);
   }

   public static byte[] c(byte[] var0, byte[] var1) {
      byte[] var2 = new byte[12];
      eVi.nextBytes(var2);
      Cipher var3 = Cipher.getInstance("AES/GCM/NoPadding");
      var3.init(1, new SecretKeySpec(var0, "AES"), new GCMParameterSpec(128, var2));
      byte[] var4 = var3.doFinal(var1);
      byte[] var5 = new byte[12 + var4.length];
      System.arraycopy(var2, 0, var5, 0, 12);
      System.arraycopy(var4, 0, var5, 12, var4.length);
      return var5;
   }

   public static byte[] d(byte[] var0, byte[] var1) {
      if (var1.length < 28) {
         throw new IllegalArgumentException("envelope too short");
      } else {
         Cipher var2 = Cipher.getInstance("AES/GCM/NoPadding");
         var2.init(2, new SecretKeySpec(var0, "AES"), new GCMParameterSpec(128, var1, 0, 12));
         return var2.doFinal(var1, 12, var1.length - 12);
      }
   }

   public static String a(byte[] var0, String var1) {
      return Base64.getEncoder().encodeToString(c(var0, var1.getBytes(StandardCharsets.UTF_8)));
   }

   public static String b(byte[] var0, String var1) {
      return new String(d(var0, Base64.getDecoder().decode(var1)), StandardCharsets.UTF_8);
   }

   private static byte[] e(byte[] var0, byte[] var1) {
      Mac var2 = Mac.getInstance("HmacSHA256");
      var2.init(new SecretKeySpec(var0, "HmacSHA256"));
      return var2.doFinal(var1);
   }
}
