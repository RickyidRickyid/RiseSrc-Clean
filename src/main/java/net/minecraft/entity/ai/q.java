package net.minecraft.entity.ai;

import java.util.Random;
import net.minecraft.util.Vec3;
import net.minecraft.world.World;

public class q extends e {
   private final net.minecraft.entity.j cAZ;
   private double cBa;
   private double cBb;
   private double cBc;
   private final double cBd;
   private final World cBe;

   public q(net.minecraft.entity.j var1, double var2) {
      this.cAZ = var1;
      this.cBd = var2;
      this.cBe = var1.bes;
      this.eO(1);
   }

   @Override
   public boolean Xo() {
      if (!this.cBe.awd()) {
         return false;
      } else if (!this.cAZ.isBurning()) {
         return false;
      } else if (!this.cBe.aM(new net.minecraft.util.b(this.cAZ.gW, this.cAZ.Ve().dwY, this.cAZ.gY))) {
         return false;
      } else {
         Vec3 var1 = this.XB();
         if (var1 == null) {
            return false;
         } else {
            this.cBa = var1.dDW;
            this.cBb = var1.dDX;
            this.cBc = var1.dDY;
            return true;
         }
      }
   }

   @Override
   public boolean Xp() {
      return !this.cAZ.VG().ajw();
   }

   @Override
   public void Xs() {
      this.cAZ.VG().n(this.cBa, this.cBb, this.cBc, this.cBd);
   }

   private Vec3 XB() {
      Random var1 = this.cAZ.Wn();
      net.minecraft.util.b var2 = new net.minecraft.util.b(this.cAZ.gW, this.cAZ.Ve().dwY, this.cAZ.gY);

      for (int var3 = 0; var3 < 10; var3++) {
         net.minecraft.util.b var4 = var2.C(var1.nextInt(20) - 10, var1.nextInt(6) - 3, var1.nextInt(20) - 10);
         if (!this.cBe.aM(var4) && this.cAZ.ad(var4) < 0.0F) {
            return new Vec3((double)var4.xf(), (double)var4.xg(), (double)var4.xj());
         }
      }

      return null;
   }
}
