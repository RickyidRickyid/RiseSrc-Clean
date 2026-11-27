package rip.vantage.commons.packet.impl.client.community;

import org.json.JSONObject;

public class f extends rip.vantage.commons.packet.api.abstracts.a {
   private final String eSI;

   public f(String var1) {
      super((byte)5);
      this.eSI = var1;
   }

   public f(JSONObject var1) {
      super((byte)5);
      this.eSI = var1.getString("a");
   }

   @Override
   public void a(rip.vantage.commons.handler.api.a var1) {
      var1.a(this);
   }

   @Override
   public String aKl() {
      JSONObject var1 = new JSONObject();
      var1.put("a", this.eSI);
      var1.put("id", this.afr());
      return var1.toString();
   }

   public String aKr() {
      return this.eSI;
   }
}
