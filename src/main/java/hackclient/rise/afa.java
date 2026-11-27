package hackclient.rise;

import com.google.gson.JsonObject;
import lombok.Generated;

public class afa extends aev {
   private String aIt;
   private long aIu;

   public afa(String var1, String var2, String var3, String var4) {
      super(aew.aIe, var1, var2, var3);
      this.aIt = var4;
      this.aIu = System.currentTimeMillis();
   }

   @Override
   public boolean lI() {
      return super.lI() && this.aIt != null && !this.aIt.isEmpty();
   }

   @Override
   public JsonObject sP() {
      JsonObject var1 = super.sP();
      var1.addProperty("orderId", this.aIt);
      var1.addProperty("purchaseDate", this.aIu);
      return var1;
   }

   @Override
   public void b(JsonObject var1) {
      super.b(var1);
      if (var1.has("orderId")) {
         this.aIt = var1.get("orderId").getAsString();
      }

      if (var1.has("purchaseDate")) {
         this.aIu = var1.get("purchaseDate").getAsLong();
      }
   }

   @Generated
   public String sZ() {
      return this.aIt;
   }

   @Generated
   public long ta() {
      return this.aIu;
   }

   @Generated
   public void bn(String var1) {
      this.aIt = var1;
   }

   @Generated
   public void f(long var1) {
      this.aIu = var1;
   }
}
