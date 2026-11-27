package rip.vantage.commons.packet.impl.client.community;

import org.json.JSONObject;

public class g extends rip.vantage.commons.packet.api.abstracts.a {
   private final String eSJ;

   public g(String var1) {
      super((byte)6);
      this.eSJ = var1;
   }

   public g(JSONObject var1) {
      super((byte)6);
      this.eSJ = var1.getString("a");
   }

   @Override
   public void a(rip.vantage.commons.handler.api.a var1) {
      var1.a(this);
   }

   @Override
   public String aKl() {
      JSONObject var1 = new JSONObject();
      var1.put("a", this.eSJ);
      var1.put("id", this.afr());
      return var1.toString();
   }

   public String getMessage() {
      return this.eSJ;
   }
}
