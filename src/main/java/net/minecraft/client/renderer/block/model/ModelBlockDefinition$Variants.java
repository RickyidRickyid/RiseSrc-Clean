package net.minecraft.client.renderer.block.model;

import java.util.List;

public class ModelBlockDefinition$Variants {
   final String bVD;
   private final List<ModelBlockDefinition$Variant> bVE;

   public ModelBlockDefinition$Variants(String var1, List<ModelBlockDefinition$Variant> var2) {
      this.bVD = var1;
      this.bVE = var2;
   }

   public List<ModelBlockDefinition$Variant> Nm() {
      return this.bVE;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else {
         return !(var1 instanceof ModelBlockDefinition$Variants var2) ? false : this.bVD.equals(var2.bVD) && this.bVE.equals(var2.bVE);
      }
   }

   @Override
   public int hashCode() {
      int var1 = this.bVD.hashCode();
      return 31 * var1 + this.bVE.hashCode();
   }
}
