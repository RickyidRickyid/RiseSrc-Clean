package rip.vantage.commons.packet.impl.server.protection;

import java.util.Base64;
import org.json.JSONObject;

public class g extends rip.vantage.commons.packet.api.abstracts.b {
   private final byte[] eUG;
   private final long eUH;

   public g(byte[] var1, long var2) {
      super((byte)21);
      this.eUG = var1;
      this.eUH = var2;
   }

   public g(JSONObject var1) {
      super((byte)21);
      this.eUG = Base64.getDecoder().decode(var1.getString("a"));
      this.eUH = var1.getLong("b");
   }

   @Override
   public void a(rip.vantage.commons.handler.api.c var1) {
      var1.a(this);
   }

   @Override
   public String aKl() {
      JSONObject var1 = new JSONObject();
      var1.put("a", Base64.getEncoder().encodeToString(this.eUG));
      var1.put("b", this.eUH);
      var1.put("id", this.afr());
      return var1.toString();
   }

   public byte[] aKG() {
      return this.eUG;
   }

   public long nN() {
      return this.eUH;
   }
}
