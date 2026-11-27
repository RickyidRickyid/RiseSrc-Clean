package net.minecraft.server.management;

import com.google.gson.JsonObject;
import com.mojang.authlib.GameProfile;
import java.util.UUID;

public class UserListOpsEntry extends UserListEntry<GameProfile> {
   private final int dqw;
   private final boolean dqx;

   public UserListOpsEntry(GameProfile var1, int var2, boolean var3) {
      super(var1);
      this.dqw = var2;
      this.dqx = var3;
   }

   public UserListOpsEntry(JsonObject var1) {
      super(B(var1), var1);
      this.dqw = var1.has("level") ? var1.get("level").getAsInt() : 0;
      this.dqx = var1.has("bypassesPlayerLimit") && var1.get("bypassesPlayerLimit").getAsBoolean();
   }

   public int ant() {
      return this.dqw;
   }

   public boolean anu() {
      return this.dqx;
   }

   @Override
   protected void x(JsonObject var1) {
      if (this.xq() != null) {
         var1.addProperty("uuid", this.xq().getId() == null ? "" : this.xq().getId().toString());
         var1.addProperty("name", this.xq().getName());
         super.x(var1);
         var1.addProperty("level", this.dqw);
         var1.addProperty("bypassesPlayerLimit", this.dqx);
      }
   }

   private static GameProfile B(JsonObject var0) {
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
