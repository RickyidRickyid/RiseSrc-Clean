package net.minecraft.client.model;

import java.util.Random;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import net.minecraft.util.bt;

public class s extends d {
   ag bCF;
   ag[] bDm = new ag[9];

   public s() {
      byte var1 = -16;
      this.bCF = new ag(this, 0, 0);
      this.bCF.a(-8.0F, -8.0F, -8.0F, 16, 16, 16);
      this.bCF.bFb += 8.0F;
      Random var2 = new Random(1660L);

      for (int var3 = 0; var3 < this.bDm.length; var3++) {
         this.bDm[var3] = new ag(this, 0, 0);
         float var4 = (((float)(var3 % 3) - (float)(var3 / 3 % 2) * 0.5F + 0.25F) / 2.0F * 2.0F - 1.0F) * 5.0F;
         float var5 = ((float)(var3 / 3) / 2.0F * 2.0F - 1.0F) * 5.0F;
         int var6 = var2.nextInt(7) + 8;
         this.bDm[var3].a(-1.0F, 0.0F, -1.0F, 2, var6, 2);
         this.bDm[var3].bFa = var4;
         this.bDm[var3].bFc = var5;
         this.bDm[var3].bFb = 15.0F;
      }
   }

   @Override
   public void a(float var1, float var2, float var3, float var4, float var5, float var6, Entity var7) {
      for (int var8 = 0; var8 < this.bDm.length; var8++) {
         this.bDm[var8].bFd = 0.2F * bt.bx(var3 * 0.3F + (float)var8) + 0.4F;
      }
   }

   @Override
   public void a(Entity var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      this.a(var2, var3, var4, var5, var6, var7, var1);
      GlStateManager.KH();
      GlStateManager.j(0.0F, 0.6F, 0.0F);
      this.bCF.aa(var7);

      for (ag var11 : this.bDm) {
         var11.aa(var7);
      }

      GlStateManager.KI();
   }
}
