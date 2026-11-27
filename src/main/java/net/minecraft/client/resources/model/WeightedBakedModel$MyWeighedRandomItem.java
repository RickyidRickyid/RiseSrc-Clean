package net.minecraft.client.resources.model;

import com.google.common.collect.ComparisonChain;
import net.minecraft.util.ao;
import net.minecraft.util.df;

class WeightedBakedModel$MyWeighedRandomItem extends df implements Comparable<WeightedBakedModel$MyWeighedRandomItem> {
   protected final IBakedModel cjC;

   public WeightedBakedModel$MyWeighedRandomItem(IBakedModel var1, int var2) {
      super(var2);
      this.cjC = var1;
   }

   public int a(WeightedBakedModel$MyWeighedRandomItem var1) {
      return ComparisonChain.start().compare(var1.dEh, this.dEh).compare(this.Ru(), var1.Ru()).result();
   }

   protected int Ru() {
      int var1 = this.cjC.QW().size();

      for (ao var5 : ao.values()) {
         var1 += this.cjC.p(var5).size();
      }

      return var1;
   }

   @Override
   public String toString() {
      return "MyWeighedRandomItem{weight=" + this.dEh + ", model=" + this.cjC + "}";
   }
}
