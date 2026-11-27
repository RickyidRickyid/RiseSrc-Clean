package net.minecraft.client.model;

import net.minecraft.entity.Entity;
import net.minecraft.util.bt;

public class ar extends d {
   public ag bGe;
   public ag bGf;
   public ag bGg;
   public ag bGh;
   public ag bGi;
   public ag bGj;

   public ar(float var1) {
      this(var1, 0.0F, 64, 64);
   }

   public ar(float var1, float var2, int var3, int var4) {
      this.bGe = new ag(this).F(var3, var4);
      this.bGe.g(0.0F, 0.0F + var2, 0.0F);
      this.bGe.E(0, 0).a(-4.0F, -10.0F, -4.0F, 8, 10, 8, var1);
      this.bGj = new ag(this).F(var3, var4);
      this.bGj.g(0.0F, var2 - 2.0F, 0.0F);
      this.bGj.E(24, 0).a(-1.0F, -1.0F, -6.0F, 2, 4, 2, var1);
      this.bGe.a(this.bGj);
      this.bGf = new ag(this).F(var3, var4);
      this.bGf.g(0.0F, 0.0F + var2, 0.0F);
      this.bGf.E(16, 20).a(-4.0F, 0.0F, -3.0F, 8, 12, 6, var1);
      this.bGf.E(0, 38).a(-4.0F, 0.0F, -3.0F, 8, 18, 6, var1 + 0.5F);
      this.bGg = new ag(this).F(var3, var4);
      this.bGg.g(0.0F, 0.0F + var2 + 2.0F, 0.0F);
      this.bGg.E(44, 22).a(-8.0F, -2.0F, -2.0F, 4, 8, 4, var1);
      this.bGg.E(44, 22).a(4.0F, -2.0F, -2.0F, 4, 8, 4, var1);
      this.bGg.E(40, 38).a(-4.0F, 2.0F, -2.0F, 8, 4, 4, var1);
      this.bGh = new ag(this, 0, 22).F(var3, var4);
      this.bGh.g(-2.0F, 12.0F + var2, 0.0F);
      this.bGh.a(-2.0F, 0.0F, -2.0F, 4, 12, 4, var1);
      this.bGi = new ag(this, 0, 22).F(var3, var4);
      this.bGi.bFi = true;
      this.bGi.g(2.0F, 12.0F + var2, 0.0F);
      this.bGi.a(-2.0F, 0.0F, -2.0F, 4, 12, 4, var1);
   }

   @Override
   public void a(Entity var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      this.a(var2, var3, var4, var5, var6, var7, var1);
      this.bGe.aa(var7);
      this.bGf.aa(var7);
      this.bGh.aa(var7);
      this.bGi.aa(var7);
      this.bGg.aa(var7);
   }

   @Override
   public void a(float var1, float var2, float var3, float var4, float var5, float var6, Entity var7) {
      this.bGe.bFe = var4 / (180.0F / (float)Math.PI);
      this.bGe.bFd = var5 / (180.0F / (float)Math.PI);
      this.bGg.bFb = 3.0F;
      this.bGg.bFc = -1.0F;
      this.bGg.bFd = -0.75F;
      this.bGh.bFd = bt.bB(var1 * 0.6662F) * 1.4F * var2 * 0.5F;
      this.bGi.bFd = bt.bB(var1 * 0.6662F + (float) Math.PI) * 1.4F * var2 * 0.5F;
      this.bGh.bFe = 0.0F;
      this.bGi.bFe = 0.0F;
   }
}
