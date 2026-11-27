package net.minecraft.client.model;

import net.minecraft.entity.Entity;
import net.minecraft.util.bt;

public class ak extends d {
   private final ag[] bFE = new ag[7];
   private final ag[] bFF;
   private final float[] bFG = new float[7];
   private static final int[][] bFH = new int[][]{{3, 2, 2}, {4, 3, 2}, {6, 4, 3}, {3, 3, 3}, {2, 2, 3}, {2, 1, 2}, {1, 1, 2}};
   private static final int[][] bFI = new int[][]{{0, 0}, {0, 4}, {0, 9}, {0, 16}, {0, 22}, {11, 0}, {13, 4}};

   public ak() {
      float var1 = -3.5F;

      for (int var2 = 0; var2 < this.bFE.length; var2++) {
         this.bFE[var2] = new ag(this, bFI[var2][0], bFI[var2][1]);
         this.bFE[var2].a((float)bFH[var2][0] * -0.5F, 0.0F, (float)bFH[var2][2] * -0.5F, bFH[var2][0], bFH[var2][1], bFH[var2][2]);
         this.bFE[var2].g(0.0F, (float)(24 - bFH[var2][1]), var1);
         this.bFG[var2] = var1;
         if (var2 < this.bFE.length - 1) {
            var1 += (float)(bFH[var2][2] + bFH[var2 + 1][2]) * 0.5F;
         }
      }

      this.bFF = new ag[3];
      this.bFF[0] = new ag(this, 20, 0);
      this.bFF[0].a(-5.0F, 0.0F, (float)bFH[2][2] * -0.5F, 10, 8, bFH[2][2]);
      this.bFF[0].g(0.0F, 16.0F, this.bFG[2]);
      this.bFF[1] = new ag(this, 20, 11);
      this.bFF[1].a(-3.0F, 0.0F, (float)bFH[4][2] * -0.5F, 6, 4, bFH[4][2]);
      this.bFF[1].g(0.0F, 20.0F, this.bFG[4]);
      this.bFF[2] = new ag(this, 20, 18);
      this.bFF[2].a(-3.0F, 0.0F, (float)bFH[4][2] * -0.5F, 6, 5, bFH[1][2]);
      this.bFF[2].g(0.0F, 19.0F, this.bFG[1]);
   }

   @Override
   public void a(Entity var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      this.a(var2, var3, var4, var5, var6, var7, var1);

      for (int var8 = 0; var8 < this.bFE.length; var8++) {
         this.bFE[var8].aa(var7);
      }

      for (int var9 = 0; var9 < this.bFF.length; var9++) {
         this.bFF[var9].aa(var7);
      }
   }

   @Override
   public void a(float var1, float var2, float var3, float var4, float var5, float var6, Entity var7) {
      for (int var8 = 0; var8 < this.bFE.length; var8++) {
         this.bFE[var8].bFe = bt.bB(var3 * 0.9F + (float)var8 * 0.15F * (float) Math.PI) * (float) Math.PI * 0.05F * (float)(1 + Math.abs(var8 - 2));
         this.bFE[var8].bFa = bt.bx(var3 * 0.9F + (float)var8 * 0.15F * (float) Math.PI) * (float) Math.PI * 0.2F * (float)Math.abs(var8 - 2);
      }

      this.bFF[0].bFe = this.bFE[2].bFe;
      this.bFF[1].bFe = this.bFE[4].bFe;
      this.bFF[1].bFa = this.bFE[4].bFa;
      this.bFF[2].bFe = this.bFE[1].bFe;
      this.bFF[2].bFa = this.bFE[1].bFa;
   }
}
