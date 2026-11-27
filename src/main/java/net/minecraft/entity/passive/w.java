package net.minecraft.entity.passive;

import net.minecraft.block.material.Material;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.bt;
import net.minecraft.world.World;

public class w extends ah {
   public float cKr;
   public float cKs;
   public float cKt;
   public float cKu;
   public float cKv;
   public float cKw;
   public float cKx;
   public float cKy;
   private float cKz;
   private float cKA;
   private float cKB;
   private float cKC;
   private float cKD;
   private float cKE;

   public w(World var1) {
      super(var1);
      this.p(0.95F, 0.95F);
      this.tc.setSeed((long)(1 + this.getEntityId()));
      this.cKA = 1.0F / (this.tc.nextFloat() + 1.0F) * 0.2F;
      this.cxn.a(0, new x(this));
   }

   @Override
   protected void VC() {
      super.VC();
      this.a(net.minecraft.entity.aj.czF).as(10.0);
   }

   @Override
   public float getEyeHeight() {
      return this.height * 0.5F;
   }

   @Override
   protected String VN() {
      return null;
   }

   @Override
   protected String Wz() {
      return null;
   }

   @Override
   protected String WA() {
      return null;
   }

   @Override
   protected float WL() {
      return 0.4F;
   }

   @Override
   protected Item VO() {
      return null;
   }

   @Override
   protected boolean Jl() {
      return false;
   }

   @Override
   protected void a(boolean var1, int var2) {
      int var3 = this.tc.nextInt(3 + var2) + 1;

      for (int var4 = 0; var4 < var3; var4++) {
         this.a(new ItemStack(Items.cUq, 1, net.minecraft.item.b.cYh.aea()), 0.0F);
      }
   }

   @Override
   public boolean isInWater() {
      return this.bes.a(this.Ve().af(0.0, -0.6F, 0.0), Material.bhT, this, 0.014);
   }

   @Override
   public void DZ() {
      super.DZ();
      this.cKs = this.cKr;
      this.cKu = this.cKt;
      this.cKw = this.cKv;
      this.cKy = this.cKx;
      this.cKv = this.cKv + this.cKA;
      if ((double)this.cKv > Math.PI * 2) {
         if (this.bes.dGM) {
            this.cKv = (float) (Math.PI * 2);
         } else {
            this.cKv = (float)((double)this.cKv - (Math.PI * 2));
            if (this.tc.nextInt(10) == 0) {
               this.cKA = 1.0F / (this.tc.nextFloat() + 1.0F) * 0.2F;
            }

            this.bes.a(this, (byte)19);
         }
      }

      if (this.cvU) {
         if (this.cKv < (float) Math.PI) {
            float var1 = this.cKv / (float) Math.PI;
            this.cKx = bt.bx(var1 * var1 * (float) Math.PI) * (float) Math.PI * 0.25F;
            if ((double)var1 > 0.75) {
               this.cKz = 1.0F;
               this.cKB = 1.0F;
            } else {
               this.cKB *= 0.8F;
            }
         } else {
            this.cKx = 0.0F;
            this.cKz *= 0.9F;
            this.cKB *= 0.99F;
         }

         if (!this.bes.dGM) {
            this.uf = (double)(this.cKC * this.cKz);
            this.ug = (double)(this.cKD * this.cKz);
            this.uh = (double)(this.cKE * this.cKz);
         }

         float var2 = bt.aG(this.uf * this.uf + this.uh * this.uh);
         this.cxY = this.cxY + (-((float)bt.z(this.uf, this.uh)) * 180.0F / (float) Math.PI - this.cxY) * 0.1F;
         this.pn = this.cxY;
         this.cKt = (float)((double)this.cKt + Math.PI * (double)this.cKB * 1.5);
         this.cKr = this.cKr + (-((float)bt.z((double)var2, this.ug)) * 180.0F / (float) Math.PI - this.cKr) * 0.1F;
      } else {
         this.cKx = bt.bz(bt.bx(this.cKv)) * (float) Math.PI * 0.25F;
         if (!this.bes.dGM) {
            this.uf = 0.0;
            this.ug -= 0.08;
            this.ug *= 0.98F;
            this.uh = 0.0;
         }

         this.cKr = (float)((double)this.cKr + (double)(-90.0F - this.cKr) * 0.02);
      }
   }

   @Override
   public void u(float var1, float var2) {
      this.A(this.uf, this.ug, this.uh);
   }

   @Override
   public boolean Vn() {
      return this.gX > 45.0 && this.gX < (double)this.bes.awn() && super.Vn();
   }

   @Override
   public void a(byte var1) {
      if (var1 == 19) {
         this.cKv = 0.0F;
      } else {
         super.a(var1);
      }
   }

   public void y(float var1, float var2, float var3) {
      this.cKC = var1;
      this.cKD = var2;
      this.cKE = var3;
   }

   public boolean abW() {
      return this.cKC != 0.0F || this.cKD != 0.0F || this.cKE != 0.0F;
   }
}
