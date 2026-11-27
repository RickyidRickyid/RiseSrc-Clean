package net.minecraft.client.particle;

import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.world.World;

public class i extends ae {
   protected i(World var1, double var2, double var4, double var6, Item var8) {
      this(var1, var2, var4, var6, var8, 0);
   }

   protected i(World var1, double var2, double var4, double var6, double var8, double var10, double var12, Item var14, int var15) {
      this(var1, var2, var4, var6, var14, var15);
      this.uf *= 0.1F;
      this.ug *= 0.1F;
      this.uh *= 0.1F;
      this.uf += var8;
      this.ug += var10;
      this.uh += var12;
   }

   protected i(World var1, double var2, double var4, double var6, Item var8, int var9) {
      super(var1, var2, var4, var6, 0.0, 0.0, 0.0);
      this.a(net.minecraft.client.d.BL().Cs().Oe().a(var8, var9));
      this.bJE = this.bJF = this.bJG = 1.0F;
      this.bJD = Blocks.cQb.aWa;
      this.bJC /= 2.0F;
   }

   @Override
   public int Jd() {
      return 1;
   }

   @Override
   public void a(WorldRenderer var1, Entity var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      float var9 = ((float)this.bJw + this.bJy / 4.0F) / 16.0F;
      float var10 = var9 + 0.015609375F;
      float var11 = ((float)this.bJx + this.bJz / 4.0F) / 16.0F;
      float var12 = var11 + 0.015609375F;
      float var13 = 0.1F * this.bJC;
      if (this.bJI != null) {
         var9 = this.bJI.ao((double)(this.bJy / 4.0F * 16.0F));
         var10 = this.bJI.ao((double)((this.bJy + 1.0F) / 4.0F * 16.0F));
         var11 = this.bJI.ap((double)(this.bJz / 4.0F * 16.0F));
         var12 = this.bJI.ap((double)((this.bJz + 1.0F) / 4.0F * 16.0F));
      }

      float var14 = (float)(this.aTq + (this.gW - this.aTq) * (double)var3 - bJJ);
      float var15 = (float)(this.aTr + (this.gX - this.aTr) * (double)var3 - bJK);
      float var16 = (float)(this.aTs + (this.gY - this.aTs) * (double)var3 - bJL);
      int var17 = this.af(var3);
      int var18 = var17 >> 16 & 65535;
      int var19 = var17 & 65535;
      var1.H((double)(var14 - var4 * var13 - var7 * var13), (double)(var15 - var5 * var13), (double)(var16 - var6 * var13 - var8 * var13))
         .s((double)var9, (double)var12)
         .g(this.bJE, this.bJF, this.bJG, 1.0F)
         .ac(var18, var19)
         .Mj();
      var1.H((double)(var14 - var4 * var13 + var7 * var13), (double)(var15 + var5 * var13), (double)(var16 - var6 * var13 + var8 * var13))
         .s((double)var9, (double)var11)
         .g(this.bJE, this.bJF, this.bJG, 1.0F)
         .ac(var18, var19)
         .Mj();
      var1.H((double)(var14 + var4 * var13 + var7 * var13), (double)(var15 + var5 * var13), (double)(var16 + var6 * var13 + var8 * var13))
         .s((double)var10, (double)var11)
         .g(this.bJE, this.bJF, this.bJG, 1.0F)
         .ac(var18, var19)
         .Mj();
      var1.H((double)(var14 + var4 * var13 - var7 * var13), (double)(var15 - var5 * var13), (double)(var16 + var6 * var13 - var8 * var13))
         .s((double)var10, (double)var12)
         .g(this.bJE, this.bJF, this.bJG, 1.0F)
         .ac(var18, var19)
         .Mj();
   }
}
