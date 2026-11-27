package net.minecraft.util;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import java.lang.reflect.Type;
import net.minecraft.event.a;

public class x implements JsonDeserializer<v>, JsonSerializer<v> {
   public v t(JsonElement var1, Type var2, JsonDeserializationContext var3) {
      if (var1.isJsonObject()) {
         v var4 = new v();
         JsonObject var5 = var1.getAsJsonObject();
         if (var5 == null) {
            return null;
         } else {
            if (var5.has("bold")) {
               var4.dxM = var5.get("bold").getAsBoolean();
            }

            if (var5.has("italic")) {
               var4.dxN = var5.get("italic").getAsBoolean();
            }

            if (var5.has("underlined")) {
               var4.dxO = var5.get("underlined").getAsBoolean();
            }

            if (var5.has("strikethrough")) {
               var4.dxP = var5.get("strikethrough").getAsBoolean();
            }

            if (var5.has("obfuscated")) {
               var4.dxQ = var5.get("obfuscated").getAsBoolean();
            }

            if (var5.has("color")) {
               var4.dxL = (an)var3.deserialize(var5.get("color"), an.class);
            }

            if (var5.has("insertion")) {
               var4.dxT = var5.get("insertion").getAsString();
            }

            if (var5.has("clickEvent")) {
               JsonObject var6 = var5.getAsJsonObject("clickEvent");
               if (var6 != null) {
                  JsonPrimitive var7 = var6.getAsJsonPrimitive("action");
                  net.minecraft.event.b var8 = var7 == null ? null : net.minecraft.event.b.ep(var7.getAsString());
                  JsonPrimitive var9 = var6.getAsJsonPrimitive("value");
                  String var10 = var9 == null ? null : var9.getAsString();
                  if (var8 != null && var10 != null && var8.adF()) {
                     var4.dxR = new a(var8, var10);
                  }
               }
            }

            if (var5.has("hoverEvent")) {
               JsonObject var11 = var5.getAsJsonObject("hoverEvent");
               if (var11 != null) {
                  JsonPrimitive var12 = var11.getAsJsonPrimitive("action");
                  net.minecraft.event.d var13 = var12 == null ? null : net.minecraft.event.d.eq(var12.getAsString());
                  ba var14 = (ba)var3.deserialize(var11.get("value"), ba.class);
                  if (var13 != null && var14 != null && var13.adF()) {
                     var4.dxS = new net.minecraft.event.c(var13, var14);
                  }
               }
            }

            return var4;
         }
      } else {
         return null;
      }
   }

   public JsonElement a(v var1, Type var2, JsonSerializationContext var3) {
      if (var1.isEmpty()) {
         return null;
      } else {
         JsonObject var4 = new JsonObject();
         if (var1.dxM != null) {
            var4.addProperty("bold", var1.dxM);
         }

         if (var1.dxN != null) {
            var4.addProperty("italic", var1.dxN);
         }

         if (var1.dxO != null) {
            var4.addProperty("underlined", var1.dxO);
         }

         if (var1.dxP != null) {
            var4.addProperty("strikethrough", var1.dxP);
         }

         if (var1.dxQ != null) {
            var4.addProperty("obfuscated", var1.dxQ);
         }

         if (var1.dxL != null) {
            var4.add("color", var3.serialize(var1.dxL));
         }

         if (var1.dxT != null) {
            var4.add("insertion", var3.serialize(var1.dxT));
         }

         if (var1.dxR != null) {
            JsonObject var5 = new JsonObject();
            var5.addProperty("action", var1.dxR.adE().adG());
            var5.addProperty("value", var1.dxR.Tz());
            var4.add("clickEvent", var5);
         }

         if (var1.dxS != null) {
            JsonObject var6 = new JsonObject();
            var6.addProperty("action", var1.dxS.adI().adG());
            var6.add("value", var3.serialize(var1.dxS.adJ()));
            var4.add("hoverEvent", var6);
         }

         return var4;
      }
   }
}
