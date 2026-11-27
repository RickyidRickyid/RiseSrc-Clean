package net.optifine.http;

import java.util.Map;

class e implements c {
   e(Map var1) {
      this.enP = var1;
   }

   @Override
   public void a(j var1, k var2) {
      synchronized (this.enP) {
         this.enP.put("Response", var2);
         this.enP.notifyAll();
      }
   }

   @Override
   public void a(j var1, Exception var2) {
      synchronized (this.enP) {
         this.enP.put("Exception", var2);
         this.enP.notifyAll();
      }
   }
}
