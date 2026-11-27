package net.minecraft.util;

import net.minecraft.entity.Entity;

public class ce {
   private b jJ;
   public cf dCK;
   public ao dCL;
   public Vec3 dei;
   public Entity dCM;

   public ce(Vec3 var1, ao var2, b var3) {
      this(cf.dCO, var1, var2, var3);
   }

   public ce(Vec3 var1, ao var2) {
      this(cf.dCO, var1, var2, b.dxd);
   }

   public ce(Entity var1) {
      this(var1, new Vec3(var1.gW, var1.gX, var1.gY));
   }

   public ce(cf var1, Vec3 var2, ao var3, b var4) {
      this.dCK = var1;
      this.jJ = var4;
      this.dCL = var3;
      this.dei = new Vec3(var2.dDW, var2.dDX, var2.dDY);
   }

   public ce(Entity var1, Vec3 var2) {
      this.dCK = cf.dCP;
      this.dCM = var1;
      this.dei = var2;
   }

   public b dh() {
      return this.jJ;
   }

   public void a(b var1) {
      this.jJ = var1;
   }

   @Override
   public String toString() {
      return "HitResult{type=" + this.dCK + ", blockpos=" + this.jJ + ", f=" + this.dCL + ", pos=" + this.dei + ", entity=" + this.dCM + "}";
   }
}
