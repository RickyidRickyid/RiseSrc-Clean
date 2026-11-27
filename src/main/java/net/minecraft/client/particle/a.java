package net.minecraft.client.particle;

import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.item.Item;
import net.minecraft.world.World;

public class a extends ae {
   protected a(World var1, double var2, double var4, double var6, Item var8) {
      super(var1, var2, var4, var6, 0.0, 0.0, 0.0);
      this.a(net.minecraft.client.d.BL().Cs().Oe().g(var8));
      this.bJE = this.bJF = this.bJG = 1.0F;
      this.uf = this.ug = this.uh = 0.0;
      this.bJD = 0.0F;
      this.bJB = 80;
   }

   @Override
   public int Jd() {
      return 1;
   }

   @Override
   public void a(WorldRenderer var1, Entity var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      float var9 = this.bJI.OK();
      float var10 = this.bJI.OL();
      float var11 = this.bJI.OM();
      float var12 = this.bJI.ON();
      float var13 = 0.5F;
      float var14 = (float)(this.aTq + (this.gW - this.aTq) * (double)var3 - bJJ);
      float var15 = (float)(this.aTr + (this.gX - this.aTr) * (double)var3 - bJK);
      float var16 = (float)(this.aTs + (this.gY - this.aTs) * (double)var3 - bJL);
      int var17 = this.af(var3);
      int var18 = var17 >> 16 & 65535;
      int var19 = var17 & 65535;
      var1.H((double)(var14 - var4 * 0.5F - var7 * 0.5F), (double)(var15 - var5 * 0.5F), (double)(var16 - var6 * 0.5F - var8 * 0.5F))
         .s((double)var10, (double)var12)
         .g(this.bJE, this.bJF, this.bJG, 1.0F)
         .ac(var18, var19)
         .Mj();
      var1.H((double)(var14 - var4 * 0.5F + var7 * 0.5F), (double)(var15 + var5 * 0.5F), (double)(var16 - var6 * 0.5F + var8 * 0.5F))
         .s((double)var10, (double)var11)
         .g(this.bJE, this.bJF, this.bJG, 1.0F)
         .ac(var18, var19)
         .Mj();
      var1.H((double)(var14 + var4 * 0.5F + var7 * 0.5F), (double)(var15 + var5 * 0.5F), (double)(var16 + var6 * 0.5F + var8 * 0.5F))
         .s((double)var9, (double)var11)
         .g(this.bJE, this.bJF, this.bJG, 1.0F)
         .ac(var18, var19)
         .Mj();
      var1.H((double)(var14 + var4 * 0.5F - var7 * 0.5F), (double)(var15 - var5 * 0.5F), (double)(var16 + var6 * 0.5F - var8 * 0.5F))
         .s((double)var9, (double)var12)
         .g(this.bJE, this.bJF, this.bJG, 1.0F)
         .ac(var18, var19)
         .Mj();
   }
}
