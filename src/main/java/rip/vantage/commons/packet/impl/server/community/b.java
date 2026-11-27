package rip.vantage.commons.packet.impl.server.community;

import org.json.JSONObject;

public class b extends rip.vantage.commons.packet.api.abstracts.b {
   private final String eTF;
   private final int eTG;
   private final String eTH;

   public b(String var1, int var2, String var3) {
      super((byte)4);
      this.eTF = var1;
      this.eTG = var2;
      this.eTH = var3;
   }

   public b(JSONObject var1) {
      super((byte)4);
      this.eTF = var1.getString("a");
      this.eTG = var1.getInt("b");
      this.eTH = var1.getString("c");
   }

   @Override
   public void a(rip.vantage.commons.handler.api.c var1) {
      var1.a(this);
   }

   @Override
   public String aKl() {
      JSONObject var1 = new JSONObject();
      var1.put("a", this.eTF);
      var1.put("b", this.eTG);
      var1.put("c", this.eTH);
      var1.put("id", this.afr());
      return var1.toString();
   }

   public String getAuthor() {
      return this.eTF;
   }

   public int aKw() {
      return this.eTG;
   }

   public String getMessage() {
      return this.eTH;
   }
}
