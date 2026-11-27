package rip.vantage.commons.packet.impl.server.protection;

import java.util.Base64;
import org.json.JSONObject;

public class h extends rip.vantage.commons.packet.api.abstracts.b {
   private final byte[] eUI;

   public h(JSONObject var1) {
      super((byte)32);
      this.eUI = Base64.getDecoder().decode(var1.optString("a", ""));
   }

   @Override
   public void a(rip.vantage.commons.handler.api.c var1) {
      var1.a(this);
   }

   @Override
   public String aKl() {
      JSONObject var1 = new JSONObject();
      var1.put("a", Base64.getEncoder().encodeToString(this.eUI));
      var1.put("id", this.afr());
      return var1.toString();
   }

   public byte[] aLr() {
      return this.eUI;
   }
}
