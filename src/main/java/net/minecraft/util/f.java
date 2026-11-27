package net.minecraft.util;

import com.google.common.collect.AbstractIterator;

class f extends AbstractIterator<g> {
   private g dxs;

   f(e var1) {
      this.dxt = var1;
      this.dxs = null;
   }

   protected g arR() {
      if (this.dxs == null) {
         this.dxs = new g(this.dxt.dxq.xf(), this.dxt.dxq.xg(), this.dxt.dxq.xj());
         return this.dxs;
      } else if (this.dxs.equals(this.dxt.dxr)) {
         return (g)this.endOfData();
      } else {
         int var1 = this.dxs.xf();
         int var2 = this.dxs.xg();
         int var3 = this.dxs.xj();
         if (var1 < this.dxt.dxr.xf()) {
            var1++;
         } else if (var2 < this.dxt.dxr.xg()) {
            var1 = this.dxt.dxq.xf();
            var2++;
         } else if (var3 < this.dxt.dxr.xj()) {
            var1 = this.dxt.dxq.xf();
            var2 = this.dxt.dxq.xg();
            var3++;
         }

         this.dxs.aom = var1;
         this.dxs.aon = var2;
         this.dxs.aUP = var3;
         return this.dxs;
      }
   }
}
