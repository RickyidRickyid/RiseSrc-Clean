package net.minecraft.client.resources.model;

import com.google.common.collect.Lists;
import java.util.Collections;
import java.util.List;

public class WeightedBakedModel$Builder {
   private final List<WeightedBakedModel$MyWeighedRandomItem> cjB = Lists.newArrayList();

   public WeightedBakedModel$Builder b(IBakedModel var1, int var2) {
      this.cjB.add(new WeightedBakedModel$MyWeighedRandomItem(var1, var2));
      return this;
   }

   public WeightedBakedModel Rs() {
      Collections.sort(this.cjB);
      return new WeightedBakedModel(this.cjB);
   }

   public IBakedModel Rt() {
      return this.cjB.get(0).cjC;
   }
}
