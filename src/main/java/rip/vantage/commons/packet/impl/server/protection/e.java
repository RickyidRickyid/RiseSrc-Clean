package rip.vantage.commons.packet.impl.server.protection;

import org.json.JSONObject;

public class e extends rip.vantage.commons.packet.api.abstracts.b {
   private final String eUD;
   private final int eUE;

   public e(String var1, int var2) {
      super((byte)3);
      this.eUD = var1;
      this.eUE = var2;
   }

   public e(JSONObject var1) {
      super((byte)3);
      this.eUD = var1.getString("a");
      this.eUE = var1.getInt("b");
   }

   @Override
   public void a(rip.vantage.commons.handler.api.c var1) {
      var1.a(this);
   }

   @Override
   public String aKl() {
      JSONObject var1 = new JSONObject();
      var1.put("a", this.eUD);
      var1.put("b", this.eUE);
      var1.put("id", this.afr());
      return var1.toString();
   }

   public String getIp() {
      return this.eUD;
   }

   public int getPort() {
      return this.eUE;
   }
}
