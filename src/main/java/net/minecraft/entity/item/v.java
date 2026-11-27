package net.minecraft.entity.item;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.as;
import net.minecraft.world.World;

public class v extends Entity {
   public int cHa;
   private EntityLivingBase cHb;

   public v(World var1) {
      super(var1);
      this.cuX = true;
      this.p(0.98F, 0.98F);
   }

   public v(World var1, double var2, double var4, double var6, EntityLivingBase var8) {
      this(var1);
      this.setPosition(var2, var4, var6);
      float var9 = (float)(Math.random() * Math.PI * 2.0);
      this.uf = (double)(-((float)Math.sin((double)var9)) * 0.02F);
      this.ug = 0.2F;
      this.uh = (double)(-((float)Math.cos((double)var9)) * 0.02F);
      this.cHa = 80;
      this.aTq = var2;
      this.aTr = var4;
      this.aTs = var6;
      this.cHb = var8;
   }

   @Override
   protected void Jm() {
   }

   @Override
   protected boolean Jl() {
      return false;
   }

   @Override
   public boolean UA() {
      return !this.cvw;
   }

   @Override
   public void DY() {
      this.aTq = this.gW;
      this.aTr = this.gX;
      this.aTs = this.gY;
      this.ug -= 0.04F;
      this.A(this.uf, this.ug, this.uh);
      this.uf *= 0.98F;
      this.ug *= 0.98F;
      this.uh *= 0.98F;
      if (this.aO) {
         this.uf *= 0.7F;
         this.uh *= 0.7F;
         this.ug *= -0.5;
      }

      if (this.cHa-- <= 0) {
         this.Uf();
         if (!this.bes.dGM) {
            this.ZH();
         }
      } else {
         this.Ut();
         this.bes.a(as.dAx, this.gW, this.gX + 0.5, this.gY, 0.0, 0.0, 0.0);
      }
   }

   private void ZH() {
      float var1 = 4.0F;
      this.bes.a(this, this.gW, this.gX + (double)(this.height / 16.0F), this.gY, 4.0F, true);
   }

   @Override
   protected void d(net.minecraft.nbt.n var1) {
      var1.a("Fuse", (byte)this.cHa);
   }

   @Override
   protected void e(net.minecraft.nbt.n var1) {
      this.cHa = var1.eH("Fuse");
   }

   public EntityLivingBase ZI() {
      return this.cHb;
   }

   @Override
   public float getEyeHeight() {
      return 0.0F;
   }
}
