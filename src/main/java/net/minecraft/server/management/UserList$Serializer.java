package net.minecraft.server.management;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import java.lang.reflect.Type;

class UserList$Serializer implements JsonDeserializer<UserListEntry<K>>, JsonSerializer<UserListEntry<K>> {
   UserList$Serializer(UserList var1) {
      this.dqu = var1;
   }

   public JsonElement a(UserListEntry<K> var1, Type var2, JsonSerializationContext var3) {
      JsonObject var4 = new JsonObject();
      var1.x(var4);
      return var4;
   }

   public UserListEntry<K> s(JsonElement var1, Type var2, JsonDeserializationContext var3) {
      if (var1.isJsonObject()) {
         JsonObject var4 = var1.getAsJsonObject();
         return this.dqu.y(var4);
      } else {
         return null;
      }
   }
}
