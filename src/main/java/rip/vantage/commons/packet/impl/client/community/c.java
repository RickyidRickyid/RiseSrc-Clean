package rip.vantage.commons.packet.impl.client.community;

import org.json.JSONObject;

public class c extends rip.vantage.commons.packet.api.abstracts.a {
   private final String eSw;

   public c(String var1) {
      super((byte)10);
      this.eSw = var1;
   }

   public c(JSONObject var1) {
      super((byte)10);
      this.eSw = var1.getString("a");
   }

   @Override
   public void a(rip.vantage.commons.handler.api.a var1) {
      var1.a(this);
   }

   @Override
   public String aKl() {
      JSONObject var1 = new JSONObject();
      var1.put("a", this.eSw);
      var1.put("id", this.afr());
      return var1.toString();
   }

   public String aKm() {
      return this.eSw;
   }
}
