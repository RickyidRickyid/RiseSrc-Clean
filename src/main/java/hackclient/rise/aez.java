package hackclient.rise;

import com.alan.clients.util.account.auth.MicrosoftLogin;
import com.google.gson.JsonObject;
import java.util.function.Consumer;
import lombok.Generated;

public class aez extends aev {
   private String aIs;

   public aez(String var1, String var2, String var3, String var4) {
      super(aew.aId, var1, var2, var3);
      this.aIs = var4;
   }

   public static aez sX() {
      aez var0 = new aez("", "", "", "");
      Consumer<String> var1 = var1x -> {
         var0.bm(var1x);
         var0.sO();
      };
      MicrosoftLogin.getRefreshToken(var1);
      return var0;
   }

   @Override
   public boolean sO() {
      if (this.aIs.isEmpty()) {
         return super.sO();
      } else {
         com.alan.clients.util.account.auth.d var1 = MicrosoftLogin.login(this.aIs);
         if (!var1.sW()) {
            var1 = MicrosoftLogin.loginMarketplaceRefreshToken(this.aIs);
         }

         if (!var1.sW()) {
            return false;
         } else {
            this.setName(var1.aFx);
            this.bg(var1.aHZ);
            this.bh(var1.aIl);
            this.bm(var1.aIm);
            return super.sO();
         }
      }
   }

   @Override
   public boolean lI() {
      return super.lI();
   }

   @Override
   public JsonObject sP() {
      JsonObject var1 = super.sP();
      var1.addProperty("refreshToken", this.aIs);
      return var1;
   }

   @Override
   public void b(JsonObject var1) {
      super.b(var1);
      if (var1.has("refreshToken")) {
         this.aIs = var1.get("refreshToken").getAsString();
      }
   }

   @Generated
   public String sY() {
      return this.aIs;
   }

   @Generated
   public void bm(String var1) {
      this.aIs = var1;
   }
}
