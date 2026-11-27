package net.minecraft.client.model;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;

public class w extends d {
   public ag bEf;
   public ag bEg;
   public ag bEh;
   public ag bEi;
   public ag bEj;
   public ag bEk;

   public w() {
      this(0.0F);
   }

   public w(float var1) {
      this(var1, -7.0F);
   }

   public w(float var1, float var2) {
      short var3 = 128;
      short var4 = 128;
      this.bEf = new ag(this).F(128, 128);
      this.bEf.g(0.0F, 0.0F + var2, -2.0F);
      this.bEf.E(0, 0).a(-4.0F, -12.0F, -5.5F, 8, 10, 8, var1);
      this.bEf.E(24, 0).a(-1.0F, -5.0F, -7.5F, 2, 4, 2, var1);
      this.bEg = new ag(this).F(128, 128);
      this.bEg.g(0.0F, 0.0F + var2, 0.0F);
      this.bEg.E(0, 40).a(-9.0F, -2.0F, -6.0F, 18, 12, 11, var1);
      this.bEg.E(0, 70).a(-4.5F, 10.0F, -3.0F, 9, 5, 6, var1 + 0.5F);
      this.bEh = new ag(this).F(128, 128);
      this.bEh.g(0.0F, -7.0F, 0.0F);
      this.bEh.E(60, 21).a(-13.0F, -2.5F, -3.0F, 4, 30, 6, var1);
      this.bEi = new ag(this).F(128, 128);
      this.bEi.g(0.0F, -7.0F, 0.0F);
      this.bEi.E(60, 58).a(9.0F, -2.5F, -3.0F, 4, 30, 6, var1);
      this.bEj = new ag(this, 0, 22).F(128, 128);
      this.bEj.g(-4.0F, 18.0F + var2, 0.0F);
      this.bEj.E(37, 0).a(-3.5F, -3.0F, -3.0F, 6, 16, 5, var1);
      this.bEk = new ag(this, 0, 22).F(128, 128);
      this.bEk.bFi = true;
      this.bEk.E(60, 0).g(5.0F, 18.0F + var2, 0.0F);
      this.bEk.a(-3.5F, -3.0F, -3.0F, 6, 16, 5, var1);
   }

   @Override
   public void a(Entity var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      this.a(var2, var3, var4, var5, var6, var7, var1);
      this.bEf.aa(var7);
      this.bEg.aa(var7);
      this.bEj.aa(var7);
      this.bEk.aa(var7);
      this.bEh.aa(var7);
      this.bEi.aa(var7);
   }

   @Override
   public void a(float var1, float var2, float var3, float var4, float var5, float var6, Entity var7) {
      this.bEf.bFe = var4 / (180.0F / (float)Math.PI);
      this.bEf.bFd = var5 / (180.0F / (float)Math.PI);
      this.bEj.bFd = -1.5F * this.j(var1, 13.0F) * var2;
      this.bEk.bFd = 1.5F * this.j(var1, 13.0F) * var2;
      this.bEj.bFe = 0.0F;
      this.bEk.bFe = 0.0F;
   }

   @Override
   public void a(EntityLivingBase var1, float var2, float var3, float var4) {
      net.minecraft.entity.monster.w var5 = (net.minecraft.entity.monster.w)var1;
      int var6 = var5.aaf();
      if (var6 > 0) {
         this.bEh.bFd = -2.0F + 1.5F * this.j((float)var6 - var4, 10.0F);
         this.bEi.bFd = -2.0F + 1.5F * this.j((float)var6 - var4, 10.0F);
      } else {
         int var7 = var5.aag();
         if (var7 > 0) {
            this.bEh.bFd = -0.8F + 0.025F * this.j((float)var7, 70.0F);
            this.bEi.bFd = 0.0F;
         } else {
            this.bEh.bFd = (-0.2F + 1.5F * this.j(var2, 13.0F)) * var3;
            this.bEi.bFd = (-0.2F - 1.5F * this.j(var2, 13.0F)) * var3;
         }
      }
   }

   private float j(float var1, float var2) {
      return (Math.abs(var1 % var2 - var2 * 0.5F) - var2 * 0.25F) / (var2 * 0.25F);
   }
}
