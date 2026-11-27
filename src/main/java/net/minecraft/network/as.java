package net.minecraft.network;

import com.google.gson.JsonArray;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import com.mojang.authlib.GameProfile;
import java.lang.reflect.Type;
import java.util.UUID;
import net.minecraft.util.bn;

public class as implements JsonDeserializer<ar>, JsonSerializer<ar> {
   public ar p(JsonElement var1, Type var2, JsonDeserializationContext var3) {
      JsonObject var4 = bn.e(var1, "players");
      ar var5 = new ar(bn.p(var4, "max"), bn.p(var4, "online"));
      if (bn.j(var4, "sample")) {
         JsonArray var6 = bn.r(var4, "sample");
         if (var6.size() > 0) {
            GameProfile[] var7 = new GameProfile[var6.size()];

            for (int var8 = 0; var8 < var7.length; var8++) {
               JsonObject var9 = bn.e(var6.get(var8), "player[" + var8 + "]");
               String var10 = bn.m(var9, "id");
               var7[var8] = new GameProfile(UUID.fromString(var10), bn.m(var9, "name"));
            }

            var5.a(var7);
         }
      }

      return var5;
   }

   public JsonElement a(ar var1, Type var2, JsonSerializationContext var3) {
      JsonObject var4 = new JsonObject();
      var4.addProperty("max", var1.getMaxPlayers());
      var4.addProperty("online", var1.ags());
      if (var1.agt() != null && var1.agt().length > 0) {
         JsonArray var5 = new JsonArray();

         for (int var6 = 0; var6 < var1.agt().length; var6++) {
            JsonObject var7 = new JsonObject();
            UUID var8 = var1.agt()[var6].getId();
            var7.addProperty("id", var8 == null ? "" : var8.toString());
            var7.addProperty("name", var1.agt()[var6].getName());
            var5.add(var7);
         }

         var4.add("sample", var5);
      }

      return var4;
   }
}
