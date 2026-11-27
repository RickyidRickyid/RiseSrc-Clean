package rip.vantage.commons.packet.impl.server.protection;

import java.util.Arrays;
import java.util.Base64;
import org.json.JSONObject;

public final class d extends rip.vantage.commons.packet.api.abstracts.b {
   public static final byte eUw = 34;
   public static final int eUx = 1;
   public static final int eUy = 64;
   public static final int eUz = 4096;
   private final int eUA;
   private final byte[] eUB;
   private final byte[] eUC;

   public d(byte[] var1, byte[] var2) {
      this(1, var1, var2);
   }

   private d(int var1, byte[] var2, byte[] var3) {
      super((byte)34);
      if (var1 != 1) {
         throw new IllegalArgumentException("unsupported JDK unlock protocol version: " + var1);
      } else if (var2 == null || var2.length == 0 || var2.length > 4096) {
         throw new IllegalArgumentException("capability must contain 1-4096 bytes");
      } else if (var3 != null && var3.length == 64) {
         this.eUA = var1;
         this.eUB = Arrays.copyOf(var2, var2.length);
         this.eUC = Arrays.copyOf(var3, var3.length);
      } else {
         throw new IllegalArgumentException("Ed25519 signature must be exactly 64 bytes");
      }
   }

   public d(JSONObject var1) {
      this(var1.getInt("v"), a(var1, "a"), a(var1, "b"));
   }

   @Override
   public void a(rip.vantage.commons.handler.api.c var1) {
      var1.a(this);
   }

   @Override
   public String aKl() {
      JSONObject var1 = new JSONObject();
      var1.put("v", this.eUA);
      var1.put("a", Base64.getEncoder().encodeToString(this.eUB));
      var1.put("b", Base64.getEncoder().encodeToString(this.eUC));
      var1.put("id", this.afr());
      return var1.toString();
   }

   public int aKF() {
      return this.eUA;
   }

   public byte[] aLp() {
      return Arrays.copyOf(this.eUB, this.eUB.length);
   }

   public byte[] aLq() {
      return Arrays.copyOf(this.eUC, this.eUC.length);
   }

   private static byte[] a(JSONObject var0, String var1) {
      try {
         return Base64.getDecoder().decode(var0.getString(var1));
      } catch (IllegalArgumentException var3) {
         throw new IllegalArgumentException("invalid base64 field: " + var1, var3);
      }
   }
}
