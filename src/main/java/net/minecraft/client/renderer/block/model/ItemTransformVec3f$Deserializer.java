package net.minecraft.client.renderer.block.model;

import com.google.gson.JsonArray;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import java.lang.reflect.Type;
import net.minecraft.util.bn;
import net.minecraft.util.bt;
import org.lwjgl.util.vector.Vector3f;

class ItemTransformVec3f$Deserializer implements JsonDeserializer<ItemTransformVec3f> {
   private static final Vector3f bVi = new Vector3f(0.0F, 0.0F, 0.0F);
   private static final Vector3f bVj = new Vector3f(0.0F, 0.0F, 0.0F);
   private static final Vector3f bVk = new Vector3f(1.0F, 1.0F, 1.0F);

   public ItemTransformVec3f f(JsonElement var1, Type var2, JsonDeserializationContext var3) {
      JsonObject var4 = var1.getAsJsonObject();
      Vector3f var5 = this.a(var4, "rotation", bVi);
      Vector3f var6 = this.a(var4, "translation", bVj);
      var6.scale(0.0625F);
      var6.x = bt.I(var6.x, -1.5F, 1.5F);
      var6.y = bt.I(var6.y, -1.5F, 1.5F);
      var6.z = bt.I(var6.z, -1.5F, 1.5F);
      Vector3f var7 = this.a(var4, "scale", bVk);
      var7.x = bt.I(var7.x, -4.0F, 4.0F);
      var7.y = bt.I(var7.y, -4.0F, 4.0F);
      var7.z = bt.I(var7.z, -4.0F, 4.0F);
      return new ItemTransformVec3f(var5, var6, var7);
   }

   private Vector3f a(JsonObject var1, String var2, Vector3f var3) {
      if (!var1.has(var2)) {
         return var3;
      } else {
         JsonArray var4 = bn.r(var1, var2);
         if (var4.size() != 3) {
            throw new JsonParseException("Expected 3 " + var2 + " values, found: " + var4.size());
         } else {
            float[] var5 = new float[3];

            for (int var6 = 0; var6 < var5.length; var6++) {
               var5[var6] = bn.c(var4.get(var6), var2 + "[" + var6 + "]");
            }

            return new Vector3f(var5[0], var5[1], var5[2]);
         }
      }
   }
}
