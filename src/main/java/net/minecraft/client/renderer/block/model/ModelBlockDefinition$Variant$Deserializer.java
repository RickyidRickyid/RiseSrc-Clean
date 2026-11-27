package net.minecraft.client.renderer.block.model;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import java.lang.reflect.Type;
import net.minecraft.client.resources.model.ModelRotation;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.bn;

public class ModelBlockDefinition$Variant$Deserializer implements JsonDeserializer<ModelBlockDefinition$Variant> {
   public ModelBlockDefinition$Variant i(JsonElement var1, Type var2, JsonDeserializationContext var3) {
      JsonObject var4 = var1.getAsJsonObject();
      String var5 = this.u(var4);
      ModelRotation var6 = this.t(var4);
      boolean var7 = this.s(var4);
      int var8 = this.v(var4);
      return new ModelBlockDefinition$Variant(this.dp(var5), var6, var7, var8);
   }

   private ResourceLocation dp(String var1) {
      ResourceLocation var2 = new ResourceLocation(var1);
      return new ResourceLocation(var2.aun(), "block/" + var2.aum());
   }

   private boolean s(JsonObject var1) {
      return bn.a(var1, "uvlock", false);
   }

   protected ModelRotation t(JsonObject var1) {
      int var2 = bn.a(var1, "x", 0);
      int var3 = bn.a(var1, "y", 0);
      ModelRotation var4 = ModelRotation.ai(var2, var3);
      if (var4 == null) {
         throw new JsonParseException("Invalid BlockModelRotation x: " + var2 + ", y: " + var3);
      } else {
         return var4;
      }
   }

   protected String u(JsonObject var1) {
      return bn.m(var1, "model");
   }

   protected int v(JsonObject var1) {
      return bn.a(var1, "weight", 1);
   }
}
