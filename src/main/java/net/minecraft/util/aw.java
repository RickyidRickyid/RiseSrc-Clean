package net.minecraft.util;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;

public class aw {
   private int dfy = 20;
   private float dBr = 5.0F;
   private float dBs;
   private int dBt;
   private int dBu = 20;

   public void h(int var1, float var2) {
      this.dfy = Math.min(var1 + this.dfy, 20);
      this.dBr = Math.min(this.dBr + (float)var1 * var2 * 2.0F, (float)this.dfy);
   }

   public void a(net.minecraft.item.bg var1, ItemStack var2) {
      this.h(var1.aE(var2), var1.aF(var2));
   }

   public void M(EntityPlayer var1) {
      net.minecraft.world.f var2 = var1.bes.agY();
      this.dBu = this.dfy;
      if (this.dBs > 4.0F) {
         this.dBs -= 4.0F;
         if (this.dBr > 0.0F) {
            this.dBr = Math.max(this.dBr - 1.0F, 0.0F);
         } else if (var2 != net.minecraft.world.f.dFh) {
            this.dfy = Math.max(this.dfy - 1, 0);
         }
      }

      if (var1.bes.SU().gy("naturalRegeneration") && this.dfy >= 18 && var1.acL()) {
         this.dBt++;
         if (this.dBt >= 80) {
            var1.P(1.0F);
            this.bs(3.0F);
            this.dBt = 0;
         }
      } else if (this.dfy <= 0) {
         this.dBt++;
         if (this.dBt >= 80) {
            if (var1.getHealth() > 10.0F || var2 == net.minecraft.world.f.dFk || var1.getHealth() > 1.0F && var2 == net.minecraft.world.f.dFj) {
               var1.a(ad.dyx, 1.0F);
            }

            this.dBt = 0;
         }
      } else {
         this.dBt = 0;
      }
   }

   public void E(net.minecraft.nbt.n var1) {
      if (var1.C("foodLevel", 99)) {
         this.dfy = var1.eJ("foodLevel");
         this.dBt = var1.eJ("foodTickTimer");
         this.dBr = var1.eL("foodSaturationLevel");
         this.dBs = var1.eL("foodExhaustionLevel");
      }
   }

   public void F(net.minecraft.nbt.n var1) {
      var1.B("foodLevel", this.dfy);
      var1.B("foodTickTimer", this.dBt);
      var1.a("foodSaturationLevel", this.dBr);
      var1.a("foodExhaustionLevel", this.dBs);
   }

   public int getFoodLevel() {
      return this.dfy;
   }

   public int atQ() {
      return this.dBu;
   }

   public boolean atR() {
      return this.dfy < 20;
   }

   public void bs(float var1) {
      this.dBs = Math.min(this.dBs + var1, 40.0F);
   }

   public float getSaturationLevel() {
      return this.dBr;
   }

   public void hB(int var1) {
      this.dfy = var1;
   }

   public void bJ(float var1) {
      this.dBr = var1;
   }
}
