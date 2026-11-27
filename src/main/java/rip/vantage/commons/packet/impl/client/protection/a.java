package rip.vantage.commons.packet.impl.client.protection;

import org.json.JSONObject;

public class a extends rip.vantage.commons.packet.api.abstracts.a {
   private final String eSQ;
   private String eSR;

   public a(String var1) {
      super((byte)4);
      this.eSQ = var1;
   }

   public a(JSONObject var1) {
      super((byte)4);
      this.eSQ = var1.getString("a");
      if (var1.has("b")) {
         this.eSR = new b(var1.getString("b")).toString();
      }
   }

   @Override
   public void a(rip.vantage.commons.handler.api.a var1) {
      var1.a(this);
   }

   @Override
   public String aKl() {
      JSONObject var1 = new JSONObject();
      var1.put("a", this.eSQ);
      var1.put("id", this.afr());
      return var1.toString();
   }

   public String sY() {
      return this.eSQ;
   }

   public String aKs() {
      return this.eSR;
   }
}
