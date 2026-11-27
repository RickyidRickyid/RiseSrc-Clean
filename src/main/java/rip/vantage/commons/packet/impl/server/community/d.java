package rip.vantage.commons.packet.impl.server.community;

import org.json.JSONObject;

public class d extends rip.vantage.commons.packet.api.abstracts.b {
   private final String eTJ;
   private final int eTK;
   private final int eTL;
   private final int eTM;
   private final String eTN;

   public d(String var1, int var2, int var3, int var4, String var5) {
      super((byte)9);
      this.eTJ = var1;
      this.eTK = var2;
      this.eTL = var3;
      this.eTM = var4;
      this.eTN = var5;
   }

   public d(JSONObject var1) {
      super((byte)9);
      this.eTJ = var1.getString("a");
      this.eTK = var1.getInt("b");
      this.eTL = var1.getInt("c");
      this.eTM = var1.getInt("d");
      this.eTN = var1.getString("e");
   }

   @Override
   public void a(rip.vantage.commons.handler.api.c var1) {
      var1.a(this);
   }

   @Override
   public String aKl() {
      JSONObject var1 = new JSONObject();
      var1.put("a", this.eTJ);
      var1.put("id", this.afr());
      return var1.toString();
   }

   public String getMessage() {
      return this.eTJ;
   }

   public int getFadeInTime() {
      return this.eTK;
   }

   public int getDisplayTime() {
      return this.eTL;
   }

   public int getFadeOutTime() {
      return this.eTM;
   }

   public String aKP() {
      return this.eTN;
   }
}
