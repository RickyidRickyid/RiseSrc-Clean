package net.minecraft.entity.ai;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.AxisAlignedBB;

public class v extends av {
   private final boolean cBx;
   private int cBy;
   private final Class[] cBz;

   public v(net.minecraft.entity.j var1, boolean var2, Class... var3) {
      super(var1, false);
      this.cBx = var2;
      this.cBz = var3;
      this.eO(1);
   }

   @Override
   public boolean Xo() {
      int var1 = this.cCS.Wp();
      return var1 != this.cBy && this.a(this.cCS.Wo(), false);
   }

   @Override
   public void Xs() {
      this.cCS.S(this.cCS.Wo());
      this.cBy = this.cCS.Wp();
      if (this.cBx) {
         double var1 = this.XH();

         for (net.minecraft.entity.j var4 : this.cCS
            .bes
            .a(
               this.cCS.getClass(),
               new AxisAlignedBB(this.cCS.gW, this.cCS.gX, this.cCS.gY, this.cCS.gW + 1.0, this.cCS.gX + 1.0, this.cCS.gY + 1.0).af(var1, 10.0, var1)
            )) {
            if (this.cCS != var4 && var4.VI() == null && !var4.U(this.cCS.Wo())) {
               boolean var5 = false;

               for (Class var9 : this.cBz) {
                  if (var4.getClass() == var9) {
                     var5 = true;
                     break;
                  }
               }

               if (!var5) {
                  this.a(var4, this.cCS.Wo());
               }
            }
         }
      }

      super.Xs();
   }

   protected void a(net.minecraft.entity.j var1, EntityLivingBase var2) {
      var1.S(var2);
   }
}
