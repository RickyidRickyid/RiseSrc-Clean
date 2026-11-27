package rip.vantage.commons.packet.impl.server.monitoring;

import org.json.JSONObject;

public class h extends rip.vantage.commons.packet.api.abstracts.b {
   private final String eUb;

   public h(String var1) {
      super((byte)23);
      this.eUb = var1;
   }

   public h(JSONObject var1) {
      super((byte)23);
      this.eUb = var1.getString("a");
   }

   @Override
   public void a(rip.vantage.commons.handler.api.c var1) {
      var1.a(this);
   }

   @Override
   public String aKl() {
      JSONObject var1 = new JSONObject();
      var1.put("a", this.eUb);
      var1.put("id", this.afr());
      return var1.toString();
   }

   public String akn() {
      return this.eUb;
   }
}
