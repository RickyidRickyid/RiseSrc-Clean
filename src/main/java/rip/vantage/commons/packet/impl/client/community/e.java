package rip.vantage.commons.packet.impl.client.community;

import org.json.JSONObject;

public final class e extends rip.vantage.commons.packet.api.abstracts.a {
   public static final byte eSB = 31;
   private final String eSC;
   private final String eSD;
   private final int eSE;
   private final int eSF;
   private final String eSG;
   private final boolean eSH;

   public e(String var1, String var2, int var3, int var4, String var5, boolean var6) {
      super((byte)31);
      this.eSC = var1;
      this.eSD = var2;
      this.eSE = var3;
      this.eSF = var4;
      this.eSG = var5;
      this.eSH = var6;
   }

   public e(JSONObject var1) {
      super((byte)31);
      this.eSC = var1.getString("a");
      this.eSD = var1.getString("b");
      this.eSE = var1.getInt("c");
      this.eSF = var1.getInt("d");
      this.eSG = var1.optString("e", "");
      this.eSH = var1.optBoolean("f", false);
   }

   @Override
   public void a(rip.vantage.commons.handler.api.a var1) {
      var1.a(this);
   }

   @Override
   public String aKl() {
      JSONObject var1 = new JSONObject();
      var1.put("a", this.eSC);
      var1.put("b", this.eSD);
      var1.put("c", this.eSE);
      var1.put("d", this.eSF);
      var1.put("e", this.eSG);
      var1.put("f", this.eSH);
      var1.put("id", this.afr());
      return var1.toString();
   }

   public String bX() {
      return this.eSC;
   }

   public String aKo() {
      return this.eSD;
   }

   public int aKp() {
      return this.eSE;
   }

   public int getAmount() {
      return this.eSF;
   }

   public String sZ() {
      return this.eSG;
   }

   public boolean aKq() {
      return this.eSH;
   }
}
