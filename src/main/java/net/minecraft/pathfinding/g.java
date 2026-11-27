package net.minecraft.pathfinding;

import net.minecraft.entity.p;
import net.minecraft.util.Vec3;
import net.minecraft.util.ce;
import net.minecraft.util.cf;
import net.minecraft.world.World;

public class g extends d {
   public g(p var1, World var2) {
      super(var1, var2);
   }

   @Override
   protected c ajr() {
      return new c(new net.minecraft.world.pathfinder.b());
   }

   @Override
   protected boolean ajz() {
      return this.ajA();
   }

   @Override
   protected Vec3 ajy() {
      return new Vec3(this.cAC.gW, this.cAC.gX + (double)this.cAC.height * 0.5, this.cAC.gY);
   }

   @Override
   protected void ajv() {
      Vec3 var1 = this.ajy();
      float var2 = this.cAC.width * this.cAC.width;
      byte var3 = 6;
      if (var1.y(this.djq.d(this.cAC, this.djq.ajq())) < (double)var2) {
         this.djq.ajn();
      }

      for (int var4 = Math.min(this.djq.ajq() + 6, this.djq.ajp() - 1); var4 > this.djq.ajq(); var4--) {
         Vec3 var5 = this.djq.d(this.cAC, var4);
         if (var5.y(var1) <= 36.0 && this.a(var1, var5, 0, 0, 0)) {
            this.djq.gI(var4);
            break;
         }
      }

      this.n(var1);
   }

   @Override
   protected void ajB() {
      super.ajB();
   }

   @Override
   protected boolean a(Vec3 var1, Vec3 var2, int var3, int var4, int var5) {
      ce var6 = this.bes.a(var1, new Vec3(var2.dDW, var2.dDX + (double)this.cAC.height * 0.5, var2.dDY), false, true, false);
      return var6 == null || var6.dCK == cf.dCN;
   }
}
