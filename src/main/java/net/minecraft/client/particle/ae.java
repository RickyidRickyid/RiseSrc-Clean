package net.minecraft.client.particle;

import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;

public class ae extends Entity {
   protected int bJw;
   protected int bJx;
   protected float bJy;
   protected float bJz;
   protected int bJA;
   protected int bJB;
   protected float bJC;
   protected float bJD;
   protected float bJE;
   protected float bJF;
   protected float bJG;
   protected float bJH = 1.0F;
   protected TextureAtlasSprite bJI;
   public static double bJJ;
   public static double bJK;
   public static double bJL;

   protected ae(World var1, double var2, double var4, double var6) {
      super(var1);
      this.p(0.2F, 0.2F);
      this.setPosition(var2, var4, var6);
      this.cvC = this.aTq = var2;
      this.cvD = this.aTr = var4;
      this.cvE = this.aTs = var6;
      this.bJE = this.bJF = this.bJG = 1.0F;
      this.bJy = this.tc.nextFloat() * 3.0F;
      this.bJz = this.tc.nextFloat() * 3.0F;
      this.bJC = (this.tc.nextFloat() * 0.5F + 0.5F) * 2.0F;
      this.bJB = (int)(4.0F / (this.tc.nextFloat() * 0.9F + 0.1F));
      this.bJA = 0;
   }

   public ae(World var1, double var2, double var4, double var6, double var8, double var10, double var12) {
      this(var1, var2, var4, var6);
      this.uf = var8 + (Math.random() * 2.0 - 1.0) * 0.4F;
      this.ug = var10 + (Math.random() * 2.0 - 1.0) * 0.4F;
      this.uh = var12 + (Math.random() * 2.0 - 1.0) * 0.4F;
      float var14 = (float)(Math.random() + Math.random() + 1.0) * 0.15F;
      float var15 = net.minecraft.util.bt.aG(this.uf * this.uf + this.ug * this.ug + this.uh * this.uh);
      this.uf = this.uf / (double)var15 * (double)var14 * 0.4F;
      this.ug = this.ug / (double)var15 * (double)var14 * 0.4F + 0.1F;
      this.uh = this.uh / (double)var15 * (double)var14 * 0.4F;
   }

   public ae ah(float var1) {
      this.uf *= (double)var1;
      this.ug = (this.ug - 0.1F) * (double)var1 + 0.1F;
      this.uh *= (double)var1;
      return this;
   }

   public ae ai(float var1) {
      this.p(0.2F * var1, 0.2F * var1);
      this.bJC *= var1;
      return this;
   }

   public void h(float var1, float var2, float var3) {
      this.bJE = var1;
      this.bJF = var2;
      this.bJG = var3;
   }

   public void aj(float var1) {
      if (this.bJH == 1.0F && var1 < 1.0F) {
         net.minecraft.client.d.BL().bkl.c(this);
      } else if (this.bJH < 1.0F && var1 == 1.0F) {
         net.minecraft.client.d.BL().bkl.d(this);
      }

      this.bJH = var1;
   }

   public float Ji() {
      return this.bJE;
   }

   public float Jj() {
      return this.bJF;
   }

   public float Jk() {
      return this.bJG;
   }

   public float mO() {
      return this.bJH;
   }

   @Override
   protected boolean Jl() {
      return false;
   }

   @Override
   protected void Jm() {
   }

   @Override
   public void DY() {
      this.aTq = this.gW;
      this.aTr = this.gX;
      this.aTs = this.gY;
      if (this.bJA++ >= this.bJB) {
         this.Uf();
      }

      this.ug = this.ug - 0.04 * (double)this.bJD;
      this.A(this.uf, this.ug, this.uh);
      this.uf *= 0.98F;
      this.ug *= 0.98F;
      this.uh *= 0.98F;
      if (this.aO) {
         this.uf *= 0.7F;
         this.uh *= 0.7F;
      }
   }

   public void a(WorldRenderer var1, Entity var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      float var9 = (float)this.bJw / 16.0F;
      float var10 = var9 + 0.0624375F;
      float var11 = (float)this.bJx / 16.0F;
      float var12 = var11 + 0.0624375F;
      float var13 = 0.1F * this.bJC;
      if (this.bJI != null) {
         var9 = this.bJI.OK();
         var10 = this.bJI.OL();
         var11 = this.bJI.OM();
         var12 = this.bJI.ON();
      }

      float var14 = (float)(this.aTq + (this.gW - this.aTq) * (double)var3 - bJJ);
      float var15 = (float)(this.aTr + (this.gX - this.aTr) * (double)var3 - bJK);
      float var16 = (float)(this.aTs + (this.gY - this.aTs) * (double)var3 - bJL);
      int var17 = this.af(var3);
      int var18 = var17 >> 16 & 65535;
      int var19 = var17 & 65535;
      var1.H((double)(var14 - var4 * var13 - var7 * var13), (double)(var15 - var5 * var13), (double)(var16 - var6 * var13 - var8 * var13))
         .s((double)var10, (double)var12)
         .g(this.bJE, this.bJF, this.bJG, this.bJH)
         .ac(var18, var19)
         .Mj();
      var1.H((double)(var14 - var4 * var13 + var7 * var13), (double)(var15 + var5 * var13), (double)(var16 - var6 * var13 + var8 * var13))
         .s((double)var10, (double)var11)
         .g(this.bJE, this.bJF, this.bJG, this.bJH)
         .ac(var18, var19)
         .Mj();
      var1.H((double)(var14 + var4 * var13 + var7 * var13), (double)(var15 + var5 * var13), (double)(var16 + var6 * var13 + var8 * var13))
         .s((double)var9, (double)var11)
         .g(this.bJE, this.bJF, this.bJG, this.bJH)
         .ac(var18, var19)
         .Mj();
      var1.H((double)(var14 + var4 * var13 - var7 * var13), (double)(var15 - var5 * var13), (double)(var16 + var6 * var13 - var8 * var13))
         .s((double)var9, (double)var12)
         .g(this.bJE, this.bJF, this.bJG, this.bJH)
         .ac(var18, var19)
         .Mj();
   }

   public int Jd() {
      return 0;
   }

   @Override
   public void d(net.minecraft.nbt.n var1) {
   }

   @Override
   public void e(net.minecraft.nbt.n var1) {
   }

   public void a(TextureAtlasSprite var1) {
      int var2 = this.Jd();
      if (var2 == 1) {
         this.bJI = var1;
      } else {
         throw new RuntimeException("Invalid call to Particle.setTex, use coordinate methods");
      }
   }

   public void ct(int var1) {
      if (this.Jd() != 0) {
         throw new RuntimeException("Invalid call to Particle.setMiscTex");
      } else {
         this.bJw = var1 % 16;
         this.bJx = var1 / 16;
      }
   }

   public void Jn() {
      this.bJw++;
   }

   @Override
   public boolean Jo() {
      return false;
   }

   @Override
   public String toString() {
      return this.getClass().getSimpleName()
         + ", Pos ("
         + this.gW
         + ","
         + this.gX
         + ","
         + this.gY
         + "), RGBA ("
         + this.bJE
         + ","
         + this.bJF
         + ","
         + this.bJG
         + ","
         + this.bJH
         + "), Age "
         + this.bJA;
   }
}
