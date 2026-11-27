package net.minecraft.client.particle;

import net.minecraft.world.World;

public class bt extends bf {
   protected bt(World var1, double var2, double var4, double var6, double var8, double var10, double var12) {
      super(var1, var2, var4, var6);
      this.bJD = 0.04F;
      this.Jn();
      if (var10 == 0.0 && (var8 != 0.0 || var12 != 0.0)) {
         this.uf = var8;
         this.ug = var10 + 0.1;
         this.uh = var12;
      }
   }
}
