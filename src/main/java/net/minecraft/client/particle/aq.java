package net.minecraft.client.particle;

import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;

public class aq extends ae {
   float bKc;

   protected aq(World var1, double var2, double var4, double var6, double var8, double var10, double var12) {
      this(var1, var2, var4, var6, var8, var10, var12, 2.0F);
   }

   protected aq(World var1, double var2, double var4, double var6, double var8, double var10, double var12, float var14) {
      super(var1, var2, var4, var6, 0.0, 0.0, 0.0);
      this.uf *= 0.01F;
      this.ug *= 0.01F;
      this.uh *= 0.01F;
      this.ug += 0.1;
      this.bJC *= 0.75F;
      this.bJC *= var14;
      this.bKc = this.bJC;
      this.bJB = 16;
      this.cvK = false;
      this.ct(80);
   }

   @Override
   public void a(WorldRenderer var1, Entity var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      float var9 = ((float)this.bJA + var3) / (float)this.bJB * 32.0F;
      var9 = net.minecraft.util.bt.I(var9, 0.0F, 1.0F);
      this.bJC = this.bKc * var9;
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
      if (this.gX == this.aTr) {
         this.uf *= 1.1;
         this.uh *= 1.1;
      }

      this.uf *= 0.86F;
      this.ug *= 0.86F;
      this.uh *= 0.86F;
      if (this.aO) {
         this.uf *= 0.7F;
         this.uh *= 0.7F;
      }
   }
}
