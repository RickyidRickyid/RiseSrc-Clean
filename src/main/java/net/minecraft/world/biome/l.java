package net.minecraft.world.biome;

public class l {
   public float dKJ;
   public float dKK;

   public l(float var1, float var2) {
      this.dKJ = var1;
      this.dKK = var2;
   }

   public l axT() {
      return new l(this.dKJ * 0.8F, this.dKK * 0.6F);
   }
}
