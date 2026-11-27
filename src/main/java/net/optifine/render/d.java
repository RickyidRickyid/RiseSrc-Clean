package net.optifine.render;

import net.minecraft.client.renderer.GLAllocation;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import net.minecraft.util.Vec3;
import org.lwjgl.opengl.GL11;

public class d {
   private final net.minecraft.client.d ewV;
   private boolean ewW = false;
   private boolean ewX = false;
   int bRy;
   private Vec3 ewY;
   float kb;
   private boolean ewZ = false;
   private int exa = 0;
   private Vec3 exb = new Vec3(-1.0, -1.0, -1.0);
   private double exc = 0.0;
   private double exd = 0.0;
   private double exe = 0.0;
   private int exf = -1;

   public d(net.minecraft.client.d var1) {
      this.ewV = var1;
      this.exf = GLAllocation.cC(1);
   }

   public void a(boolean var1, int var2, float var3, Vec3 var4) {
      this.ewX = var1;
      this.bRy = var2;
      this.kb = var3;
      this.ewY = var4;
   }

   public boolean aEw() {
      if (!this.ewW) {
         return true;
      } else if (this.ewX != this.ewZ) {
         return true;
      } else if (this.bRy >= this.exa + 20) {
         return true;
      } else if (Math.abs(this.ewY.dDW - this.exb.dDW) > 0.003) {
         return true;
      } else if (Math.abs(this.ewY.dDX - this.exb.dDX) > 0.003) {
         return true;
      } else if (Math.abs(this.ewY.dDY - this.exb.dDY) > 0.003) {
         return true;
      } else {
         Entity var1 = this.ewV.Co();
         boolean var2 = this.exd + (double)var1.getEyeHeight() < 128.0 + (double)(this.ewV.aLB.clN * 128.0F);
         boolean var3 = var1.aTr + (double)var1.getEyeHeight() < 128.0 + (double)(this.ewV.aLB.clN * 128.0F);
         return var3 != var2;
      }
   }

   public void aEx() {
      GL11.glNewList(this.exf, 4864);
   }

   public void aEy() {
      GL11.glEndList();
      this.ewZ = this.ewX;
      this.exa = this.bRy;
      this.exb = this.ewY;
      this.exc = this.ewV.Co().aTq;
      this.exd = this.ewV.Co().aTr;
      this.exe = this.ewV.Co().aTs;
      this.ewW = true;
      GlStateManager.KJ();
   }

   public void aEz() {
      Entity var1 = this.ewV.Co();
      double var2 = var1.aTq + (var1.gW - var1.aTq) * (double)this.kb;
      double var4 = var1.aTr + (var1.gX - var1.aTr) * (double)this.kb;
      double var6 = var1.aTs + (var1.gY - var1.aTs) * (double)this.kb;
      double var8 = (double)((float)(this.bRy - this.exa) + this.kb);
      float var10 = (float)(var2 - this.exc + var8 * 0.03);
      float var11 = (float)(var4 - this.exd);
      float var12 = (float)(var6 - this.exe);
      GlStateManager.KH();
      if (this.ewX) {
         GlStateManager.j(-var10 / 12.0F, -var11, -var12 / 12.0F);
      } else {
         GlStateManager.j(-var10, -var11, -var12);
      }

      GlStateManager.cU(this.exf);
      GlStateManager.KI();
      GlStateManager.KJ();
   }

   public void aX() {
      this.ewW = false;
   }
}
