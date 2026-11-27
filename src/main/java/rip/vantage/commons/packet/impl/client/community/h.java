package rip.vantage.commons.packet.impl.client.community;

import org.json.JSONObject;

public class h extends rip.vantage.commons.packet.api.abstracts.a {
   private final String eSK;
   private final int eSL;
   private final int eSM;
   private final int eSN;
   private final String eSO;
   private final String eSP;

   public h(String var1, int var2, int var3, int var4, String var5, String var6) {
      super((byte)9);
      this.eSK = var1;
      this.eSL = var2;
      this.eSM = var3;
      this.eSN = var4;
      this.eSO = var5;
      this.eSP = var6;
   }

   public h(JSONObject var1) {
      super((byte)9);
      this.eSK = var1.getString("a");
      this.eSL = var1.getInt("b");
      this.eSM = var1.getInt("c");
      this.eSN = var1.getInt("d");
      this.eSO = var1.getString("e");
      this.eSP = var1.getString("f");
   }

   @Override
   public void a(rip.vantage.commons.handler.api.a var1) {
      var1.a(this);
   }

   @Override
   public String aKl() {
      JSONObject var1 = new JSONObject();
      var1.put("a", this.eSK);
      var1.put("b", this.eSL);
      var1.put("c", this.eSM);
      var1.put("d", this.eSN);
      var1.put("e", this.eSO);
      var1.put("f", this.eSP);
      var1.put("id", this.afr());
      return var1.toString();
   }

   public String getMessage() {
      return this.eSK;
   }
}
