package net.minecraft.stats;

class h implements d {
   @Override
   public String hj(int var1) {
      double var2 = (double)var1 / 20.0;
      double var4 = var2 / 60.0;
      double var6 = var4 / 60.0;
      double var8 = var6 / 24.0;
      double var10 = var8 / 365.0;
      return var10 > 0.5
         ? f.dsL.format(var10) + " y"
         : (var8 > 0.5 ? f.dsL.format(var8) + " d" : (var6 > 0.5 ? f.dsL.format(var6) + " h" : (var4 > 0.5 ? f.dsL.format(var4) + " m" : var2 + " s")));
   }
}
