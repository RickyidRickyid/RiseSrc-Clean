package net.minecraft.client.renderer.block.model;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.lang.reflect.Type;

class ItemCameraTransforms$Deserializer implements JsonDeserializer<ItemCameraTransforms> {
   public ItemCameraTransforms e(JsonElement var1, Type var2, JsonDeserializationContext var3) {
      JsonObject var4 = var1.getAsJsonObject();
      ItemTransformVec3f var5 = this.a(var3, var4, "thirdperson");
      ItemTransformVec3f var6 = this.a(var3, var4, "firstperson");
      ItemTransformVec3f var7 = this.a(var3, var4, "head");
      ItemTransformVec3f var8 = this.a(var3, var4, "gui");
      ItemTransformVec3f var9 = this.a(var3, var4, "ground");
      ItemTransformVec3f var10 = this.a(var3, var4, "fixed");
      return new ItemCameraTransforms(var5, var6, var7, var8, var9, var10);
   }

   private ItemTransformVec3f a(JsonDeserializationContext var1, JsonObject var2, String var3) {
      return var2.has(var3) ? (ItemTransformVec3f)var1.deserialize(var2.get(var3), ItemTransformVec3f.class) : ItemTransformVec3f.bVe;
   }
}
