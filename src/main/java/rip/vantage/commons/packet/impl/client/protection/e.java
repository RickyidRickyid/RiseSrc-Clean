package rip.vantage.commons.packet.impl.client.protection;

import org.json.JSONObject;

public class e extends rip.vantage.commons.packet.api.abstracts.a {
   private final String eTa;

   public e(String var1) {
      super((byte)2);
      this.eTa = var1;
   }

   public e(JSONObject var1) {
      super((byte)2);
      this.eTa = var1.getString("a");
   }

   @Override
   public void a(rip.vantage.commons.handler.api.a var1) {
      var1.a(this);
   }

   @Override
   public String aKl() {
      JSONObject var1 = new JSONObject();
      var1.put("a", this.eTa);
      var1.put("id", this.afr());
      return var1.toString();
   }

   public String aKx() {
      return this.eTa;
   }
}
