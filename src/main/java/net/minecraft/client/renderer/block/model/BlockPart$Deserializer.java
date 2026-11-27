package net.minecraft.client.renderer.block.model;

import com.google.common.collect.Maps;
import com.google.gson.JsonArray;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import java.lang.reflect.Type;
import java.util.EnumMap;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.util.ao;
import net.minecraft.util.ap;
import net.minecraft.util.bn;
import net.minecraft.util.bt;
import org.lwjgl.util.vector.Vector3f;

class BlockPart$Deserializer implements JsonDeserializer<BlockPart> {
   public BlockPart c(JsonElement var1, Type var2, JsonDeserializationContext var3) {
      JsonObject var4 = var1.getAsJsonObject();
      Vector3f var5 = this.l(var4);
      Vector3f var6 = this.k(var4);
      BlockPartRotation var7 = this.h(var4);
      Map var8 = this.a(var3, var4);
      if (var4.has("shade") && !bn.i(var4, "shade")) {
         throw new JsonParseException("Expected shade to be a Boolean");
      } else {
         boolean var9 = bn.a(var4, "shade", true);
         return new BlockPart(var5, var6, var8, var7, var9);
      }
   }

   private BlockPartRotation h(JsonObject var1) {
      BlockPartRotation var2 = null;
      if (var1.has("rotation")) {
         JsonObject var3 = bn.q(var1, "rotation");
         Vector3f var4 = this.g(var3, "origin");
         var4.scale(0.0625F);
         ap var5 = this.j(var3);
         float var6 = this.i(var3);
         boolean var7 = bn.a(var3, "rescale", false);
         var2 = new BlockPartRotation(var4, var5, var6, var7);
      }

      return var2;
   }

   private float i(JsonObject var1) {
      float var2 = bn.o(var1, "angle");
      if (var2 != 0.0F && bt.bz(var2) != 22.5F && bt.bz(var2) != 45.0F) {
         throw new JsonParseException("Invalid rotation " + var2 + " found, only -45/-22.5/0/22.5/45 allowed");
      } else {
         return var2;
      }
   }

   private ap j(JsonObject var1) {
      String var2 = bn.m(var1, "axis");
      ap var3 = ap.gj(var2.toLowerCase());
      if (var3 == null) {
         throw new JsonParseException("Invalid rotation axis: " + var2);
      } else {
         return var3;
      }
   }

   private Map<ao, BlockPartFace> a(JsonDeserializationContext var1, JsonObject var2) {
      Map var3 = this.b(var1, var2);
      if (var3.isEmpty()) {
         throw new JsonParseException("Expected between 1 and 6 unique faces, got 0");
      } else {
         return var3;
      }
   }

   private Map<ao, BlockPartFace> b(JsonDeserializationContext var1, JsonObject var2) {
      EnumMap var3 = Maps.newEnumMap(ao.class);
      JsonObject var4 = bn.q(var2, "faces");

      for (Entry var6 : var4.entrySet()) {
         ao var7 = this.dj((String)var6.getKey());
         var3.put(var7, (BlockPartFace)var1.deserialize((JsonElement)var6.getValue(), BlockPartFace.class));
      }

      return var3;
   }

   private ao dj(String var1) {
      ao var2 = ao.gi(var1);
      if (var2 == null) {
         throw new JsonParseException("Unknown facing: " + var1);
      } else {
         return var2;
      }
   }

   private Vector3f k(JsonObject var1) {
      Vector3f var2 = this.g(var1, "to");
      if (var2.x >= -16.0F && var2.y >= -16.0F && var2.z >= -16.0F && var2.x <= 32.0F && var2.y <= 32.0F && var2.z <= 32.0F) {
         return var2;
      } else {
         throw new JsonParseException("'to' specifier exceeds the allowed boundaries: " + var2);
      }
   }

   private Vector3f l(JsonObject var1) {
      Vector3f var2 = this.g(var1, "from");
      if (var2.x >= -16.0F && var2.y >= -16.0F && var2.z >= -16.0F && var2.x <= 32.0F && var2.y <= 32.0F && var2.z <= 32.0F) {
         return var2;
      } else {
         throw new JsonParseException("'from' specifier exceeds the allowed boundaries: " + var2);
      }
   }

   private Vector3f g(JsonObject var1, String var2) {
      JsonArray var3 = bn.r(var1, var2);
      if (var3.size() != 3) {
         throw new JsonParseException("Expected 3 " + var2 + " values, found: " + var3.size());
      } else {
         float[] var4 = new float[3];

         for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = bn.c(var3.get(var5), var2 + "[" + var5 + "]");
         }

         return new Vector3f(var4[0], var4[1], var4[2]);
      }
   }
}
