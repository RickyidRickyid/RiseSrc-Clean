package net.optifine.entity.model.anim;

public class d {
   private final g[] ejM;

   public d(g[] var1) {
      this.ejM = var1;
   }

   public void jR() {
      for (int var1 = 0; var1 < this.ejM.length; var1++) {
         g var2 = this.ejM[var1];
         var2.jR();
      }
   }

   public boolean a(a var1) {
      for (int var2 = 0; var2 < this.ejM.length; var2++) {
         g var3 = this.ejM[var2];
         if (!var3.a(var1)) {
            return false;
         }
      }

      return true;
   }
}
