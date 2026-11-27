package net.minecraft.util;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.google.gson.JsonSyntaxException;
import org.apache.commons.lang3.StringUtils;

public class bn {
   public static boolean h(JsonObject var0, String var1) {
      return k(var0, var1) && var0.getAsJsonPrimitive(var1).isString();
   }

   public static boolean f(JsonElement var0) {
      return var0.isJsonPrimitive() && var0.getAsJsonPrimitive().isString();
   }

   public static boolean i(JsonObject var0, String var1) {
      return k(var0, var1) && var0.getAsJsonPrimitive(var1).isBoolean();
   }

   public static boolean j(JsonObject var0, String var1) {
      return l(var0, var1) && var0.get(var1).isJsonArray();
   }

   public static boolean k(JsonObject var0, String var1) {
      return l(var0, var1) && var0.get(var1).isJsonPrimitive();
   }

   public static boolean l(JsonObject var0, String var1) {
      return var0 != null && var0.get(var1) != null;
   }

   public static String a(JsonElement var0, String var1) {
      if (var0.isJsonPrimitive()) {
         return var0.getAsString();
      } else {
         throw new JsonSyntaxException("Expected " + var1 + " to be a string, was " + g(var0));
      }
   }

   public static String m(JsonObject var0, String var1) {
      if (var0.has(var1)) {
         return a(var0.get(var1), var1);
      } else {
         throw new JsonSyntaxException("Missing " + var1 + ", expected to find a string");
      }
   }

   public static String a(JsonObject var0, String var1, String var2) {
      return var0.has(var1) ? a(var0.get(var1), var1) : var2;
   }

   public static boolean b(JsonElement var0, String var1) {
      if (var0.isJsonPrimitive()) {
         return var0.getAsBoolean();
      } else {
         throw new JsonSyntaxException("Expected " + var1 + " to be a Boolean, was " + g(var0));
      }
   }

   public static boolean n(JsonObject var0, String var1) {
      if (var0.has(var1)) {
         return b(var0.get(var1), var1);
      } else {
         throw new JsonSyntaxException("Missing " + var1 + ", expected to find a Boolean");
      }
   }

   public static boolean a(JsonObject var0, String var1, boolean var2) {
      return var0.has(var1) ? b(var0.get(var1), var1) : var2;
   }

   public static float c(JsonElement var0, String var1) {
      if (var0.isJsonPrimitive() && var0.getAsJsonPrimitive().isNumber()) {
         return var0.getAsFloat();
      } else {
         throw new JsonSyntaxException("Expected " + var1 + " to be a Float, was " + g(var0));
      }
   }

   public static float o(JsonObject var0, String var1) {
      if (var0.has(var1)) {
         return c(var0.get(var1), var1);
      } else {
         throw new JsonSyntaxException("Missing " + var1 + ", expected to find a Float");
      }
   }

   public static float a(JsonObject var0, String var1, float var2) {
      return var0.has(var1) ? c(var0.get(var1), var1) : var2;
   }

   public static int d(JsonElement var0, String var1) {
      if (var0.isJsonPrimitive() && var0.getAsJsonPrimitive().isNumber()) {
         return var0.getAsInt();
      } else {
         throw new JsonSyntaxException("Expected " + var1 + " to be a Int, was " + g(var0));
      }
   }

   public static int p(JsonObject var0, String var1) {
      if (var0.has(var1)) {
         return d(var0.get(var1), var1);
      } else {
         throw new JsonSyntaxException("Missing " + var1 + ", expected to find a Int");
      }
   }

   public static int a(JsonObject var0, String var1, int var2) {
      return var0.has(var1) ? d(var0.get(var1), var1) : var2;
   }

   public static JsonObject e(JsonElement var0, String var1) {
      if (var0.isJsonObject()) {
         return var0.getAsJsonObject();
      } else {
         throw new JsonSyntaxException("Expected " + var1 + " to be a JsonObject, was " + g(var0));
      }
   }

   public static JsonObject q(JsonObject var0, String var1) {
      if (var0.has(var1)) {
         return e(var0.get(var1), var1);
      } else {
         throw new JsonSyntaxException("Missing " + var1 + ", expected to find a JsonObject");
      }
   }

   public static JsonObject a(JsonObject var0, String var1, JsonObject var2) {
      return var0.has(var1) ? e(var0.get(var1), var1) : var2;
   }

   public static JsonArray f(JsonElement var0, String var1) {
      if (var0.isJsonArray()) {
         return var0.getAsJsonArray();
      } else {
         throw new JsonSyntaxException("Expected " + var1 + " to be a JsonArray, was " + g(var0));
      }
   }

   public static JsonArray r(JsonObject var0, String var1) {
      if (var0.has(var1)) {
         return f(var0.get(var1), var1);
      } else {
         throw new JsonSyntaxException("Missing " + var1 + ", expected to find a JsonArray");
      }
   }

   public static JsonArray a(JsonObject var0, String var1, JsonArray var2) {
      return var0.has(var1) ? f(var0.get(var1), var1) : var2;
   }

   public static String g(JsonElement var0) {
      String var1 = StringUtils.abbreviateMiddle(String.valueOf(var0), "...", 10);
      if (var0 == null) {
         return "null (missing)";
      } else if (var0.isJsonNull()) {
         return "null (json)";
      } else if (var0.isJsonArray()) {
         return "an array (" + var1 + ")";
      } else if (var0.isJsonObject()) {
         return "an object (" + var1 + ")";
      } else {
         if (var0.isJsonPrimitive()) {
            JsonPrimitive var2 = var0.getAsJsonPrimitive();
            if (var2.isNumber()) {
               return "a number (" + var1 + ")";
            }

            if (var2.isBoolean()) {
               return "a boolean (" + var1 + ")";
            }
         }

         return var1;
      }
   }
}
