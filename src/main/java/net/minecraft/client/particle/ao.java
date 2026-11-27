package net.minecraft.client.particle;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.entity.Entity;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.World;

public class ao extends ae {
   private static final ResourceLocation bJY = new ResourceLocation("textures/particle/footprint.png");
   private int bJZ;
   private final int bKa;
   private final TextureManager bKb;

   protected ao(TextureManager var1, World var2, double var3, double var5, double var7) {
      super(var2, var3, var5, var7, 0.0, 0.0, 0.0);
      this.bKb = var1;
      this.uf = this.ug = this.uh = 0.0;
      this.bKa = 200;
   }

   @Override
   public void a(WorldRenderer var1, Entity var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      float var9 = ((float)this.bJZ + var3) / (float)this.bKa;
      var9 *= var9;
      float var10 = 2.0F - var9 * 2.0F;
      if (var10 > 1.0F) {
         var10 = 1.0F;
      }

      var10 *= 0.2F;
      GlStateManager.Km();
      float var11 = 0.125F;
      float var12 = (float)(this.gW - bJJ);
      float var13 = (float)(this.gX - bJK);
      float var14 = (float)(this.gY - bJL);
      float var15 = this.bes.aR(new net.minecraft.util.b(this));
      this.bKb.a(bJY);
      GlStateManager.uk();
      GlStateManager.R(770, 771);
      var1.a(7, DefaultVertexFormats.cfg);
      var1.H((double)(var12 - 0.125F), (double)var13, (double)(var14 + 0.125F)).s(0.0, 1.0).g(var15, var15, var15, var10).Mj();
      var1.H((double)(var12 + 0.125F), (double)var13, (double)(var14 + 0.125F)).s(1.0, 1.0).g(var15, var15, var15, var10).Mj();
      var1.H((double)(var12 + 0.125F), (double)var13, (double)(var14 - 0.125F)).s(1.0, 0.0).g(var15, var15, var15, var10).Mj();
      var1.H((double)(var12 - 0.125F), (double)var13, (double)(var14 - 0.125F)).s(0.0, 0.0).g(var15, var15, var15, var10).Mj();
      Tessellator.LU().qu();
      GlStateManager.ul();
      GlStateManager.Kl();
   }

   @Override
   public void DY() {
      this.bJZ++;
      if (this.bJZ == this.bKa) {
         this.Uf();
      }
   }

   @Override
   public int Jd() {
      return 3;
   }
}
