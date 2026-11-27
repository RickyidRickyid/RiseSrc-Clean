package net.optifine.entity.model.anim;

import net.optifine.expr.o;
import net.optifine.expr.u;

public class g {
   private final String ekf;
   private final String ekg;
   private e ekh;
   private o eki;

   public boolean a(a var1) {
      this.ekh = var1.ib(this.ekf);
      if (this.ekh == null) {
         net.minecraft.src.a.warn("Model variable not found: " + this.ekf);
         return false;
      } else {
         try {
            net.optifine.expr.d var2 = new net.optifine.expr.d(var1);
            this.eki = var2.ih(this.ekg);
            return true;
         } catch (u var3) {
            net.minecraft.src.a.warn("Error parsing expression: " + this.ekg);
            net.minecraft.src.a.warn(var3.getClass().getName() + ": " + var3.getMessage());
            return false;
         }
      }
   }

   public g(String var1, String var2) {
      this.ekf = var1;
      this.ekg = var2;
   }

   public void jR() {
      float var1 = this.eki.aDd();
      this.ekh.cf(var1);
   }
}
