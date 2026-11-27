package rip.vantage.commons.packet.impl.client.protection;

import org.json.JSONObject;

public class d extends rip.vantage.commons.packet.api.abstracts.a {
   private final String eSX;
   private final int eSY;
   private final String eSZ;

   public d(String var1, int var2, String var3) {
      super((byte)3);
      this.eSX = var1;
      this.eSY = var2;
      this.eSZ = var3;
   }

   public d(JSONObject var1) {
      super((byte)3);
      this.eSX = var1.getString("a");
      this.eSY = var1.getInt("b");
      this.eSZ = var1.getString("c");
   }

   @Override
   public void a(rip.vantage.commons.handler.api.a var1) {
      var1.a(this);
   }

   @Override
   public String aKl() {
      JSONObject var1 = new JSONObject();
      var1.put("a", this.eSX);
      var1.put("b", this.eSY);
      var1.put("c", this.eSZ);
      var1.put("id", this.afr());
      return var1.toString();
   }

   public String getIp() {
      return this.eSX;
   }

   public int getPort() {
      return this.eSY;
   }
}
