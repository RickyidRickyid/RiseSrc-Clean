package rip.vantage.commons.packet.impl.server.protection;

import org.json.JSONObject;

public class a extends rip.vantage.commons.packet.api.abstracts.b {
   private final String eUd;
   private final String eUe;
   private final String eUf;
   private final String eUg;
   private String eSR;

   public a(String var1, String var2, String var3, String var4) {
      super((byte)4);
      this.eUd = var1;
      this.eUe = var2;
      this.eUf = var3;
      this.eUg = var4;
   }

   public a(JSONObject var1) {
      super((byte)4);
      this.eUd = var1.getString("a");
      this.eUe = var1.getString("b");
      this.eUf = var1.getString("c");
      this.eUg = var1.getString("d");
      if (var1.has("e")) {
         this.eSR = new rip.vantage.commons.packet.impl.client.protection.b(var1.getString("e")).toString();
      }
   }

   @Override
   public void a(rip.vantage.commons.handler.api.c var1) {
      var1.a(this);
   }

   @Override
   public String aKl() {
      JSONObject var1 = new JSONObject();
      var1.put("a", this.eUd);
      var1.put("b", this.eUe);
      var1.put("c", this.eUf);
      var1.put("d", this.eUg);
      var1.put("id", this.afr());
      return var1.toString();
   }

   public String bX() {
      return this.eUd;
   }

   public String sR() {
      return this.eUe;
   }

   public String sS() {
      return this.eUf;
   }

   public String sY() {
      return this.eUg;
   }

   public String aKs() {
      return this.eSR;
   }
}
