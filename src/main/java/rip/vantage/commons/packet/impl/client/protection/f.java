package rip.vantage.commons.packet.impl.client.protection;

import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

public class f extends rip.vantage.commons.packet.api.abstracts.a {
   private final List<g> eTb;
   private final boolean eTc;
   private final boolean eTd;
   private final boolean eTe;
   private final boolean eTf;
   private final int eTg;

   public f(List<g> var1, boolean var2, boolean var3, boolean var4, boolean var5, int var6) {
      super((byte)8);
      this.eTb = var1;
      this.eTc = var2;
      this.eTd = var3;
      this.eTe = var4;
      this.eTf = var5;
      this.eTg = var6;
   }

   public f(JSONObject var1) {
      super((byte)8);
      JSONArray var2 = var1.getJSONArray("a");
      ArrayList var3 = new ArrayList();

      for (int var4 = 0; var4 < var2.length(); var4++) {
         JSONObject var5 = var2.getJSONObject(var4);
         var3.add(new g(var5.getInt("a"), var5.getInt("b"), var5.getBoolean("c")));
      }

      this.eTb = var3;
      this.eTc = var1.getBoolean("b");
      this.eTd = var1.getBoolean("c");
      this.eTe = var1.getBoolean("d");
      this.eTf = var1.getBoolean("e");
      this.eTg = var1.getInt("f");
   }

   @Override
   public void a(rip.vantage.commons.handler.api.a var1) {
      var1.a(this);
   }

   @Override
   public String aKl() {
      JSONObject var1 = new JSONObject();
      JSONArray var2 = new JSONArray();

      for (g var4 : this.eTb) {
         JSONObject var5 = new JSONObject();
         var5.put("a", var4.getEntityId());
         var5.put("b", var4.ahs());
         var5.put("c", var4.isInvisible());
         var2.put(var5);
      }

      var1.put("a", var2);
      var1.put("b", this.eTc);
      var1.put("c", this.eTd);
      var1.put("d", this.eTe);
      var1.put("e", this.eTf);
      var1.put("f", this.eTg);
      var1.put("id", this.afr());
      return var1.toString();
   }

   public List<g> aKy() {
      return this.eTb;
   }

   public boolean aKz() {
      return this.eTc;
   }

   public boolean aKA() {
      return this.eTd;
   }

   public boolean aKB() {
      return this.eTe;
   }

   public boolean aKC() {
      return this.eTf;
   }

   public int aKD() {
      return this.eTg;
   }
}
