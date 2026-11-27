package net.minecraft.client.particle;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.vertex.VertexFormat;
import net.minecraft.entity.Entity;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.World;

public class av extends ae {
   private static final ResourceLocation bKf = new ResourceLocation("textures/entity/explosion.png");
   private static final VertexFormat bKg = new VertexFormat()
      .a(DefaultVertexFormats.cfk)
      .a(DefaultVertexFormats.cfm)
      .a(DefaultVertexFormats.cfl)
      .a(DefaultVertexFormats.cfn)
      .a(DefaultVertexFormats.cfo)
      .a(DefaultVertexFormats.cfp);
   private int bKh;
   private final int bKi;
   private final TextureManager bKj;
   private final float bKk;

   protected av(TextureManager var1, World var2, double var3, double var5, double var7, double var9, double var11, double var13) {
      super(var2, var3, var5, var7, 0.0, 0.0, 0.0);
      this.bKj = var1;
      this.bKi = 6 + this.tc.nextInt(4);
      this.bJE = this.bJF = this.bJG = this.tc.nextFloat() * 0.6F + 0.4F;
      this.bKk = 1.0F - (float)var9 * 0.5F;
   }

   @Override
   public void a(WorldRenderer var1, Entity var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      int var9 = (int)(((float)this.bKh + var3) * 15.0F / (float)this.bKi);
      if (var9 <= 15) {
         this.bKj.a(bKf);
         float var10 = (float)(var9 % 4) / 4.0F;
         float var11 = var10 + 0.24975F;
         float var12 = (float)(var9 / 4) / 4.0F;
         float var13 = var12 + 0.24975F;
         float var14 = 2.0F * this.bKk;
         float var15 = (float)(this.aTq + (this.gW - this.aTq) * (double)var3 - bJJ);
         float var16 = (float)(this.aTr + (this.gX - this.aTr) * (double)var3 - bJK);
         float var17 = (float)(this.aTs + (this.gY - this.aTs) * (double)var3 - bJL);
         GlStateManager.e(1.0F, 1.0F, 1.0F, 1.0F);
         GlStateManager.Km();
         RenderHelper.LR();
         var1.a(7, bKg);
         var1.H((double)(var15 - var4 * var14 - var7 * var14), (double)(var16 - var5 * var14), (double)(var17 - var6 * var14 - var8 * var14))
            .s((double)var11, (double)var13)
            .g(this.bJE, this.bJF, this.bJG, 1.0F)
            .ac(0, 240)
            .n(0.0F, 1.0F, 0.0F)
            .Mj();
         var1.H((double)(var15 - var4 * var14 + var7 * var14), (double)(var16 + var5 * var14), (double)(var17 - var6 * var14 + var8 * var14))
            .s((double)var11, (double)var12)
            .g(this.bJE, this.bJF, this.bJG, 1.0F)
            .ac(0, 240)
            .n(0.0F, 1.0F, 0.0F)
            .Mj();
         var1.H((double)(var15 + var4 * var14 + var7 * var14), (double)(var16 + var5 * var14), (double)(var17 + var6 * var14 + var8 * var14))
            .s((double)var10, (double)var12)
            .g(this.bJE, this.bJF, this.bJG, 1.0F)
            .ac(0, 240)
            .n(0.0F, 1.0F, 0.0F)
            .Mj();
         var1.H((double)(var15 + var4 * var14 - var7 * var14), (double)(var16 - var5 * var14), (double)(var17 + var6 * var14 - var8 * var14))
            .s((double)var10, (double)var13)
            .g(this.bJE, this.bJF, this.bJG, 1.0F)
            .ac(0, 240)
            .n(0.0F, 1.0F, 0.0F)
            .Mj();
         Tessellator.LU().qu();
         GlStateManager.Kl();
      }
   }

   @Override
   public int af(float var1) {
      return 61680;
   }

   @Override
   public void DY() {
      this.aTq = this.gW;
      this.aTr = this.gX;
      this.aTs = this.gY;
      this.bKh++;
      if (this.bKh == this.bKi) {
         this.Uf();
      }
   }

   @Override
   public int Jd() {
      return 3;
   }
}
