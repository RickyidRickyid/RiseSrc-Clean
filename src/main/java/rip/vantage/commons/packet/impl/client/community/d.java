package rip.vantage.commons.packet.impl.client.community;

import org.json.JSONObject;

public final class d extends rip.vantage.commons.packet.api.abstracts.a {
   public static final byte eSx = 33;
   private final String eSy;
   private final String eSz;
   private final String eSA;

   public d(String var1, String var2, String var3) {
      super((byte)33);
      this.eSy = var1;
      this.eSz = var2;
      this.eSA = var3;
   }

   public d(JSONObject var1) {
      super((byte)33);
      this.eSy = var1.getString("a");
      this.eSz = var1.getString("b");
      this.eSA = var1.optString("c", "");
   }

   @Override
   public void a(rip.vantage.commons.handler.api.a var1) {
      var1.a(this);
   }

   @Override
   public String aKl() {
      JSONObject var1 = new JSONObject();
      var1.put("a", this.eSy);
      var1.put("b", this.eSz);
      var1.put("c", this.eSA);
      var1.put("id", this.afr());
      return var1.toString();
   }

   public String bX() {
      return this.eSy;
   }

   public String aKn() {
      return this.eSz;
   }

   public String nK() {
      return this.eSA;
   }
}
