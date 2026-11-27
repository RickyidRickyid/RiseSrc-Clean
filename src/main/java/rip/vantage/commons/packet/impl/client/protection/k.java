package rip.vantage.commons.packet.impl.client.protection;

import java.util.Base64;
import org.json.JSONObject;

public class k extends rip.vantage.commons.packet.api.abstracts.a {
   private final byte[] eTB;

   public k(byte[] var1) {
      super((byte)32);
      this.eTB = var1;
   }

   @Override
   public void a(rip.vantage.commons.handler.api.a var1) {
   }

   @Override
   public String aKl() {
      JSONObject var1 = new JSONObject();
      var1.put("a", Base64.getEncoder().encodeToString(this.eTB));
      var1.put("id", this.afr());
      return var1.toString();
   }

   public byte[] aKM() {
      return this.eTB;
   }
}
