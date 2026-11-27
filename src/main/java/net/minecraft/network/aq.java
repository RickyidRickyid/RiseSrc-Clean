package net.minecraft.network;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import java.lang.reflect.Type;
import net.minecraft.util.bn;

public class aq implements JsonDeserializer<ap>, JsonSerializer<ap> {
   public ap o(JsonElement var1, Type var2, JsonDeserializationContext var3) {
      JsonObject var4 = bn.e(var1, "version");
      return new ap(bn.m(var4, "name"), bn.p(var4, "protocol"));
   }

   public JsonElement a(ap var1, Type var2, JsonSerializationContext var3) {
      JsonObject var4 = new JsonObject();
      var4.addProperty("name", var1.getName());
      var4.addProperty("protocol", var1.agr());
      return var4;
   }
}
