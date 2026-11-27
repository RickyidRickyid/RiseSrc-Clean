package net.minecraft.client.model;

import net.minecraft.entity.Entity;
import net.minecraft.util.bt;

public class g extends d {
   private final ag[] bCi = new ag[12];
   private final ag bCj;

   public g() {
      for (int var1 = 0; var1 < this.bCi.length; var1++) {
         this.bCi[var1] = new ag(this, 0, 16);
         this.bCi[var1].a(0.0F, 0.0F, 0.0F, 2, 8, 2);
      }

      this.bCj = new ag(this, 0, 0);
      this.bCj.a(-4.0F, -4.0F, -4.0F, 8, 8, 8);
   }

   @Override
   public void a(Entity var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      this.a(var2, var3, var4, var5, var6, var7, var1);
      this.bCj.aa(var7);

      for (int var8 = 0; var8 < this.bCi.length; var8++) {
         this.bCi[var8].aa(var7);
      }
   }

   @Override
   public void a(float var1, float var2, float var3, float var4, float var5, float var6, Entity var7) {
      float var8 = var3 * (float) Math.PI * -0.1F;

      for (int var9 = 0; var9 < 4; var9++) {
         this.bCi[var9].bFb = -2.0F + bt.bB(((float)(var9 * 2) + var3) * 0.25F);
         this.bCi[var9].bFa = bt.bB(var8) * 9.0F;
         this.bCi[var9].bFc = bt.bx(var8) * 9.0F;
         var8++;
      }

      var8 = (float) (Math.PI / 4) + var3 * (float) Math.PI * 0.03F;

      for (int var12 = 4; var12 < 8; var12++) {
         this.bCi[var12].bFb = 2.0F + bt.bB(((float)(var12 * 2) + var3) * 0.25F);
         this.bCi[var12].bFa = bt.bB(var8) * 7.0F;
         this.bCi[var12].bFc = bt.bx(var8) * 7.0F;
         var8++;
      }

      var8 = 0.47123894F + var3 * (float) Math.PI * -0.05F;

      for (int var13 = 8; var13 < 12; var13++) {
         this.bCi[var13].bFb = 11.0F + bt.bB(((float)var13 * 1.5F + var3) * 0.5F);
         this.bCi[var13].bFa = bt.bB(var8) * 5.0F;
         this.bCi[var13].bFc = bt.bx(var8) * 5.0F;
         var8++;
      }

      this.bCj.bFe = var4 / (180.0F / (float)Math.PI);
      this.bCj.bFd = var5 / (180.0F / (float)Math.PI);
   }
}
