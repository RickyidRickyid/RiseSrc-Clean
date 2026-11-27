package net.optifine;

import java.util.Comparator;
import net.minecraft.util.bt;

public class g implements Comparator<net.minecraft.world.b> {
   private final int dYU;
   private final int dYV;
   private final double dYW;
   private final double dYX;

   public g(int var1, int var2, double var3, double var5) {
      this.dYU = var1;
      this.dYV = var2;
      this.dYW = var3;
      this.dYX = 1.0 - bt.aj(Math.abs(var5) / (Math.PI / 2), 0.0, 1.0);
   }

   public int a(net.minecraft.world.b var1, net.minecraft.world.b var2) {
      int var3 = this.d(var1);
      int var4 = this.d(var2);
      return var3 - var4;
   }

   private int d(net.minecraft.world.b var1) {
      int var2 = var1.dFa - this.dYU;
      int var3 = var1.dFb - this.dYV;
      int var4 = var2 * var2 + var3 * var3;
      double var5 = bt.z((double)var3, (double)var2);
      double var7 = Math.abs(var5 - this.dYW);
      if (var7 > Math.PI) {
         var7 = (Math.PI * 2) - var7;
      }

      return (int)((double)var4 * 1000.0 * this.dYX * var7 * var7);
   }
}
