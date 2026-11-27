package rip.vantage.commons.packet.impl.server.protection;

import org.json.JSONObject;

public class f extends rip.vantage.commons.packet.api.abstracts.b {
   private final String eUF;

   public f(String var1) {
      super((byte)2);
      this.eUF = var1;
   }

   public f(JSONObject var1) {
      super((byte)2);
      this.eUF = var1.getString("a");
   }

   @Override
   public void a(rip.vantage.commons.handler.api.c var1) {
      var1.a(this);
   }

   @Override
   public String aKl() {
      JSONObject var1 = new JSONObject();
      var1.put("a", this.eUF);
      var1.put("id", this.afr());
      return var1.toString();
   }

   public String aKx() {
      return this.eUF;
   }
}
