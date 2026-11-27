package com.alan.clients.util.account.auth;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

class b {
   @Expose
   @SerializedName("items")
   private c[] aIk;

   private b() {
   }

   private boolean sV() {
      boolean var1 = false;
      boolean var2 = false;

      for (c var6 : this.aIk) {
         if (var6.gK.equals("product_minecraft")) {
            var1 = true;
         } else if (var6.gK.equals("game_minecraft")) {
            var2 = true;
         }
      }

      return var1 && var2;
   }
}
