package net.minecraft.client.particle;

import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;

public class bj extends ae {
   float bKB;

   bj(World var1, double var2, double var4, double var6, double var8, double var10, double var12) {
      this(var1, var2, var4, var6, var8, var10, var12, 1.0F);
   }

   protected bj(World var1, double var2, double var4, double var6, double var8, double var10, double var12, float var14) {
      super(var1, var2, var4, var6, 0.0, 0.0, 0.0);
      this.uf *= 0.1F;
      this.ug *= 0.1F;
      this.uh *= 0.1F;
      this.uf += var8;
      this.ug += var10;
      this.uh += var12;
      this.bJE = this.bJF = this.bJG = (float)(Math.random() * 0.3F);
      this.bJC *= 0.75F;
      this.bJC *= var14;
      this.bKB = this.bJC;
      this.bJB = (int)(8.0 / (Math.random() * 0.8 + 0.2));
      this.bJB = (int)((float)this.bJB * var14);
      this.cvK = false;
   }

   @Override
   public void a(WorldRenderer var1, Entity var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      float var9 = ((float)this.bJA + var3) / (float)this.bJB * 32.0F;
      var9 = net.minecraft.util.bt.I(var9, 0.0F, 1.0F);
      this.bJC = this.bKB * var9;
      super.a(var1, var2, var3, var4, var5, var6, var7, var8);
   }

   @Override
   public void DY() {
      this.aTq = this.gW;
      this.aTr = this.gX;
      this.aTs = this.gY;
      if (this.bJA++ >= this.bJB) {
         this.Uf();
      }

      this.ct(7 - this.bJA * 8 / this.bJB);
      this.ug += 0.004;
      this.A(this.uf, this.ug, this.uh);
      if (this.gX == this.aTr) {
         this.uf *= 1.1;
         this.uh *= 1.1;
      }

      this.uf *= 0.96F;
      this.ug *= 0.96F;
      this.uh *= 0.96F;
      if (this.aO) {
         this.uf *= 0.7F;
         this.uh *= 0.7F;
      }
   }
}
