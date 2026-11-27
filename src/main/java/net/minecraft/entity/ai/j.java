package net.minecraft.entity.ai;

import net.minecraft.entity.EntityLivingBase;

public class j extends av {
   net.minecraft.entity.monster.w cAA;
   EntityLivingBase cAB;

   public j(net.minecraft.entity.monster.w var1) {
      super(var1, false, true);
      this.cAA = var1;
      this.eO(1);
   }

   @Override
   public boolean Xo() {
      net.minecraft.village.c var1 = this.cAA.aae();
      if (var1 == null) {
         return false;
      } else {
         this.cAB = var1.af(this.cAA);
         if (this.cAB instanceof net.minecraft.entity.monster.d) {
            return false;
         } else if (!this.a(this.cAB, false)) {
            if (this.cCS.Wn().nextInt(20) == 0) {
               this.cAB = var1.ag(this.cAA);
               return this.a(this.cAB, false);
            } else {
               return false;
            }
         } else {
            return true;
         }
      }
   }

   @Override
   public void Xs() {
      this.cAA.S(this.cAB);
      super.Xs();
   }
}
