package net.minecraft.client.resources.data;

import com.google.common.collect.Lists;
import com.google.gson.JsonArray;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonPrimitive;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import java.lang.reflect.Type;
import java.util.ArrayList;
import net.minecraft.util.bn;
import org.apache.commons.lang3.Validate;

public class AnimationMetadataSectionSerializer
   extends BaseMetadataSectionSerializer<AnimationMetadataSection>
   implements JsonSerializer<AnimationMetadataSection> {
   public AnimationMetadataSection j(JsonElement var1, Type var2, JsonDeserializationContext var3) {
      ArrayList var4 = Lists.newArrayList();
      JsonObject var5 = bn.e(var1, "metadata section");
      int var6 = bn.a(var5, "frametime", 1);
      if (var6 != 1) {
         Validate.inclusiveBetween(1L, 2147483647L, (long)var6, "Invalid default frame time");
      }

      if (var5.has("frames")) {
         try {
            JsonArray var7 = bn.r(var5, "frames");

            for (int var8 = 0; var8 < var7.size(); var8++) {
               JsonElement var9 = var7.get(var8);
               AnimationFrame var10 = this.a(var8, var9);
               if (var10 != null) {
                  var4.add(var10);
               }
            }
         } catch (ClassCastException var11) {
            throw new JsonParseException("Invalid animation->frames: expected array, was " + var5.get("frames"), var11);
         }
      }

      int var12 = bn.a(var5, "width", -1);
      int var13 = bn.a(var5, "height", -1);
      if (var12 != -1) {
         Validate.inclusiveBetween(1L, 2147483647L, (long)var12, "Invalid width");
      }

      if (var13 != -1) {
         Validate.inclusiveBetween(1L, 2147483647L, (long)var13, "Invalid height");
      }

      boolean var14 = bn.a(var5, "interpolate", false);
      return new AnimationMetadataSection(var4, var12, var13, var6, var14);
   }

   private AnimationFrame a(int var1, JsonElement var2) {
      if (var2.isJsonPrimitive()) {
         return new AnimationFrame(bn.d(var2, "frames[" + var1 + "]"));
      } else if (var2.isJsonObject()) {
         JsonObject var3 = bn.e(var2, "frames[" + var1 + "]");
         int var4 = bn.a(var3, "time", -1);
         if (var3.has("time")) {
            Validate.inclusiveBetween(1L, 2147483647L, (long)var4, "Invalid frame time");
         }

         int var5 = bn.p(var3, "index");
         Validate.inclusiveBetween(0L, 2147483647L, (long)var5, "Invalid frame index");
         return new AnimationFrame(var5, var4);
      } else {
         return null;
      }
   }

   public JsonElement a(AnimationMetadataSection var1, Type var2, JsonSerializationContext var3) {
      JsonObject var4 = new JsonObject();
      var4.addProperty("frametime", var1.QI());
      if (var1.QL() != -1) {
         var4.addProperty("width", var1.QL());
      }

      if (var1.QK() != -1) {
         var4.addProperty("height", var1.QK());
      }

      if (var1.OR() > 0) {
         JsonArray var5 = new JsonArray();

         for (int var6 = 0; var6 < var1.OR(); var6++) {
            if (var1.dW(var6)) {
               JsonObject var7 = new JsonObject();
               var7.addProperty("index", var1.dX(var6));
               var7.addProperty("time", var1.dV(var6));
               var5.add(var7);
            } else {
               var5.add(new JsonPrimitive(var1.dX(var6)));
            }
         }

         var4.add("frames", var5);
      }

      return var4;
   }

   @Override
   public String QO() {
      return "animation";
   }
}
