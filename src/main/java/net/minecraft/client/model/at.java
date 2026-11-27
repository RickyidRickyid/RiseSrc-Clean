package net.minecraft.client.model;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.bt;

public class at extends d {
   private final ag[] bGn;
   private final ag[] bGo;

   public at(float var1) {
      this.bBQ = 64;
      this.bBR = 64;
      this.bGn = new ag[3];
      this.bGn[0] = new ag(this, 0, 16);
      this.bGn[0].a(-10.0F, 3.9F, -0.5F, 20, 3, 3, var1);
      this.bGn[1] = new ag(this).F(this.bBQ, this.bBR);
      this.bGn[1].g(-2.0F, 6.9F, -0.5F);
      this.bGn[1].E(0, 22).a(0.0F, 0.0F, 0.0F, 3, 10, 3, var1);
      this.bGn[1].E(24, 22).a(-4.0F, 1.5F, 0.5F, 11, 2, 2, var1);
      this.bGn[1].E(24, 22).a(-4.0F, 4.0F, 0.5F, 11, 2, 2, var1);
      this.bGn[1].E(24, 22).a(-4.0F, 6.5F, 0.5F, 11, 2, 2, var1);
      this.bGn[2] = new ag(this, 12, 22);
      this.bGn[2].a(0.0F, 0.0F, 0.0F, 3, 6, 3, var1);
      this.bGo = new ag[3];
      this.bGo[0] = new ag(this, 0, 0);
      this.bGo[0].a(-4.0F, -4.0F, -4.0F, 8, 8, 8, var1);
      this.bGo[1] = new ag(this, 32, 0);
      this.bGo[1].a(-4.0F, -4.0F, -4.0F, 6, 6, 6, var1);
      this.bGo[1].bFa = -8.0F;
      this.bGo[1].bFb = 4.0F;
      this.bGo[2] = new ag(this, 32, 0);
      this.bGo[2].a(-4.0F, -4.0F, -4.0F, 6, 6, 6, var1);
      this.bGo[2].bFa = 10.0F;
      this.bGo[2].bFb = 4.0F;
   }

   @Override
   public void a(Entity var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      this.a(var2, var3, var4, var5, var6, var7, var1);

      for (ag var11 : this.bGo) {
         var11.aa(var7);
      }

      for (ag var15 : this.bGn) {
         var15.aa(var7);
      }
   }

   @Override
   public void a(float var1, float var2, float var3, float var4, float var5, float var6, Entity var7) {
      float var8 = bt.bB(var3 * 0.1F);
      this.bGn[1].bFd = (0.065F + 0.05F * var8) * (float) Math.PI;
      this.bGn[2].g(-2.0F, 6.9F + bt.bB(this.bGn[1].bFd) * 10.0F, -0.5F + bt.bx(this.bGn[1].bFd) * 10.0F);
      this.bGn[2].bFd = (0.265F + 0.1F * var8) * (float) Math.PI;
      this.bGo[0].bFe = var4 / (180.0F / (float)Math.PI);
      this.bGo[0].bFd = var5 / (180.0F / (float)Math.PI);
   }

   @Override
   public void a(EntityLivingBase var1, float var2, float var3, float var4) {
      net.minecraft.entity.boss.d var5 = (net.minecraft.entity.boss.d)var1;

      for (int var6 = 1; var6 < 3; var6++) {
         this.bGo[var6].bFe = (var5.eW(var6 - 1) - var1.cxY) / (180.0F / (float)Math.PI);
         this.bGo[var6].bFd = var5.eX(var6 - 1) / (180.0F / (float)Math.PI);
      }
   }
}
