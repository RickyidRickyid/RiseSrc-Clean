package rip.vantage.commons.packet.impl.server.community;

import org.json.JSONObject;

public class e extends rip.vantage.commons.packet.api.abstracts.b {
   private final boolean eTO;
   private final boolean eTP;

   public e(boolean var1, boolean var2) {
      super((byte)10);
      this.eTO = var1;
      this.eTP = var2;
   }

   public e(JSONObject var1) {
      super((byte)10);
      this.eTO = var1.getBoolean("a");
      this.eTP = var1.getBoolean("b");
   }

   @Override
   public void a(rip.vantage.commons.handler.api.c var1) {
      var1.a(this);
   }

   @Override
   public String aKl() {
      JSONObject var1 = new JSONObject();
      var1.put("id", this.afr());
      return var1.toString();
   }

   public boolean aKQ() {
      return this.eTO;
   }

   public boolean aKR() {
      return this.eTP;
   }
}
