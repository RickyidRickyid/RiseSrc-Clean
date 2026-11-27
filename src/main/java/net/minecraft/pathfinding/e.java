package net.minecraft.pathfinding;

import net.minecraft.entity.Entity;
import net.minecraft.entity.p;
import net.minecraft.util.bt;
import net.minecraft.world.World;

public class e extends f {
   private net.minecraft.util.b djx;

   public e(p var1, World var2) {
      super(var1, var2);
   }

   @Override
   public b al(net.minecraft.util.b var1) {
      this.djx = var1;
      return super.al(var1);
   }

   @Override
   public b av(Entity var1) {
      this.djx = new net.minecraft.util.b(var1);
      return super.av(var1);
   }

   @Override
   public boolean e(Entity var1, double var2) {
      b var4 = this.av(var1);
      if (var4 != null) {
         return this.a(var4, var2);
      } else {
         this.djx = new net.minecraft.util.b(var1);
         this.NV = var2;
         return true;
      }
   }

   @Override
   public void aju() {
      if (!this.ajw()) {
         super.aju();
      } else if (this.djx != null) {
         double var1 = (double)(this.cAC.width * this.cAC.width);
         if (!(this.cAC.ab(this.djx) >= var1)
            || !(this.cAC.gX <= (double)this.djx.xg()) && !(this.cAC.ab(new net.minecraft.util.b(this.djx.xf(), bt.aI(this.cAC.gX), this.djx.xj())) >= var1)) {
            this.djx = null;
         } else {
            this.cAC.VE().k((double)this.djx.xf(), (double)this.djx.xg(), (double)this.djx.xj(), this.NV);
         }
      }
   }
}
