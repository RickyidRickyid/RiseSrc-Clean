package net.minecraft.client.model;

import net.minecraft.entity.Entity;
import net.minecraft.util.bt;

public class q extends d {
   private static final int[][] bDg = new int[][]{{4, 3, 2}, {6, 4, 5}, {3, 3, 1}, {1, 2, 1}};
   private static final int[][] bDh = new int[][]{{0, 0}, {0, 5}, {0, 14}, {0, 18}};
   private static final int bDi = bDg.length;
   private final ag[] bDj = new ag[bDi];

   public q() {
      float var1 = -3.5F;

      for (int var2 = 0; var2 < this.bDj.length; var2++) {
         this.bDj[var2] = new ag(this, bDh[var2][0], bDh[var2][1]);
         this.bDj[var2].a((float)bDg[var2][0] * -0.5F, 0.0F, (float)bDg[var2][2] * -0.5F, bDg[var2][0], bDg[var2][1], bDg[var2][2]);
         this.bDj[var2].g(0.0F, (float)(24 - bDg[var2][1]), var1);
         if (var2 < this.bDj.length - 1) {
            var1 += (float)(bDg[var2][2] + bDg[var2 + 1][2]) * 0.5F;
         }
      }
   }

   @Override
   public void a(Entity var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      this.a(var2, var3, var4, var5, var6, var7, var1);

      for (int var8 = 0; var8 < this.bDj.length; var8++) {
         this.bDj[var8].aa(var7);
      }
   }

   @Override
   public void a(float var1, float var2, float var3, float var4, float var5, float var6, Entity var7) {
      for (int var8 = 0; var8 < this.bDj.length; var8++) {
         this.bDj[var8].bFe = bt.bB(var3 * 0.9F + (float)var8 * 0.15F * (float) Math.PI) * (float) Math.PI * 0.01F * (float)(1 + Math.abs(var8 - 2));
         this.bDj[var8].bFa = bt.bx(var3 * 0.9F + (float)var8 * 0.15F * (float) Math.PI) * (float) Math.PI * 0.1F * (float)Math.abs(var8 - 2);
      }
   }
}
