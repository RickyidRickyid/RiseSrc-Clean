package rip.vantage.commons.packet.impl.server.community;

import org.json.JSONObject;

public class c extends rip.vantage.commons.packet.api.abstracts.b {
   private final String eTI;

   public c(String var1) {
      super((byte)6);
      this.eTI = var1;
   }

   public c(JSONObject var1) {
      super((byte)6);
      this.eTI = var1.getString("a");
   }

   @Override
   public void a(rip.vantage.commons.handler.api.c var1) {
      var1.a(this);
   }

   @Override
   public String aKl() {
      JSONObject var1 = new JSONObject();
      var1.put("a", this.eTI);
      var1.put("id", this.afr());
      return var1.toString();
   }

   public String getMessage() {
      return this.eTI;
   }
}
