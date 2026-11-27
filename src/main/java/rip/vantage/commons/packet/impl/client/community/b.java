package rip.vantage.commons.packet.impl.client.community;

import org.json.JSONObject;

public class b extends rip.vantage.commons.packet.api.abstracts.a {
   private final String eSu;
   private static final String eSv = "63d0f9bc46ca6bf7ad9572b7";

   public b(String var1) {
      super((byte)4);
      this.eSu = var1;
   }

   public b(JSONObject var1) {
      super((byte)4);
      this.eSu = var1.getString("a");
   }

   @Override
   public void a(rip.vantage.commons.handler.api.a var1) {
      var1.a(this);
   }

   @Override
   public String aKl() {
      JSONObject var1 = new JSONObject();
      var1.put("a", this.eSu);
      var1.put("b", "63d0f9bc46ca6bf7ad9572b7");
      var1.put("id", this.afr());
      return var1.toString();
   }

   public String getMessage() {
      return this.eSu;
   }
}
