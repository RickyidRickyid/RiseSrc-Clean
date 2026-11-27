package net.minecraft.client.renderer.culling;

import java.nio.FloatBuffer;
import net.minecraft.client.renderer.GLAllocation;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.bt;

public class ClippingHelperImpl extends ClippingHelper {
   private static final ClippingHelperImpl bXz = new ClippingHelperImpl();
   private final FloatBuffer bXA = GLAllocation.cG(16);
   private final FloatBuffer bXB = GLAllocation.cG(16);
   private final FloatBuffer bXC = GLAllocation.cG(16);

   public static ClippingHelper NU() {
      bXz.init();
      return bXz;
   }

   private void c(float[] var1) {
      float var2 = bt.bK(var1[0] * var1[0] + var1[1] * var1[1] + var1[2] * var1[2]);
      var1[0] /= var2;
      var1[1] /= var2;
      var1[2] /= var2;
      var1[3] /= var2;
   }

   public void init() {
      this.bXA.clear();
      this.bXB.clear();
      this.bXC.clear();
      GlStateManager.a(2983, this.bXA);
      GlStateManager.a(2982, this.bXB);
      float[] var1 = this.bXw;
      float[] var2 = this.bXx;
      this.bXA.flip().limit(16);
      this.bXA.get(var1);
      this.bXB.flip().limit(16);
      this.bXB.get(var2);
      this.bXy[0] = var2[0] * var1[0] + var2[1] * var1[4] + var2[2] * var1[8] + var2[3] * var1[12];
      this.bXy[1] = var2[0] * var1[1] + var2[1] * var1[5] + var2[2] * var1[9] + var2[3] * var1[13];
      this.bXy[2] = var2[0] * var1[2] + var2[1] * var1[6] + var2[2] * var1[10] + var2[3] * var1[14];
      this.bXy[3] = var2[0] * var1[3] + var2[1] * var1[7] + var2[2] * var1[11] + var2[3] * var1[15];
      this.bXy[4] = var2[4] * var1[0] + var2[5] * var1[4] + var2[6] * var1[8] + var2[7] * var1[12];
      this.bXy[5] = var2[4] * var1[1] + var2[5] * var1[5] + var2[6] * var1[9] + var2[7] * var1[13];
      this.bXy[6] = var2[4] * var1[2] + var2[5] * var1[6] + var2[6] * var1[10] + var2[7] * var1[14];
      this.bXy[7] = var2[4] * var1[3] + var2[5] * var1[7] + var2[6] * var1[11] + var2[7] * var1[15];
      this.bXy[8] = var2[8] * var1[0] + var2[9] * var1[4] + var2[10] * var1[8] + var2[11] * var1[12];
      this.bXy[9] = var2[8] * var1[1] + var2[9] * var1[5] + var2[10] * var1[9] + var2[11] * var1[13];
      this.bXy[10] = var2[8] * var1[2] + var2[9] * var1[6] + var2[10] * var1[10] + var2[11] * var1[14];
      this.bXy[11] = var2[8] * var1[3] + var2[9] * var1[7] + var2[10] * var1[11] + var2[11] * var1[15];
      this.bXy[12] = var2[12] * var1[0] + var2[13] * var1[4] + var2[14] * var1[8] + var2[15] * var1[12];
      this.bXy[13] = var2[12] * var1[1] + var2[13] * var1[5] + var2[14] * var1[9] + var2[15] * var1[13];
      this.bXy[14] = var2[12] * var1[2] + var2[13] * var1[6] + var2[14] * var1[10] + var2[15] * var1[14];
      this.bXy[15] = var2[12] * var1[3] + var2[13] * var1[7] + var2[14] * var1[11] + var2[15] * var1[15];
      float[] var3 = this.bXv[0];
      var3[0] = this.bXy[3] - this.bXy[0];
      var3[1] = this.bXy[7] - this.bXy[4];
      var3[2] = this.bXy[11] - this.bXy[8];
      var3[3] = this.bXy[15] - this.bXy[12];
      this.c(var3);
      float[] var4 = this.bXv[1];
      var4[0] = this.bXy[3] + this.bXy[0];
      var4[1] = this.bXy[7] + this.bXy[4];
      var4[2] = this.bXy[11] + this.bXy[8];
      var4[3] = this.bXy[15] + this.bXy[12];
      this.c(var4);
      float[] var5 = this.bXv[2];
      var5[0] = this.bXy[3] + this.bXy[1];
      var5[1] = this.bXy[7] + this.bXy[5];
      var5[2] = this.bXy[11] + this.bXy[9];
      var5[3] = this.bXy[15] + this.bXy[13];
      this.c(var5);
      float[] var6 = this.bXv[3];
      var6[0] = this.bXy[3] - this.bXy[1];
      var6[1] = this.bXy[7] - this.bXy[5];
      var6[2] = this.bXy[11] - this.bXy[9];
      var6[3] = this.bXy[15] - this.bXy[13];
      this.c(var6);
      float[] var7 = this.bXv[4];
      var7[0] = this.bXy[3] - this.bXy[2];
      var7[1] = this.bXy[7] - this.bXy[6];
      var7[2] = this.bXy[11] - this.bXy[10];
      var7[3] = this.bXy[15] - this.bXy[14];
      this.c(var7);
      float[] var8 = this.bXv[5];
      var8[0] = this.bXy[3] + this.bXy[2];
      var8[1] = this.bXy[7] + this.bXy[6];
      var8[2] = this.bXy[11] + this.bXy[10];
      var8[3] = this.bXy[15] + this.bXy[14];
      this.c(var8);
   }
}
