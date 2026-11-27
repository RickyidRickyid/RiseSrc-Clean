package net.minecraft.stats;

class i implements d {
   @Override
   public String hj(int var1) {
      double var2 = (double)var1 / 100.0;
      double var4 = var2 / 1000.0;
      return var4 > 0.5 ? f.dsL.format(var4) + " km" : (var2 > 0.5 ? f.dsL.format(var2) + " m" : var1 + " cm");
   }
}
