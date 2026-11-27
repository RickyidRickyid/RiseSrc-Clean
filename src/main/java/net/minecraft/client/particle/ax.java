package net.minecraft.client.particle;

import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;

public class ax extends ae {
   private final float bKl;

   protected ax(World var1, double var2, double var4, double var6) {
      super(var1, var2, var4, var6, 0.0, 0.0, 0.0);
      this.uf *= 0.8F;
      this.ug *= 0.8F;
      this.uh *= 0.8F;
      this.ug = (double)(this.tc.nextFloat() * 0.4F + 0.05F);
      this.bJE = this.bJF = this.bJG = 1.0F;
      this.bJC = this.bJC * (this.tc.nextFloat() * 2.0F + 0.2F);
      this.bKl = this.bJC;
      this.bJB = (int)(16.0 / (Math.random() * 0.8 + 0.2));
      this.cvK = false;
      this.ct(49);
   }

   @Override
   public int af(float var1) {
      float var2 = ((float)this.bJA + var1) / (float)this.bJB;
      var2 = net.minecraft.util.bt.I(var2, 0.0F, 1.0F);
      int var3 = super.af(var1);
      short var4 = 240;
      int var5 = var3 >> 16 & 0xFF;
      return 240 | var5 << 16;
   }

   @Override
   public float ag(float var1) {
      return 1.0F;
   }

   @Override
   public void a(WorldRenderer var1, Entity var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      float var9 = ((float)this.bJA + var3) / (float)this.bJB;
      this.bJC = this.bKl * (1.0F - var9 * var9);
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

      float var1 = (float)this.bJA / (float)this.bJB;
      if (this.tc.nextFloat() > var1) {
         this.bes.a(net.minecraft.util.as.dAx, this.gW, this.gX, this.gY, this.uf, this.ug, this.uh);
      }

      this.ug -= 0.03;
      this.A(this.uf, this.ug, this.uh);
      this.uf *= 0.999F;
      this.ug *= 0.999F;
      this.uh *= 0.999F;
      if (this.aO) {
         this.uf *= 0.7F;
         this.uh *= 0.7F;
      }
   }
}
