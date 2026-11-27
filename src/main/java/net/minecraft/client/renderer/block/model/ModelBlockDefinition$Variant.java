package net.minecraft.client.renderer.block.model;

import net.minecraft.client.resources.model.ModelRotation;
import net.minecraft.util.ResourceLocation;

public class ModelBlockDefinition$Variant {
   private final ResourceLocation bVz;
   private final ModelRotation bVA;
   private final boolean bVB;
   private final int bVC;

   public ModelBlockDefinition$Variant(ResourceLocation var1, ModelRotation var2, boolean var3, int var4) {
      this.bVz = var1;
      this.bVA = var2;
      this.bVB = var3;
      this.bVC = var4;
   }

   public ResourceLocation Nj() {
      return this.bVz;
   }

   public ModelRotation Nk() {
      return this.bVA;
   }

   public boolean Nl() {
      return this.bVB;
   }

   public int CX() {
      return this.bVC;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else {
         return !(var1 instanceof ModelBlockDefinition$Variant var2) ? false : this.bVz.equals(var2.bVz) && this.bVA == var2.bVA && this.bVB == var2.bVB;
      }
   }

   @Override
   public int hashCode() {
      int var1 = this.bVz.hashCode();
      var1 = 31 * var1 + (this.bVA != null ? this.bVA.hashCode() : 0);
      return 31 * var1 + (this.bVB ? 1 : 0);
   }
}
