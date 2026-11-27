package net.minecraft.entity.ai;

import net.minecraft.util.Vec3;

public class bd extends e {
   private final net.minecraft.entity.j cDw;
   private double bXE;
   private double bXF;
   private double bXG;
   private final double cDx;
   private int cDy;
   private boolean cDz;

   public bd(net.minecraft.entity.j var1, double var2) {
      this(var1, var2, 120);
   }

   public bd(net.minecraft.entity.j var1, double var2, int var4) {
      this.cDw = var1;
      this.cDx = var2;
      this.cDy = var4;
      this.eO(1);
   }

   @Override
   public boolean Xo() {
      if (!this.cDz) {
         if (this.cDw.Ws() >= 100) {
            return false;
         }

         if (this.cDw.Wn().nextInt(this.cDy) != 0) {
            return false;
         }
      }

      Vec3 var1 = bm.a(this.cDw, 10, 7);
      if (var1 == null) {
         return false;
      } else {
         this.bXE = var1.dDW;
         this.bXF = var1.dDX;
         this.bXG = var1.dDY;
         this.cDz = false;
         return true;
      }
   }

   @Override
   public boolean Xp() {
      return !this.cDw.VG().ajw();
   }

   @Override
   public void Xs() {
      this.cDw.VG().n(this.bXE, this.bXF, this.bXG, this.cDx);
   }

   public void XM() {
      this.cDz = true;
   }

   public void eP(int var1) {
      this.cDy = var1;
   }
}
