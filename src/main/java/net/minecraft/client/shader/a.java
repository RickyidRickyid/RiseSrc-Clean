package net.minecraft.client.shader;

import java.nio.ByteBuffer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.texture.TextureUtil;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import org.lwjgl.opengl.GL11;

public class a {
   public int cpy;
   public int cpz;
   public int cpA;
   public int cpB;
   public boolean cpC;
   public int cpD;
   public int cpE;
   public int cpF;
   public float[] cpG;
   public int cpH;
   private int apW = 1;

   public a(int var1, int var2, boolean var3) {
      this.cpC = var3;
      this.cpD = -1;
      this.cpE = -1;
      this.cpF = -1;
      this.cpG = new float[4];
      this.cpG[0] = 1.0F;
      this.cpG[1] = 1.0F;
      this.cpG[2] = 1.0F;
      this.cpG[3] = 0.0F;
      this.ak(var1, var2);
   }

   public a(int var1, int var2, boolean var3, int var4) {
      this(var1 / var4, var2 / var4, var3);
      this.apW = var4;
   }

   public boolean aj(int var1, int var2) {
      return var1 / this.apW != this.cpA || var2 / this.apW != this.cpB;
   }

   public void ak(int var1, int var2) {
      if (!OpenGlHelper.Lk()) {
         this.cpA = var1;
         this.cpB = var2;
      } else {
         GlStateManager.Kq();
         if (this.cpD >= 0) {
            this.RW();
         }

         this.al(var1, var2);
         this.RX();
         OpenGlHelper.Z(OpenGlHelper.bPO, 0);
      }
   }

   public void RW() {
      if (OpenGlHelper.Lk()) {
         this.RZ();
         this.Sa();
         if (this.cpF > -1) {
            OpenGlHelper.dc(this.cpF);
            this.cpF = -1;
         }

         if (this.cpE > -1) {
            TextureUtil.cO(this.cpE);
            this.cpE = -1;
         }

         if (this.cpD > -1) {
            OpenGlHelper.Z(OpenGlHelper.bPO, 0);
            OpenGlHelper.dd(this.cpD);
            this.cpD = -1;
         }
      }
   }

   public void al(int var1, int var2) {
      this.cpA = var1;
      this.cpB = var2;
      this.cpy = var1;
      this.cpz = var2;
      if (!OpenGlHelper.Lk()) {
         this.Sb();
      } else {
         this.cpD = OpenGlHelper.Li();
         this.cpE = TextureUtil.Po();
         if (this.cpC) {
            this.cpF = OpenGlHelper.Lj();
         }

         this.ec(9728);
         GlStateManager.ap(this.cpE);
         GL11.glTexImage2D(3553, 0, 32856, this.cpy, this.cpz, 0, 6408, 5121, (ByteBuffer)null);
         OpenGlHelper.Z(OpenGlHelper.bPO, this.cpD);
         OpenGlHelper.a(OpenGlHelper.bPO, OpenGlHelper.bPQ, 3553, this.cpE, 0);
         if (this.cpC) {
            OpenGlHelper.aa(OpenGlHelper.bPP, this.cpF);
            OpenGlHelper.n(OpenGlHelper.bPP, 33190, this.cpy, this.cpz);
            OpenGlHelper.o(OpenGlHelper.bPO, OpenGlHelper.bPR, OpenGlHelper.bPP, this.cpF);
         }

         this.Sb();
         this.RZ();
      }
   }

   public void ec(int var1) {
      if (OpenGlHelper.Lk()) {
         this.cpH = var1;
         GlStateManager.ap(this.cpE);
         GL11.glTexParameterf(3553, 10241, (float)var1);
         GL11.glTexParameterf(3553, 10240, (float)var1);
         GL11.glTexParameterf(3553, 10242, 10496.0F);
         GL11.glTexParameterf(3553, 10243, 10496.0F);
         GlStateManager.ap(0);
      }
   }

   public void RX() {
      int var1 = OpenGlHelper.de(OpenGlHelper.bPO);
      if (var1 != OpenGlHelper.bPS) {
         if (var1 == OpenGlHelper.bPT) {
            throw new RuntimeException("GL_FRAMEBUFFER_INCOMPLETE_ATTACHMENT");
         } else if (var1 == OpenGlHelper.bPU) {
            throw new RuntimeException("GL_FRAMEBUFFER_INCOMPLETE_MISSING_ATTACHMENT");
         } else if (var1 == OpenGlHelper.bPV) {
            throw new RuntimeException("GL_FRAMEBUFFER_INCOMPLETE_DRAW_BUFFER");
         } else if (var1 == OpenGlHelper.bPW) {
            throw new RuntimeException("GL_FRAMEBUFFER_INCOMPLETE_READ_BUFFER");
         } else {
            throw new RuntimeException("glCheckFramebufferStatus returned unknown status:" + var1);
         }
      }
   }

   public void RY() {
      if (OpenGlHelper.Lk()) {
         GlStateManager.ap(this.cpE);
      }
   }

   public void RZ() {
      if (OpenGlHelper.Lk()) {
         GlStateManager.ap(0);
      }
   }

   public void aA(boolean var1) {
      if (OpenGlHelper.Lk()) {
         OpenGlHelper.Z(OpenGlHelper.bPO, this.cpD);
         if (var1) {
            GlStateManager.i(0, 0, this.cpA, this.cpB);
         }
      }
   }

   public void Sa() {
      if (OpenGlHelper.Lk()) {
         OpenGlHelper.Z(OpenGlHelper.bPO, 0);
      }
   }

   public void i(float var1, float var2, float var3, float var4) {
      this.cpG[0] = var1;
      this.cpG[1] = var2;
      this.cpG[2] = var3;
      this.cpG[3] = var4;
   }

   public void am(int var1, int var2) {
      this.c(var1, var2, true);
   }

   public void c(int var1, int var2, boolean var3) {
      if (OpenGlHelper.Lk()) {
         GlStateManager.a(true, true, true, false);
         GlStateManager.Kp();
         GlStateManager.ao(false);
         GlStateManager.cR(5889);
         GlStateManager.KG();
         GlStateManager.e(0.0, (double)var1, (double)var2, 0.0, 1000.0, 3000.0);
         GlStateManager.cR(5888);
         GlStateManager.KG();
         GlStateManager.j(0.0F, 0.0F, -2000.0F);
         GlStateManager.i(0, 0, var1, var2);
         GlStateManager.Kz();
         GlStateManager.Km();
         GlStateManager.Kk();
         if (var3) {
            GlStateManager.ul();
            GlStateManager.Kn();
         }

         GlStateManager.e(1.0F, 1.0F, 1.0F, 1.0F);
         this.RY();
         float var4 = (float)var1;
         float var5 = (float)var2;
         float var6 = (float)this.cpA / (float)this.cpy;
         float var7 = (float)this.cpB / (float)this.cpz;
         Tessellator var8 = Tessellator.LU();
         WorldRenderer var9 = var8.LV();
         var9.a(7, DefaultVertexFormats.cfg);
         var9.H(0.0, (double)var5, 0.0).s(0.0, 0.0).s(255, 255, 255, 255).Mj();
         var9.H((double)var4, (double)var5, 0.0).s((double)var6, 0.0).s(255, 255, 255, 255).Mj();
         var9.H((double)var4, 0.0, 0.0).s((double)var6, (double)var7).s(255, 255, 255, 255).Mj();
         var9.H(0.0, 0.0, 0.0).s(0.0, (double)var7).s(255, 255, 255, 255).Mj();
         var8.qu();
         this.RZ();
         GlStateManager.ao(true);
         GlStateManager.a(true, true, true, true);
      }
   }

   public void Sb() {
      this.aA(true);
      GlStateManager.c(this.cpG[0], this.cpG[1], this.cpG[2], this.cpG[3]);
      short var1 = 16384;
      if (this.cpC) {
         GlStateManager.an(1.0);
         var1 |= 256;
      }

      GlStateManager.cQ(var1);
      this.Sa();
   }

   public int getSize() {
      return this.apW;
   }
}
