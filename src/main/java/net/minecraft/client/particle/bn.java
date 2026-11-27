package net.minecraft.client.particle;

import java.util.Random;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;

public class bn extends ae {
   private static final Random bKD = new Random();
   private int bKE = 128;

   protected bn(World var1, double var2, double var4, double var6, double var8, double var10, double var12) {
      super(var1, var2, var4, var6, 0.5 - bKD.nextDouble(), var10, 0.5 - bKD.nextDouble());
      this.ug *= 0.2F;
      if (var8 == 0.0 && var12 == 0.0) {
         this.uf *= 0.1F;
         this.uh *= 0.1F;
      }

      this.bJC *= 0.75F;
      this.bJB = (int)(8.0 / (Math.random() * 0.8 + 0.2));
      this.cvK = false;
   }

   @Override
   public void a(WorldRenderer var1, Entity var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      float var9 = ((float)this.bJA + var3) / (float)this.bJB * 32.0F;
      var9 = net.minecraft.util.bt.I(var9, 0.0F, 1.0F);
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

      this.ct(this.bKE + (7 - this.bJA * 8 / this.bJB));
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

   public void cw(int var1) {
      this.bKE = var1;
   }
}
