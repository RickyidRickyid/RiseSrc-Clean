package net.minecraft.client.particle;

import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;

public class v extends ae {
   private final IBlockState bJo;
   private net.minecraft.util.b bJp;

   protected v(World var1, double var2, double var4, double var6, double var8, double var10, double var12, IBlockState var14) {
      super(var1, var2, var4, var6, var8, var10, var12);
      this.bJo = var14;
      this.a(net.minecraft.client.d.BL().Cq().JK().A(var14));
      this.bJD = var14.dg().aWa;
      this.bJE = this.bJF = this.bJG = 0.6F;
      this.bJC /= 2.0F;
   }

   public v J(net.minecraft.util.b var1) {
      this.bJp = var1;
      if (this.bJo.dg() == Blocks.cOu) {
         return this;
      } else {
         int var2 = this.bJo.dg().d((net.minecraft.world.l)this.bes, var1);
         this.bJE *= (float)(var2 >> 16 & 0xFF) / 255.0F;
         this.bJF *= (float)(var2 >> 8 & 0xFF) / 255.0F;
         this.bJG *= (float)(var2 & 0xFF) / 255.0F;
         return this;
      }
   }

   public v Jh() {
      this.bJp = new net.minecraft.util.b(this.gW, this.gX, this.gY);
      Block var1 = this.bJo.dg();
      if (var1 == Blocks.cOu) {
         return this;
      } else {
         int var2 = var1.e(this.bJo);
         this.bJE *= (float)(var2 >> 16 & 0xFF) / 255.0F;
         this.bJF *= (float)(var2 >> 8 & 0xFF) / 255.0F;
         this.bJG *= (float)(var2 & 0xFF) / 255.0F;
         return this;
      }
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

   @Override
   public int af(float var1) {
      int var2 = super.af(var1);
      int var3 = 0;
      if (this.bes.aJ(this.bJp)) {
         var3 = this.bes.b(this.bJp, 0);
      }

      return var2 == 0 ? var3 : var2;
   }
}
