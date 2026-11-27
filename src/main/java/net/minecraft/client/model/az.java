package net.minecraft.client.model;

import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.util.Vec3;

public class az {
   public ax[] bCs;
   public int bGC;
   private boolean bGD;

   public az(ax[] var1) {
      this.bCs = var1;
      this.bGC = var1.length;
   }

   public az(ax[] var1, int var2, int var3, int var4, int var5, float var6, float var7) {
      this(var1);
      float var8 = 0.0F / var6;
      float var9 = 0.0F / var7;
      var1[0] = var1[0].k((float)var4 / var6 - var8, (float)var3 / var7 + var9);
      var1[1] = var1[1].k((float)var2 / var6 + var8, (float)var3 / var7 + var9);
      var1[2] = var1[2].k((float)var2 / var6 + var8, (float)var5 / var7 - var9);
      var1[3] = var1[3].k((float)var4 / var6 - var8, (float)var5 / var7 - var9);
   }

   public void HU() {
      ax[] var1 = new ax[this.bCs.length];

      for (int var2 = 0; var2 < this.bCs.length; var2++) {
         var1[var2] = this.bCs[this.bCs.length - var2 - 1];
      }

      this.bCs = var1;
   }

   public void b(WorldRenderer var1, float var2) {
      Vec3 var3 = this.bCs[1].bGx.s(this.bCs[0].bGx);
      Vec3 var4 = this.bCs[1].bGx.s(this.bCs[2].bGx);
      Vec3 var5 = var4.u(var3).auD();
      float var6 = (float)var5.dDW;
      float var7 = (float)var5.dDX;
      float var8 = (float)var5.dDY;
      if (this.bGD) {
         var6 = -var6;
         var7 = -var7;
         var8 = -var8;
      }

      if (net.minecraft.src.a.aps()) {
         var1.a(7, net.optifine.shaders.aa.ezD);
      } else {
         var1.a(7, DefaultVertexFormats.cfa);
      }

      for (int var9 = 0; var9 < 4; var9++) {
         ax var10 = this.bCs[var9];
         var1.H(var10.bGx.dDW * (double)var2, var10.bGx.dDX * (double)var2, var10.bGx.dDY * (double)var2)
            .s((double)var10.bGy, (double)var10.bGz)
            .n(var6, var7, var8)
            .Mj();
      }

      Tessellator.LU().qu();
   }
}
