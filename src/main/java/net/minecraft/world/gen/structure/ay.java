package net.minecraft.world.gen.structure;

import com.google.common.collect.Lists;
import java.util.List;
import java.util.Random;

public class ay extends ar {
   public aw dUy;
   public List<aw> dUz;
   public List<aw> dUA;
   public List<y> dUB = Lists.newArrayList();

   public ay() {
   }

   public ay(Random var1, int var2, int var3) {
      super(var1, var2, var3);
      this.dUz = Lists.newArrayList();

      for (aw var7 : ai.dUm) {
         var7.dUv = 0;
         this.dUz.add(var7);
      }

      this.dUA = Lists.newArrayList();

      for (aw var11 : ai.dUn) {
         var11.dUv = 0;
         this.dUA.add(var11);
      }
   }

   @Override
   protected void O(net.minecraft.nbt.n var1) {
      super.O(var1);
   }

   @Override
   protected void N(net.minecraft.nbt.n var1) {
      super.N(var1);
   }
}
