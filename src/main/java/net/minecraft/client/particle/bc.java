package net.minecraft.client.particle;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;

public class bc extends ae {
   private final Entity bKr;
   private final Entity bKs;
   private int bKo;
   private final int bKt;
   private final float bKu;
   private final RenderManager bKv = net.minecraft.client.d.BL().Cr();

   public bc(World var1, Entity var2, Entity var3, float var4) {
      super(var1, var2.gW, var2.gX, var2.gY, var2.uf, var2.ug, var2.uh);
      this.bKr = var2;
      this.bKs = var3;
      this.bKt = 3;
      this.bKu = var4;
   }

   @Override
   public void a(WorldRenderer var1, Entity var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      net.optifine.shaders.s var9 = null;
      if (net.minecraft.src.a.aps()) {
         var9 = net.optifine.shaders.ah.eFU;
         net.optifine.shaders.ah.aL(this.bKr);
      }

      float var10 = ((float)this.bKo + var3) / (float)this.bKt;
      var10 *= var10;
      double var11 = this.bKr.gW;
      double var13 = this.bKr.gX;
      double var15 = this.bKr.gY;
      double var17 = this.bKs.cvC + (this.bKs.gW - this.bKs.cvC) * (double)var3;
      double var19 = this.bKs.cvD + (this.bKs.gX - this.bKs.cvD) * (double)var3 + (double)this.bKu;
      double var21 = this.bKs.cvE + (this.bKs.gY - this.bKs.cvE) * (double)var3;
      double var23 = var11 + (var17 - var11) * (double)var10;
      double var25 = var13 + (var19 - var13) * (double)var10;
      double var27 = var15 + (var21 - var15) * (double)var10;
      int var29 = this.af(var3);
      int var30 = var29 % 65536;
      int var31 = var29 / 65536;
      OpenGlHelper.a(OpenGlHelper.bQh, (float)var30 / 1.0F, (float)var31 / 1.0F);
      GlStateManager.e(1.0F, 1.0F, 1.0F, 1.0F);
      var23 -= bJJ;
      var25 -= bJK;
      var27 -= bJL;
      this.bKv.e(this.bKr, (double)((float)var23), (double)((float)var25), (double)((float)var27), this.bKr.pn, var3);
      if (net.minecraft.src.a.aps()) {
         net.optifine.shaders.ah.aM(null);
         net.optifine.shaders.ah.e(var9);
      }
   }

   @Override
   public void DY() {
      this.bKo++;
      if (this.bKo == this.bKt) {
         this.Uf();
      }
   }

   @Override
   public int Jd() {
      return 3;
   }
}
