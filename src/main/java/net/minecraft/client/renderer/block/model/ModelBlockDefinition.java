package net.minecraft.client.renderer.block.model;

import com.google.common.collect.Maps;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.Reader;
import java.util.Collection;
import java.util.List;
import java.util.Map;

public class ModelBlockDefinition {
   static final Gson bVw = new GsonBuilder()
      .registerTypeAdapter(ModelBlockDefinition.class, new ModelBlockDefinition$Deserializer())
      .registerTypeAdapter(ModelBlockDefinition$Variant.class, new ModelBlockDefinition$Variant$Deserializer())
      .create();
   private final Map<String, ModelBlockDefinition$Variants> bVx = Maps.newHashMap();

   public static ModelBlockDefinition b(Reader var0) {
      return (ModelBlockDefinition)bVw.fromJson(var0, ModelBlockDefinition.class);
   }

   public ModelBlockDefinition(Collection<ModelBlockDefinition$Variants> var1) {
      for (ModelBlockDefinition$Variants var3 : var1) {
         this.bVx.put(var3.bVD, var3);
      }
   }

   public ModelBlockDefinition(List<ModelBlockDefinition> var1) {
      for (ModelBlockDefinition var3 : var1) {
         this.bVx.putAll(var3.bVx);
      }
   }

   public ModelBlockDefinition$Variants kw_do(String var1) {
      ModelBlockDefinition$Variants var2 = this.bVx.get(var1);
      if (var2 == null) {
         throw new ModelBlockDefinition$MissingVariantException(this);
      } else {
         return var2;
      }
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else {
         return var1 instanceof ModelBlockDefinition var2 ? this.bVx.equals(var2.bVx) : false;
      }
   }

   @Override
   public int hashCode() {
      return this.bVx.hashCode();
   }
}
