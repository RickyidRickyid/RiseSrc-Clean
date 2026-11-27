package rip.vantage.commons.packet.impl.client.community;

import org.json.JSONObject;

public class a extends rip.vantage.commons.packet.api.abstracts.a {
   public a() {
      super((byte)11);
   }

   @Override
   public void a(rip.vantage.commons.handler.api.a var1) {
      var1.a(this);
   }

   @Override
   public String aKl() {
      JSONObject var1 = new JSONObject();
      var1.put("id", this.afr());
      return var1.toString();
   }
}
