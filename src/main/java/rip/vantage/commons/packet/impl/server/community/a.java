package rip.vantage.commons.packet.impl.server.community;

import org.json.JSONArray;
import org.json.JSONObject;

public class a extends rip.vantage.commons.packet.api.abstracts.b {
   private JSONArray eTC;
   private JSONArray eTD;
   private final String eTE;

   public a(JSONObject var1) {
      super((byte)11);

      try {
         this.eTC = var1.getJSONArray("a");
      } catch (Exception var4) {
         this.eTC = new JSONArray();
      }

      try {
         this.eTD = var1.getJSONArray("b");
      } catch (Exception var3) {
         this.eTD = new JSONArray();
      }

      this.eTE = var1.getString("c");
   }

   @Override
   public void a(rip.vantage.commons.handler.api.c var1) {
      var1.a(this);
   }

   @Override
   public String aKl() {
      JSONObject var1 = new JSONObject();
      var1.put("a", this.eTC);
      var1.put("b", this.eTD);
      var1.put("c", this.eTE);
      var1.put("id", this.afr());
      return var1.toString();
   }

   public JSONArray aKN() {
      return this.eTC;
   }

   public JSONArray aKO() {
      return this.eTD;
   }

   public String getType() {
      return this.eTE;
   }
}
