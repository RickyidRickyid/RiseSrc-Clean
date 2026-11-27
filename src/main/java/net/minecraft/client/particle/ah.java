package net.minecraft.client.particle;

import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;

public class ah extends ae {
   protected ah(World var1, double var2, double var4, double var6) {
      super(var1, var2, var4, var6);
      this.bJB = 4;
   }

   @Override
   public void a(WorldRenderer var1, Entity var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      float var9 = 0.25F;
      float var10 = 0.5F;
      float var11 = 0.125F;
      float var12 = 0.375F;
      float var13 = 7.1F * net.minecraft.util.bt.bx(((float)this.bJA + var3 - 1.0F) * 0.25F * (float) Math.PI);
      this.bJH = 0.6F - ((float)this.bJA + var3 - 1.0F) * 0.25F * 0.5F;
      float var14 = (float)(this.aTq + (this.gW - this.aTq) * (double)var3 - bJJ);
      float var15 = (float)(this.aTr + (this.gX - this.aTr) * (double)var3 - bJK);
      float var16 = (float)(this.aTs + (this.gY - this.aTs) * (double)var3 - bJL);
      int var17 = this.af(var3);
      int var18 = var17 >> 16 & 65535;
      int var19 = var17 & 65535;
      var1.H((double)(var14 - var4 * var13 - var7 * var13), (double)(var15 - var5 * var13), (double)(var16 - var6 * var13 - var8 * var13))
         .s(0.5, 0.375)
         .g(this.bJE, this.bJF, this.bJG, this.bJH)
         .ac(var18, var19)
         .Mj();
      var1.H((double)(var14 - var4 * var13 + var7 * var13), (double)(var15 + var5 * var13), (double)(var16 - var6 * var13 + var8 * var13))
         .s(0.5, 0.125)
         .g(this.bJE, this.bJF, this.bJG, this.bJH)
         .ac(var18, var19)
         .Mj();
      var1.H((double)(var14 + var4 * var13 + var7 * var13), (double)(var15 + var5 * var13), (double)(var16 + var6 * var13 + var8 * var13))
         .s(0.25, 0.125)
         .g(this.bJE, this.bJF, this.bJG, this.bJH)
         .ac(var18, var19)
         .Mj();
      var1.H((double)(var14 + var4 * var13 - var7 * var13), (double)(var15 - var5 * var13), (double)(var16 + var6 * var13 - var8 * var13))
         .s(0.25, 0.375)
         .g(this.bJE, this.bJF, this.bJG, this.bJH)
         .ac(var18, var19)
         .Mj();
   }
}
