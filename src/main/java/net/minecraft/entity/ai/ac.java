package net.minecraft.entity.ai;

import com.google.common.collect.Lists;
import java.util.List;
import net.minecraft.util.Vec3;
import net.minecraft.util.bt;

public class ac extends e {
   private final net.minecraft.entity.j cBR;
   private final double cBS;
   private net.minecraft.pathfinding.b cBT;
   private net.minecraft.village.f cBO;
   private final boolean cBU;
   private final List<net.minecraft.village.f> cBV = Lists.newArrayList();

   public ac(net.minecraft.entity.j var1, double var2, boolean var4) {
      this.cBR = var1;
      this.cBS = var2;
      this.cBU = var4;
      this.eO(1);
      if (!(var1.VG() instanceof net.minecraft.pathfinding.f)) {
         throw new IllegalArgumentException("Unsupported mob for MoveThroughVillageGoal");
      }
   }

   @Override
   public boolean Xo() {
      this.XE();
      if (this.cBU && this.cBR.bes.awd()) {
         return false;
      } else {
         net.minecraft.village.c var1 = this.cBR.bes.awE().e(new net.minecraft.util.b(this.cBR), 0);
         if (var1 == null) {
            return false;
         } else {
            this.cBO = this.a(var1);
            if (this.cBO == null) {
               return false;
            } else {
               net.minecraft.pathfinding.f var2 = (net.minecraft.pathfinding.f)this.cBR.VG();
               boolean var3 = var2.ajE();
               var2.bS(false);
               this.cBT = var2.al(this.cBO.avr());
               var2.bS(var3);
               if (this.cBT != null) {
                  return true;
               } else {
                  Vec3 var4 = bm.a(this.cBR, 10, 7, new Vec3((double)this.cBO.avr().xf(), (double)this.cBO.avr().xg(), (double)this.cBO.avr().xj()));
                  if (var4 == null) {
                     return false;
                  } else {
                     var2.bS(false);
                     this.cBT = this.cBR.VG().X(var4.dDW, var4.dDX, var4.dDY);
                     var2.bS(var3);
                     return this.cBT != null;
                  }
               }
            }
         }
      }
   }

   @Override
   public boolean Xp() {
      if (this.cBR.VG().ajw()) {
         return false;
      } else {
         float var1 = this.cBR.width + 4.0F;
         return this.cBR.aa(this.cBO.avr()) > (double)(var1 * var1);
      }
   }

   @Override
   public void Xs() {
      this.cBR.VG().a(this.cBT, this.cBS);
   }

   @Override
   public void Xq() {
      if (this.cBR.VG().ajw() || this.cBR.aa(this.cBO.avr()) < 16.0) {
         this.cBV.add(this.cBO);
      }
   }

   private net.minecraft.village.f a(net.minecraft.village.c var1) {
      net.minecraft.village.f var2 = null;
      int var3 = Integer.MAX_VALUE;

      for (net.minecraft.village.f var5 : var1.avd()) {
         int var6 = var5.I(bt.aI(this.cBR.gW), bt.aI(this.cBR.gX), bt.aI(this.cBR.gY));
         if (var6 < var3 && !this.a(var5)) {
            var2 = var5;
            var3 = var6;
         }
      }

      return var2;
   }

   private boolean a(net.minecraft.village.f var1) {
      for (net.minecraft.village.f var3 : this.cBV) {
         if (var1.avr().equals(var3.avr())) {
            return true;
         }
      }

      return false;
   }

   private void XE() {
      if (this.cBV.size() > 15) {
         this.cBV.remove(0);
      }
   }
}
