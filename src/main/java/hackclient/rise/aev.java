package hackclient.rise;

import com.google.gson.JsonObject;
import lombok.Generated;

public class aev {
   private aew aHY;
   private String gK;
   private String aHZ;
   private String aIa;
   private long aIb;

   public aev(aew var1, String var2, String var3, String var4) {
      this.aHY = var1;
      this.gK = var2;
      this.aHZ = var3;
      this.aIa = var4;
   }

   public boolean sO() {
      net.minecraft.client.d var1 = net.minecraft.client.d.BL();
      var1.a(new net.minecraft.util.cp(this.gK, this.aHZ, this.aIa, "mojang"));
      this.aIb = System.currentTimeMillis();
      return true;
   }

   public boolean lI() {
      return this.gK != null && this.aHZ != null && this.aIa != null && !this.gK.isEmpty() && !this.aHZ.isEmpty() && !this.aIa.isEmpty();
   }

   public JsonObject sP() {
      JsonObject var1 = new JsonObject();
      var1.addProperty("type", this.aHY.getName());
      var1.addProperty("name", this.gK);
      var1.addProperty("uuid", this.aHZ);
      var1.addProperty("accessToken", this.aIa);
      var1.addProperty("lastUsed", this.aIb);
      return var1;
   }

   public void b(JsonObject var1) {
      if (var1.has("type")) {
         this.aHY = aew.bi(var1.get("type").getAsString());
      } else {
         this.aHY = aew.aIc;
      }

      if (var1.has("name")) {
         this.gK = var1.get("name").getAsString();
      }

      if (var1.has("uuid")) {
         this.aHZ = var1.get("uuid").getAsString();
      }

      if (var1.has("accessToken")) {
         this.aIa = var1.get("accessToken").getAsString();
      }

      if (var1.has("lastUsed")) {
         this.aIb = var1.get("lastUsed").getAsLong();
      }
   }

   @Generated
   public aew sQ() {
      return this.aHY;
   }

   @Generated
   public String getName() {
      return this.gK;
   }

   @Generated
   public String sR() {
      return this.aHZ;
   }

   @Generated
   public String sS() {
      return this.aIa;
   }

   @Generated
   public long sT() {
      return this.aIb;
   }

   @Generated
   public void a(aew var1) {
      this.aHY = var1;
   }

   @Generated
   public void setName(String var1) {
      this.gK = var1;
   }

   @Generated
   public void bg(String var1) {
      this.aHZ = var1;
   }

   @Generated
   public void bh(String var1) {
      this.aIa = var1;
   }

   @Generated
   public void e(long var1) {
      this.aIb = var1;
   }
}
