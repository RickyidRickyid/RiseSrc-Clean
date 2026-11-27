package net.minecraft.world.biome;

import net.minecraft.util.df;

public class m extends df {
   public Class<? extends net.minecraft.entity.p> bXM;
   public int dKL;
   public int dKM;

   public m(Class<? extends net.minecraft.entity.p> var1, int var2, int var3, int var4) {
      super(var2);
      this.bXM = var1;
      this.dKL = var3;
      this.dKM = var4;
   }

   @Override
   public String toString() {
      return this.bXM.getSimpleName() + "*(" + this.dKL + "-" + this.dKM + "):" + this.dEh;
   }
}
