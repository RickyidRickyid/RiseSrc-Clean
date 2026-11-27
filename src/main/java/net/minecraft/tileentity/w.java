package net.minecraft.tileentity;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.util.bi;

public class w extends d implements bi {
   public float dvS;
   public float dvT;
   public int dvU;
   private int dvV;

   @Override
   public void jR() {
      if (++this.dvV % 20 * 4 == 0) {
         this.bes.c(this.bcD, Blocks.cRi, 1, this.dvU);
      }

      this.dvT = this.dvS;
      int var1 = this.bcD.xf();
      int var2 = this.bcD.xg();
      int var3 = this.bcD.xj();
      float var4 = 0.1F;
      if (this.dvU > 0 && this.dvS == 0.0F) {
         double var5 = (double)var1 + 0.5;
         double var7 = (double)var3 + 0.5;
         this.bes.a(var5, (double)var2 + 0.5, var7, "random.chestopen", 0.5F, this.bes.dGA.nextFloat() * 0.1F + 0.9F);
      }

      if (this.dvU == 0 && this.dvS > 0.0F || this.dvU > 0 && this.dvS < 1.0F) {
         float var11 = this.dvS;
         if (this.dvU > 0) {
            this.dvS += 0.1F;
         } else {
            this.dvS -= 0.1F;
         }

         if (this.dvS > 1.0F) {
            this.dvS = 1.0F;
         }

         float var6 = 0.5F;
         if (this.dvS < 0.5F && var11 >= 0.5F) {
            double var12 = (double)var1 + 0.5;
            double var9 = (double)var3 + 0.5;
            this.bes.a(var12, (double)var2 + 0.5, var9, "random.chestclosed", 0.5F, this.bes.dGA.nextFloat() * 0.1F + 0.9F);
         }

         if (this.dvS < 0.0F) {
            this.dvS = 0.0F;
         }
      }
   }

   @Override
   public boolean aE(int var1, int var2) {
      if (var1 == 1) {
         this.dvU = var2;
         return true;
      } else {
         return super.aE(var1, var2);
      }
   }

   @Override
   public void aqE() {
      this.aqG();
      super.aqE();
   }

   public void arj() {
      this.dvU++;
      this.bes.c(this.bcD, Blocks.cRi, 1, this.dvU);
   }

   public void ark() {
      this.dvU--;
      this.bes.c(this.bcD, Blocks.cRi, 1, this.dvU);
   }

   public boolean I(EntityPlayer var1) {
      return this.bes.K(this.bcD) == this && var1.O((double)this.bcD.xf() + 0.5, (double)this.bcD.xg() + 0.5, (double)this.bcD.xj() + 0.5) <= 64.0;
   }
}
