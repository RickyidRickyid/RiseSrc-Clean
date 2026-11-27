package rip.vantage.commons.packet.impl.client.protection;

import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Base64;
import org.json.JSONObject;

public final class j extends rip.vantage.commons.packet.api.abstracts.a {
   public static final byte eTn = 34;
   public static final int eTo = 1;
   public static final int eTp = 32;
   public static final int eTq = 32;
   public static final int eTr = 32;
   public static final int eTs = 64;
   private final int eTt;
   private final byte[] eTu;
   private final byte[] eTv;
   private final String eTw;
   private final byte[] eTx;

   public j(byte[] var1, byte[] var2, String var3, byte[] var4) {
      this(1, var1, var2, var3, var4);
   }

   private j(int var1, byte[] var2, byte[] var3, String var4, byte[] var5) {
      super((byte)34);
      kD(var1);
      a("challenge", var2, 32);
      a("clientPublicKey", var3, 32);
      ki(var4);
      a("hwidHash", var5, 32);
      this.eTt = var1;
      this.eTu = Arrays.copyOf(var2, var2.length);
      this.eTv = Arrays.copyOf(var3, var3.length);
      this.eTw = var4;
      this.eTx = Arrays.copyOf(var5, var5.length);
   }

   public j(JSONObject var1) {
      this(var1.getInt("v"), a(var1, "a"), a(var1, "b"), var1.getString("c"), a(var1, "d"));
   }

   @Override
   public void a(rip.vantage.commons.handler.api.a var1) {
      var1.a(this);
   }

   @Override
   public String aKl() {
      JSONObject var1 = new JSONObject();
      var1.put("v", this.eTt);
      var1.put("a", Base64.getEncoder().encodeToString(this.eTu));
      var1.put("b", Base64.getEncoder().encodeToString(this.eTv));
      var1.put("c", this.eTw);
      var1.put("d", Base64.getEncoder().encodeToString(this.eTx));
      var1.put("id", this.afr());
      return var1.toString();
   }

   public int aKF() {
      return this.eTt;
   }

   public byte[] aKG() {
      return Arrays.copyOf(this.eTu, this.eTu.length);
   }

   public byte[] aKH() {
      return Arrays.copyOf(this.eTv, this.eTv.length);
   }

   public String aKI() {
      return this.eTw;
   }

   public byte[] aKJ() {
      return Arrays.copyOf(this.eTx, this.eTx.length);
   }

   private static byte[] a(JSONObject var0, String var1) {
      try {
         return Base64.getDecoder().decode(var0.getString(var1));
      } catch (IllegalArgumentException var3) {
         throw new IllegalArgumentException("invalid base64 field: " + var1, var3);
      }
   }

   private static void kD(int var0) {
      if (var0 != 1) {
         throw new IllegalArgumentException("unsupported JDK unlock protocol version: " + var0);
      }
   }

   private static void a(String var0, byte[] var1, int var2) {
      if (var1 == null || var1.length != var2) {
         throw new IllegalArgumentException(var0 + " must be exactly " + var2 + " bytes");
      }
   }

   private static void ki(String var0) {
      if (var0 != null && !var0.isEmpty()) {
         if (var0.getBytes(StandardCharsets.UTF_8).length > 64) {
            throw new IllegalArgumentException("buildId exceeds 64 UTF-8 bytes");
         }
      } else {
         throw new IllegalArgumentException("buildId must not be empty");
      }
   }
}
