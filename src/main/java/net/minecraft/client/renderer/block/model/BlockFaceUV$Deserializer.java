package net.minecraft.client.renderer.block.model;

import com.google.gson.JsonArray;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import java.lang.reflect.Type;
import net.minecraft.util.bn;

class BlockFaceUV$Deserializer implements JsonDeserializer<BlockFaceUV> {
   public BlockFaceUV b(JsonElement var1, Type var2, JsonDeserializationContext var3) {
      JsonObject var4 = var1.getAsJsonObject();
      float[] var5 = this.g(var4);
      int var6 = this.f(var4);
      return new BlockFaceUV(var5, var6);
   }

   protected int f(JsonObject var1) {
      int var2 = bn.a(var1, "rotation", 0);
      if (var2 >= 0 && var2 % 90 == 0 && var2 / 90 <= 3) {
         return var2;
      } else {
         throw new JsonParseException("Invalid rotation " + var2 + " found, only 0/90/180/270 allowed");
      }
   }

   private float[] g(JsonObject var1) {
      if (!var1.has("uv")) {
         return null;
      } else {
         JsonArray var2 = bn.r(var1, "uv");
         if (var2.size() != 4) {
            throw new JsonParseException("Expected 4 uv values, found: " + var2.size());
         } else {
            float[] var3 = new float[4];

            for (int var4 = 0; var4 < var3.length; var4++) {
               var3[var4] = bn.c(var2.get(var4), "uv[" + var4 + "]");
            }

            return var3;
         }
      }
   }
}
