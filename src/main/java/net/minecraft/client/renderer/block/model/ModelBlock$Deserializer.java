package net.minecraft.client.renderer.block.model;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.bn;
import org.apache.commons.lang3.StringUtils;

public class ModelBlock$Deserializer implements JsonDeserializer<ModelBlock> {
   public ModelBlock g(JsonElement var1, Type var2, JsonDeserializationContext var3) {
      JsonObject var4 = var1.getAsJsonObject();
      List var5 = this.c(var3, var4);
      String var6 = this.q(var4);
      boolean var7 = StringUtils.isEmpty(var6);
      boolean var8 = var5.isEmpty();
      if (var8 && var7) {
         throw new JsonParseException("BlockModel requires either elements or parent, found neither");
      } else if (!var7 && !var8) {
         throw new JsonParseException("BlockModel requires either elements or parent, found both");
      } else {
         Map var9 = this.p(var4);
         boolean var10 = this.r(var4);
         ItemCameraTransforms var11 = ItemCameraTransforms.bUt;
         if (var4.has("display")) {
            JsonObject var12 = bn.q(var4, "display");
            var11 = (ItemCameraTransforms)var3.deserialize(var12, ItemCameraTransforms.class);
         }

         return var8 ? new ModelBlock(new ResourceLocation(var6), var9, var10, true, var11) : new ModelBlock(var5, var9, var10, true, var11);
      }
   }

   private Map<String, String> p(JsonObject var1) {
      HashMap var2 = Maps.newHashMap();
      if (var1.has("textures")) {
         JsonObject var3 = var1.getAsJsonObject("textures");

         for (Entry var5 : var3.entrySet()) {
            var2.put((String)var5.getKey(), ((JsonElement)var5.getValue()).getAsString());
         }
      }

      return var2;
   }

   private String q(JsonObject var1) {
      return bn.a(var1, "parent", "");
   }

   protected boolean r(JsonObject var1) {
      return bn.a(var1, "ambientocclusion", true);
   }

   protected List<BlockPart> c(JsonDeserializationContext var1, JsonObject var2) {
      ArrayList var3 = Lists.newArrayList();
      if (var2.has("elements")) {
         for (JsonElement var5 : bn.r(var2, "elements")) {
            var3.add((BlockPart)var1.deserialize(var5, BlockPart.class));
         }
      }

      return var3;
   }
}
