package net.minecraft.entity.monster;

import java.util.Random;
import net.minecraft.entity.ai.bk;

class n extends net.minecraft.entity.ai.e {
   private final k cHG;

   public n(k var1) {
      this.cHG = var1;
      this.eO(1);
   }

   @Override
   public boolean Xo() {
      bk var1 = this.cHG.VE();
      if (!var1.XX()) {
         return true;
      } else {
         double var2 = var1.getX() - this.cHG.gW;
         double var4 = var1.getY() - this.cHG.gX;
         double var6 = var1.getZ() - this.cHG.gY;
         double var8 = var2 * var2 + var4 * var4 + var6 * var6;
         return var8 < 1.0 || var8 > 3600.0;
      }
   }

   @Override
   public boolean Xp() {
      return false;
   }

   @Override
   public void Xs() {
      Random var1 = this.cHG.Wn();
      double var2 = this.cHG.gW + (double)((var1.nextFloat() * 2.0F - 1.0F) * 16.0F);
      double var4 = this.cHG.gX + (double)((var1.nextFloat() * 2.0F - 1.0F) * 16.0F);
      double var6 = this.cHG.gY + (double)((var1.nextFloat() * 2.0F - 1.0F) * 16.0F);
      this.cHG.VE().k(var2, var4, var6, 1.0);
   }
}
