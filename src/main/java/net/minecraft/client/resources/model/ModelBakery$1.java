package net.minecraft.client.resources.model;

import java.util.Comparator;

class ModelBakery$1 implements Comparator<ModelResourceLocation> {
   ModelBakery$1(ModelBakery var1) {
   }

   public int a(ModelResourceLocation var1, ModelResourceLocation var2) {
      return var1.toString().compareTo(var2.toString());
   }
}
