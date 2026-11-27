package net.minecraft.util;

import com.google.common.collect.AbstractIterator;

class d extends AbstractIterator<b> {
   private b dxo;

   d(c var1) {
      this.dxp = var1;
      this.dxo = null;
   }

   protected b arQ() {
      if (this.dxo == null) {
         this.dxo = this.dxp.dxm;
         return this.dxo;
      } else if (this.dxo.equals(this.dxp.dxn)) {
         return (b)this.endOfData();
      } else {
         int var1 = this.dxo.xf();
         int var2 = this.dxo.xg();
         int var3 = this.dxo.xj();
         if (var1 < this.dxp.dxn.xf()) {
            var1++;
         } else if (var2 < this.dxp.dxn.xg()) {
            var1 = this.dxp.dxm.xf();
            var2++;
         } else if (var3 < this.dxp.dxn.xj()) {
            var1 = this.dxp.dxm.xf();
            var2 = this.dxp.dxm.xg();
            var3++;
         }

         this.dxo = new b(var1, var2, var3);
         return this.dxo;
      }
   }
}
