package net.minecraft.server.management;

import com.google.gson.JsonObject;
import com.mojang.authlib.GameProfile;
import java.util.UUID;

public class UserListWhitelistEntry extends UserListEntry<GameProfile> {
   public UserListWhitelistEntry(GameProfile var1) {
      super(var1);
   }

   public UserListWhitelistEntry(JsonObject var1) {
      super(C(var1), var1);
   }

   @Override
   protected void x(JsonObject var1) {
      if (this.xq() != null) {
         var1.addProperty("uuid", this.xq().getId() == null ? "" : this.xq().getId().toString());
         var1.addProperty("name", this.xq().getName());
         super.x(var1);
      }
   }

   private static GameProfile C(JsonObject var0) {
      if (var0.has("uuid") && var0.has("name")) {
         String var1 = var0.get("uuid").getAsString();

         UUID var2;
         try {
            var2 = UUID.fromString(var1);
         } catch (Throwable var4) {
            return null;
         }

         return new GameProfile(var2, var0.get("name").getAsString());
      } else {
         return null;
      }
   }
}
