package net.minecraft.entity.item;

import net.minecraft.block.material.Material;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.ad;
import net.minecraft.util.bt;
import net.minecraft.world.World;

public class w extends Entity {
   public int cHc;
   public int cHd;
   public int cFK;
   private int cHe = 5;
   private int cHf;
   private EntityPlayer cHg;
   private int cHh;

   public w(World var1, double var2, double var4, double var6, int var8) {
      super(var1);
      this.p(0.5F, 0.5F);
      this.setPosition(var2, var4, var6);
      this.pn = (float)(Math.random() * 360.0);
      this.uf = (double)((float)(Math.random() * 0.2F - 0.1F) * 2.0F);
      this.ug = (double)((float)(Math.random() * 0.2) * 2.0F);
      this.uh = (double)((float)(Math.random() * 0.2F - 0.1F) * 2.0F);
      this.cHf = var8;
   }

   @Override
   protected boolean Jl() {
      return false;
   }

   public w(World var1) {
      super(var1);
      this.p(0.25F, 0.25F);
   }

   @Override
   protected void Jm() {
   }

   @Override
   public int af(float var1) {
      float var2 = 0.5F;
      var2 = bt.I(var2, 0.0F, 1.0F);
      int var3 = super.af(var1);
      int var4 = var3 & 0xFF;
      int var5 = var3 >> 16 & 0xFF;
      var4 += (int)(var2 * 15.0F * 16.0F);
      if (var4 > 240) {
         var4 = 240;
      }

      return var4 | var5 << 16;
   }

   @Override
   public void DY() {
      super.DY();
      if (this.cFK > 0) {
         this.cFK--;
      }

      this.aTq = this.gW;
      this.aTr = this.gX;
      this.aTs = this.gY;
      this.ug -= 0.03F;
      if (this.bes.L(new net.minecraft.util.b(this)).dg().xO() == Material.bhU) {
         this.ug = 0.2F;
         this.uf = (double)((this.tc.nextFloat() - this.tc.nextFloat()) * 0.2F);
         this.uh = (double)((this.tc.nextFloat() - this.tc.nextFloat()) * 0.2F);
         this.a("random.fizz", 0.4F, 2.0F + this.tc.nextFloat() * 0.4F);
      }

      this.z(this.gW, (this.Ve().dwY + this.Ve().dxb) / 2.0, this.gY);
      double var1 = 8.0;
      if (this.cHh < this.cHc - 20 + this.getEntityId() % 100) {
         if (this.cHg == null || this.cHg.U(this) > 64.0) {
            this.cHg = this.bes.f(this, 8.0);
         }

         this.cHh = this.cHc;
      }

      if (this.cHg != null && this.cHg.DL()) {
         this.cHg = null;
      }

      if (this.cHg != null) {
         double var3 = (this.cHg.gW - this.gW) / 8.0;
         double var5 = (this.cHg.gX + (double)this.cHg.getEyeHeight() - this.gX) / 8.0;
         double var7 = (this.cHg.gY - this.gY) / 8.0;
         double var9 = Math.sqrt(var3 * var3 + var5 * var5 + var7 * var7);
         double var11 = 1.0 - var9;
         if (var11 > 0.0) {
            var11 *= var11;
            this.uf += var3 / var9 * var11 * 0.1;
            this.ug += var5 / var9 * var11 * 0.1;
            this.uh += var7 / var9 * var11 * 0.1;
         }
      }

      this.A(this.uf, this.ug, this.uh);
      float var13 = 0.98F;
      if (this.aO) {
         var13 = this.bes.L(new net.minecraft.util.b(bt.aI(this.gW), bt.aI(this.Ve().dwY) - 1, bt.aI(this.gY))).dg().aWd * 0.98F;
      }

      this.uf *= (double)var13;
      this.ug *= 0.98F;
      this.uh *= (double)var13;
      if (this.aO) {
         this.ug *= -0.9F;
      }

      this.cHc++;
      this.cHd++;
      if (this.cHd >= 6000) {
         this.Uf();
      }
   }

   @Override
   public boolean Ut() {
      return this.bes.a(this.Ve(), Material.bhT, this, 0.014);
   }

   @Override
   protected void ew(int var1) {
      this.a(ad.dyr, (float)var1);
   }

   @Override
   public boolean a(ad var1, float var2) {
      if (this.a(var1)) {
         return false;
      } else {
         this.Uy();
         this.cHe = (int)((float)this.cHe - var2);
         if (this.cHe <= 0) {
            this.Uf();
         }

         return false;
      }
   }

   @Override
   public void d(net.minecraft.nbt.n var1) {
      var1.a("Health", (short)((byte)this.cHe));
      var1.a("Age", (short)this.cHd);
      var1.a("Value", (short)this.cHf);
   }

   @Override
   public void e(net.minecraft.nbt.n var1) {
      this.cHe = var1.eI("Health") & 255;
      this.cHd = var1.eI("Age");
      this.cHf = var1.eI("Value");
   }

   @Override
   public void n(EntityPlayer var1) {
      if (!this.bes.dGM && this.cFK == 0 && var1.cLt == 0) {
         var1.cLt = 2;
         this.bes.a((Entity)var1, "random.orb", 0.1F, 0.5F * ((this.tc.nextFloat() - this.tc.nextFloat()) * 0.7F + 1.8F));
         var1.c(this, 1);
         var1.fE(this.cHf);
         this.Uf();
      }
   }

   public int ZJ() {
      return this.cHf;
   }

   public int ZK() {
      return this.cHf >= 2477
         ? 10
         : (
            this.cHf >= 1237
               ? 9
               : (
                  this.cHf >= 617
                     ? 8
                     : (
                        this.cHf >= 307
                           ? 7
                           : (
                              this.cHf >= 149
                                 ? 6
                                 : (this.cHf >= 73 ? 5 : (this.cHf >= 37 ? 4 : (this.cHf >= 17 ? 3 : (this.cHf >= 7 ? 2 : (this.cHf >= 3 ? 1 : 0)))))
                           )
                     )
               )
         );
   }

   public static int fl(int var0) {
      return var0 >= 2477
         ? 2477
         : (
            var0 >= 1237
               ? 1237
               : (
                  var0 >= 617
                     ? 617
                     : (
                        var0 >= 307
                           ? 307
                           : (var0 >= 149 ? 149 : (var0 >= 73 ? 73 : (var0 >= 37 ? 37 : (var0 >= 17 ? 17 : (var0 >= 7 ? 7 : (var0 >= 3 ? 3 : 1))))))
                     )
               )
         );
   }

   @Override
   public boolean Jo() {
      return false;
   }
}
