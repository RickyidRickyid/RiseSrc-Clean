package rip.vantage.commons.packet.impl.server.protection;

import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

public class c extends rip.vantage.commons.packet.api.abstracts.b {
   private final List<rip.vantage.commons.packet.impl.client.protection.g> eUu;
   private final int eUv;

   public c(List<rip.vantage.commons.packet.impl.client.protection.g> var1, int var2) {
      super((byte)7);
      this.eUu = var1;
      this.eUv = var2;
   }

   public c(JSONObject var1) {
      super((byte)7);
      JSONArray var2 = var1.getJSONArray("a");
      ArrayList var3 = new ArrayList();

      for (int var4 = 0; var4 < var2.length(); var4++) {
         JSONObject var5 = var2.getJSONObject(var4);
         var3.add(new rip.vantage.commons.packet.impl.client.protection.g(var5.getInt("a"), -1, false));
      }

      this.eUu = var3;
      this.eUv = var1.getInt("b");
   }

   @Override
   public void a(rip.vantage.commons.handler.api.c var1) {
      var1.a(this);
   }

   @Override
   public String aKl() {
      JSONObject var1 = new JSONObject();
      JSONArray var2 = new JSONArray();

      for (rip.vantage.commons.packet.impl.client.protection.g var4 : this.eUu) {
         JSONObject var5 = new JSONObject();
         var5.put("a", var4.getEntityId());
         var2.put(var5);
      }

      var1.put("a", var2);
      var1.put("b", this.eUv);
      var1.put("id", this.afr());
      return var1.toString();
   }

   public List<rip.vantage.commons.packet.impl.client.protection.g> aKy() {
      return this.eUu;
   }

   public int aKD() {
      return this.eUv;
   }
}
