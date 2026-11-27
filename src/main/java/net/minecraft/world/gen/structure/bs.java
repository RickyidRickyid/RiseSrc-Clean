package net.minecraft.world.gen.structure;

class bs {
   int dUY;
   bs[] dUZ = new bs[6];
   boolean[] dVa = new boolean[6];
   boolean dVb;
   boolean dVc;
   int dVd;

   public bs(int var1) {
      this.dUY = var1;
   }

   public void a(net.minecraft.util.ao var1, bs var2) {
      this.dUZ[var1.PK()] = var2;
      var2.dUZ[var1.ato().PK()] = this;
   }

   public void azL() {
      for (int var1 = 0; var1 < 6; var1++) {
         this.dVa[var1] = this.dUZ[var1] != null;
      }
   }

   public boolean iJ(int var1) {
      if (this.dVc) {
         return true;
      } else {
         this.dVd = var1;

         for (int var2 = 0; var2 < 6; var2++) {
            if (this.dUZ[var2] != null && this.dVa[var2] && this.dUZ[var2].dVd != var1 && this.dUZ[var2].iJ(var1)) {
               return true;
            }
         }

         return false;
      }
   }

   public boolean azM() {
      return this.dUY >= 75;
   }

   public int azN() {
      int var1 = 0;

      for (int var2 = 0; var2 < 6; var2++) {
         if (this.dVa[var2]) {
            var1++;
         }
      }

      return var1;
   }
}
