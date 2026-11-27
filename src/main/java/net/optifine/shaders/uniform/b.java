package net.optifine.shaders.uniform;

import java.util.ArrayList;
import java.util.Map;

public class b {
   private final a[] eMe;
   private final net.optifine.expr.n[] eMf;

   public b(a[] var1, Map<String, net.optifine.expr.l> var2) {
      this.eMe = var1;
      ArrayList var3 = new ArrayList();

      for (String var5 : var2.keySet()) {
         net.optifine.expr.l var6 = (net.optifine.expr.l)var2.get(var5);
         if (var6 instanceof net.optifine.expr.n var7) {
            var3.add(var7);
         }
      }

      this.eMf = var3.toArray(new net.optifine.expr.n[var3.size()]);
   }

   public void kp(int var1) {
      for (int var2 = 0; var2 < this.eMe.length; var2++) {
         a var3 = this.eMe[var2];
         var3.kp(var1);
      }
   }

   public void jR() {
      this.aJq();

      for (int var1 = 0; var1 < this.eMe.length; var1++) {
         a var2 = this.eMe[var1];
         var2.jR();
      }
   }

   private void aJq() {
      for (int var1 = 0; var1 < this.eMf.length; var1++) {
         net.optifine.expr.n var2 = this.eMf[var1];
         var2.aX();
      }
   }

   public void aX() {
      for (int var1 = 0; var1 < this.eMe.length; var1++) {
         a var2 = this.eMe[var1];
         var2.aX();
      }
   }
}
