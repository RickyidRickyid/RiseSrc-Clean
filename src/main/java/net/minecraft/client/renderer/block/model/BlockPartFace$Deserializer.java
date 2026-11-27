package net.minecraft.client.renderer.block.model;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.lang.reflect.Type;
import net.minecraft.util.ao;
import net.minecraft.util.bn;

class BlockPartFace$Deserializer implements JsonDeserializer<BlockPartFace> {
   public BlockPartFace d(JsonElement var1, Type var2, JsonDeserializationContext var3) {
      JsonObject var4 = var1.getAsJsonObject();
      ao var5 = this.o(var4);
      int var6 = this.m(var4);
      String var7 = this.n(var4);
      BlockFaceUV var8 = (BlockFaceUV)var3.deserialize(var4, BlockFaceUV.class);
      return new BlockPartFace(var5, var6, var7, var8);
   }

   protected int m(JsonObject var1) {
      return bn.a(var1, "tintindex", -1);
   }

   private String n(JsonObject var1) {
      return bn.m(var1, "texture");
   }

   private ao o(JsonObject var1) {
      String var2 = bn.a(var1, "cullface", "");
      return ao.gi(var2);
   }
}
