package net.minecraft.client.particle;

import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;

public class q extends ae {
   float bJn;

   protected q(World var1, double var2, double var4, double var6, double var8, double var10, double var12) {
      this(var1, var2, var4, var6, var8, var10, var12, 1.0F);
   }

   protected q(World var1, double var2, double var4, double var6, double var8, double var10, double var12, float var14) {
      super(var1, var2, var4, var6, 0.0, 0.0, 0.0);
      this.uf *= 0.1F;
      this.ug *= 0.1F;
      this.uh *= 0.1F;
      this.uf += var8 * 0.4;
      this.ug += var10 * 0.4;
      this.uh += var12 * 0.4;
      this.bJE = this.bJF = this.bJG = (float)(Math.random() * 0.3F + 0.6F);
      this.bJC *= 0.75F;
      this.bJC *= var14;
      this.bJn = this.bJC;
      this.bJB = (int)(6.0 / (Math.random() * 0.8 + 0.6));
      this.bJB = (int)((float)this.bJB * var14);
      this.cvK = false;
      this.ct(65);
      this.DY();
   }

   @Override
   public void a(WorldRenderer var1, Entity var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      float var9 = ((float)this.bJA + var3) / (float)this.bJB * 32.0F;
      var9 = net.minecraft.util.bt.I(var9, 0.0F, 1.0F);
      this.bJC = this.bJn * var9;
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

      this.A(this.uf, this.ug, this.uh);
      this.bJF = (float)((double)this.bJF * 0.96);
      this.bJG = (float)((double)this.bJG * 0.9);
      this.uf *= 0.7F;
      this.ug *= 0.7F;
      this.uh *= 0.7F;
      this.ug -= 0.02F;
      if (this.aO) {
         this.uf *= 0.7F;
         this.uh *= 0.7F;
      }
   }
}
