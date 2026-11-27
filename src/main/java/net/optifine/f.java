package net.optifine;

import com.google.common.collect.AbstractIterator;

class f extends AbstractIterator {
   private d dYS;

   f(e var1) {
      this.dYT = var1;
      this.dYS = null;
   }

   protected d aAV() {
      if (this.dYS == null) {
         this.dYS = new d(this.dYT.dYQ.xf(), this.dYT.dYQ.xg(), this.dYT.dYQ.xj(), 3);
         return this.dYS;
      } else if (this.dYS.equals(this.dYT.dYR)) {
         return (d)this.endOfData();
      } else {
         int var1 = this.dYS.xf();
         int var2 = this.dYS.xg();
         int var3 = this.dYS.xj();
         if (var1 < this.dYT.dYR.xf()) {
            var1++;
         } else if (var2 < this.dYT.dYR.xg()) {
            var1 = this.dYT.dYQ.xf();
            var2++;
         } else if (var3 < this.dYT.dYR.xj()) {
            var1 = this.dYT.dYQ.xf();
            var2 = this.dYT.dYQ.xg();
            var3++;
         }

         this.dYS.ah(var1, var2, var3);
         return this.dYS;
      }
   }

   protected Object computeNext() {
      return this.aAV();
   }
}
