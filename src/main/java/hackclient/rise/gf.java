package hackclient.rise;

import java.util.ArrayList;
import lombok.Generated;

public class gf implements aeh {
   private final ArrayList<Runnable> kM = new ArrayList<>();
   ajm kN = null;

   public gf(ajm var1) {
      this.kN = var1;
   }

   public gf() {
   }

   public void a(ajo var1) {
      var var2 = new ArrayList<>(this.kM);
      if (!var2.isEmpty()) {
         if (this.kN == null) {
            aHu.Bi().aA(false);
            var2.forEach(Runnable::run);
         } else {
            this.kN.a(var1, 0.0F, var2);
            if (var1 == ajo.aUd) {
               this.kN.jR();
            }
         }
      }
   }

   public void clear() {
      this.kM.clear();
   }

   public void c(Runnable var1) {
      this.kM.add(var1);
   }

   @Generated
   public ArrayList<Runnable> dV() {
      return this.kM;
   }

   @Generated
   public ajm dW() {
      return this.kN;
   }
}
