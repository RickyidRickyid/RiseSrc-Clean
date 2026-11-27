package net.minecraft.util;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonPrimitive;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import java.lang.reflect.Type;
import java.util.Map.Entry;

public class bb implements JsonDeserializer<ba>, JsonSerializer<ba> {
   private static final Gson dBI;

   public ba u(JsonElement var1, Type var2, JsonDeserializationContext var3) {
      if (var1.isJsonPrimitive()) {
         return new s(var1.getAsString());
      } else if (!var1.isJsonObject()) {
         if (var1.isJsonArray()) {
            JsonArray var11 = var1.getAsJsonArray();
            ba var12 = null;

            for (JsonElement var17 : var11) {
               ba var18 = this.u(var17, var17.getClass(), var3);
               if (var12 == null) {
                  var12 = var18;
               } else {
                  var12.n(var18);
               }
            }

            return var12;
         } else {
            throw new JsonParseException("Don't know how to turn " + var1 + " into a Component");
         }
      } else {
         JsonObject var4 = var1.getAsJsonObject();
         Object var5;
         if (var4.has("text")) {
            var5 = new s(var4.get("text").getAsString());
         } else if (var4.has("translate")) {
            String var6 = var4.get("translate").getAsString();
            if (var4.has("with")) {
               JsonArray var7 = var4.getAsJsonArray("with");
               Object[] var8 = new Object[var7.size()];

               for (int var9 = 0; var9 < var8.length; var9++) {
                  var8[var9] = this.u(var7.get(var9), var2, var3);
                  if (var8[var9] instanceof s) {
                     s var10 = (s)var8[var9];
                     if (var10.asb().isEmpty() && var10.asa().isEmpty()) {
                        var8[var9] = var10.asd();
                     }
                  }
               }

               var5 = new t(var6, var8);
            } else {
               var5 = new t(var6);
            }
         } else if (var4.has("score")) {
            JsonObject var13 = var4.getAsJsonObject("score");
            if (!var13.has("name") || !var13.has("objective")) {
               throw new JsonParseException("A score component needs a least a name and an objective");
            }

            var5 = new n(bn.m(var13, "name"), bn.m(var13, "objective"));
            if (var13.has("value")) {
               ((n)var5).cs(bn.m(var13, "value"));
            }
         } else {
            if (!var4.has("selector")) {
               throw new JsonParseException("Don't know how to turn " + var1 + " into a Component");
            }

            var5 = new o(bn.m(var4, "selector"));
         }

         if (var4.has("extra")) {
            JsonArray var14 = var4.getAsJsonArray("extra");
            if (var14.size() <= 0) {
               throw new JsonParseException("Unexpected empty array of components");
            }

            for (int var16 = 0; var16 < var14.size(); var16++) {
               ((ba)var5).n(this.u(var14.get(var16), var2, var3));
            }
         }

         ((ba)var5).a((v)var3.deserialize(var1, v.class));
         return (ba)var5;
      }
   }

   private void a(v var1, JsonObject var2, JsonSerializationContext var3) {
      JsonElement var4 = var3.serialize(var1);
      if (var4.isJsonObject()) {
         JsonObject var5 = (JsonObject)var4;

         for (Entry var7 : var5.entrySet()) {
            var2.add((String)var7.getKey(), (JsonElement)var7.getValue());
         }
      }
   }

   public JsonElement a(ba var1, Type var2, JsonSerializationContext var3) {
      if (var1 instanceof s && var1.asb().isEmpty() && var1.asa().isEmpty()) {
         return new JsonPrimitive(((s)var1).asd());
      } else {
         JsonObject var4 = new JsonObject();
         if (!var1.asb().isEmpty()) {
            this.a(var1.asb(), var4, var3);
         }

         if (!var1.asa().isEmpty()) {
            JsonArray var5 = new JsonArray();

            for (ba var7 : var1.asa()) {
               var5.add(this.a(var7, var7.getClass(), var3));
            }

            var4.add("extra", var5);
         }

         if (var1 instanceof s) {
            var4.addProperty("text", ((s)var1).asd());
         } else if (var1 instanceof t var11) {
            var4.addProperty("translate", var11.Ty());
            if (var11.asg() != null && var11.asg().length > 0) {
               JsonArray var14 = new JsonArray();

               for (Object var10 : var11.asg()) {
                  if (var10 instanceof ba) {
                     var14.add(this.a((ba)var10, var10.getClass(), var3));
                  } else {
                     var14.add(new JsonPrimitive(String.valueOf(var10)));
                  }
               }

               var4.add("with", var14);
            }
         } else if (var1 instanceof n var12) {
            JsonObject var15 = new JsonObject();
            var15.addProperty("name", var12.getName());
            var15.addProperty("objective", var12.arU());
            var15.addProperty("value", var12.arV());
            var4.add("score", var15);
         } else {
            if (!(var1 instanceof o var13)) {
               throw new IllegalArgumentException("Don't know how to serialize " + var1 + " as a Component");
            }

            var4.addProperty("selector", var13.arY());
         }

         return var4;
      }
   }

   public static String q(ba var0) {
      return dBI.toJson(var0);
   }

   public static ba gk(String var0) {
      return (ba)dBI.fromJson(var0, ba.class);
   }

   static {
      GsonBuilder var0 = new GsonBuilder();
      var0.registerTypeHierarchyAdapter(ba.class, new bb());
      var0.registerTypeHierarchyAdapter(v.class, new x());
      var0.registerTypeAdapterFactory(new at());
      dBI = var0.create();
   }
}
