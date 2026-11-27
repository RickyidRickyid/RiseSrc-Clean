package rip.vantage.commons.packet.impl.server.general;

import org.json.JSONObject;
import rip.vantage.commons.handler.api.c;
import rip.vantage.commons.packet.api.abstracts.b;

public class a extends b {
   long eTQ;

   public a() {
      super((byte)0);
      this.eTQ = System.currentTimeMillis();
   }

   public a(JSONObject var1) {
      super((byte)0);
      this.eTQ = var1.getLong("a");
   }

   @Override
   public void a(c var1) {
   }

   @Override
   public String aKl() {
      JSONObject var1 = new JSONObject();
      var1.put("id", this.afr());
      var1.put("a", this.eTQ);
      return var1.toString();
   }

   public long aKS() {
      return this.eTQ;
   }
}
