package net.minecraft.entity.ai;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.bt;

public class a extends e {
   private final net.minecraft.entity.p czK;
   private final net.minecraft.entity.ah czL;
   private EntityLivingBase cxp;
   private int czM = -1;
   private final double czN;
   private int czO;
   private final int czP;
   private final int czQ;
   private final float czR;
   private final float czS;

   public a(net.minecraft.entity.ah var1, double var2, int var4, float var5) {
      this(var1, var2, var4, var4, var5);
   }

   public a(net.minecraft.entity.ah var1, double var2, int var4, int var5, float var6) {
      if (!(var1 instanceof EntityLivingBase)) {
         throw new IllegalArgumentException("ArrowAttackGoal requires Mob implements RangedAttackMob");
      } else {
         this.czL = var1;
         this.czK = (net.minecraft.entity.p)var1;
         this.czN = var2;
         this.czP = var4;
         this.czQ = var5;
         this.czR = var6;
         this.czS = var6 * var6;
         this.eO(3);
      }
   }

   @Override
   public boolean Xo() {
      EntityLivingBase var1 = this.czK.VI();
      if (var1 == null) {
         return false;
      } else {
         this.cxp = var1;
         return true;
      }
   }

   @Override
   public boolean Xp() {
      return this.Xo() || !this.czK.VG().ajw();
   }

   @Override
   public void Xq() {
      this.cxp = null;
      this.czO = 0;
      this.czM = -1;
   }

   @Override
   public void Xr() {
      double var1 = this.czK.O(this.cxp.gW, this.cxp.Ve().dwY, this.cxp.gY);
      boolean var3 = this.czK.VH().am(this.cxp);
      if (var3) {
         this.czO++;
      } else {
         this.czO = 0;
      }

      if (var1 <= (double)this.czS && this.czO >= 20) {
         this.czK.VG().ajx();
      } else {
         this.czK.VG().e(this.cxp, this.czN);
      }

      this.czK.VD().b(this.cxp, 30.0F, 30.0F);
      if (--this.czM == 0) {
         if (var1 > (double)this.czS || !var3) {
            return;
         }

         float var4 = bt.aG(var1) / this.czR;
         float var5 = bt.I(var4, 0.1F, 1.0F);
         this.czL.g(this.cxp, var5);
         this.czM = bt.bL(var4 * (float)(this.czQ - this.czP) + (float)this.czP);
      } else if (this.czM < 0) {
         float var6 = bt.aG(var1) / this.czR;
         this.czM = bt.bL(var6 * (float)(this.czQ - this.czP) + (float)this.czP);
      }
   }
}
