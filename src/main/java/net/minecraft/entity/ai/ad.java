package net.minecraft.entity.ai;

import net.minecraft.world.World;

public abstract class ad extends e {
   private final net.minecraft.entity.j cBW;
   private final double cBX;
   protected int cBY;
   private int cAp;
   private int cBZ;
   protected net.minecraft.util.b cCa = net.minecraft.util.b.dxd;
   private boolean cCb;
   private final int cCc;

   public ad(net.minecraft.entity.j var1, double var2, int var4) {
      this.cBW = var1;
      this.cBX = var2;
      this.cCc = var4;
      this.eO(5);
   }

   @Override
   public boolean Xo() {
      if (this.cBY > 0) {
         this.cBY--;
         return false;
      } else {
         this.cBY = 200 + this.cBW.Wn().nextInt(200);
         return this.XG();
      }
   }

   @Override
   public boolean Xp() {
      return this.cAp >= -this.cBZ && this.cAp <= 1200 && this.ab(this.cBW.bes, this.cCa);
   }

   @Override
   public void Xs() {
      this.cBW.VG().n((double)((float)this.cCa.xf()) + 0.5, (double)(this.cCa.xg() + 1), (double)((float)this.cCa.xj()) + 0.5, this.cBX);
      this.cAp = 0;
      this.cBZ = this.cBW.Wn().nextInt(this.cBW.Wn().nextInt(1200) + 1200) + 1200;
   }

   @Override
   public void Xq() {
   }

   @Override
   public void Xr() {
      if (this.cBW.ab(this.cCa.arJ()) > 1.0) {
         this.cCb = false;
         this.cAp++;
         if (this.cAp % 40 == 0) {
            this.cBW.VG().n((double)((float)this.cCa.xf()) + 0.5, (double)(this.cCa.xg() + 1), (double)((float)this.cCa.xj()) + 0.5, this.cBX);
         }
      } else {
         this.cCb = true;
         this.cAp--;
      }
   }

   protected boolean XF() {
      return this.cCb;
   }

   private boolean XG() {
      int var1 = this.cCc;
      boolean var2 = true;
      net.minecraft.util.b var3 = new net.minecraft.util.b(this.cBW);

      for (int var4 = 0; var4 <= 1; var4 = var4 > 0 ? -var4 : 1 - var4) {
         for (int var5 = 0; var5 < var1; var5++) {
            for (int var6 = 0; var6 <= var5; var6 = var6 > 0 ? -var6 : 1 - var6) {
               for (int var7 = var6 < var5 && var6 > -var5 ? var5 : 0; var7 <= var5; var7 = var7 > 0 ? -var7 : 1 - var7) {
                  net.minecraft.util.b var8 = var3.C(var6, var4 - 1, var7);
                  if (this.cBW.ae(var8) && this.ab(this.cBW.bes, var8)) {
                     this.cCa = var8;
                     return true;
                  }
               }
            }
         }
      }

      return false;
   }

   protected abstract boolean ab(World var1, net.minecraft.util.b var2);
}
