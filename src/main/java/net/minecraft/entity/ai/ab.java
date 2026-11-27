package net.minecraft.entity.ai;

import net.minecraft.util.Vec3;

public class ab extends e {
   private final net.minecraft.entity.j cBN;
   private net.minecraft.village.f cBO;
   private int cBP = -1;
   private int cBQ = -1;

   public ab(net.minecraft.entity.j var1) {
      this.cBN = var1;
      this.eO(1);
   }

   @Override
   public boolean Xo() {
      net.minecraft.util.b var1 = new net.minecraft.util.b(this.cBN);
      if ((!this.cBN.bes.awd() || this.cBN.bes.aww() && !this.cBN.bes.aF(var1).axJ()) && !this.cBN.bes.dGB.awR()) {
         if (this.cBN.Wn().nextInt(50) != 0) {
            return false;
         } else if (this.cBP != -1 && this.cBN.O((double)this.cBP, this.cBN.gX, (double)this.cBQ) < 4.0) {
            return false;
         } else {
            net.minecraft.village.c var2 = this.cBN.bes.awE().e(var1, 14);
            if (var2 == null) {
               return false;
            } else {
               this.cBO = var2.at(var1);
               return this.cBO != null;
            }
         }
      } else {
         return false;
      }
   }

   @Override
   public boolean Xp() {
      return !this.cBN.VG().ajw();
   }

   @Override
   public void Xs() {
      this.cBP = -1;
      net.minecraft.util.b var1 = this.cBO.avs();
      int var2 = var1.xf();
      int var3 = var1.xg();
      int var4 = var1.xj();
      if (this.cBN.aa(var1) > 256.0) {
         Vec3 var5 = bm.a(this.cBN, 14, 3, new Vec3((double)var2 + 0.5, (double)var3, (double)var4 + 0.5));
         if (var5 != null) {
            this.cBN.VG().n(var5.dDW, var5.dDX, var5.dDY, 1.0);
         }
      } else {
         this.cBN.VG().n((double)var2 + 0.5, (double)var3, (double)var4 + 0.5, 1.0);
      }
   }

   @Override
   public void Xq() {
      this.cBP = this.cBO.avs().xf();
      this.cBQ = this.cBO.avs().xj();
      this.cBO = null;
   }
}
