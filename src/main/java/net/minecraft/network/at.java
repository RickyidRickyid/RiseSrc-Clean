package net.minecraft.network;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import java.lang.reflect.Type;
import net.minecraft.util.ba;
import net.minecraft.util.bn;

public class at implements JsonDeserializer<ao>, JsonSerializer<ao> {
   public ao q(JsonElement var1, Type var2, JsonDeserializationContext var3) {
      JsonObject var4 = bn.e(var1, "status");
      ao var5 = new ao();
      if (var4.has("description")) {
         var5.k((ba)var3.deserialize(var4.get("description"), ba.class));
      }

      if (var4.has("players")) {
         var5.a((ar)var3.deserialize(var4.get("players"), ar.class));
      }

      if (var4.has("version")) {
         var5.a((ap)var3.deserialize(var4.get("version"), ap.class));
      }

      if (var4.has("favicon")) {
         var5.eX(bn.m(var4, "favicon"));
      }

      return var5;
   }

   public JsonElement a(ao var1, Type var2, JsonSerializationContext var3) {
      JsonObject var4 = new JsonObject();
      if (var1.agn() != null) {
         var4.add("description", var3.serialize(var1.agn()));
      }

      if (var1.ago() != null) {
         var4.add("players", var3.serialize(var1.ago()));
      }

      if (var1.agp() != null) {
         var4.add("version", var3.serialize(var1.agp()));
      }

      if (var1.agq() != null) {
         var4.addProperty("favicon", var1.agq());
      }

      return var4;
   }
}
