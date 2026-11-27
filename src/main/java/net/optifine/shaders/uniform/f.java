package net.optifine.shaders.uniform;

public class f implements net.optifine.expr.o {
   private final e eNC;
   private final int eND;
   private final int eNE;

   public f(e var1) {
      this(var1, 0, 0);
   }

   public f(e var1, int var2) {
      this(var1, var2, 0);
   }

   public f(e var1, int var2, int var3) {
      this.eNC = var1;
      this.eND = var2;
      this.eNE = var3;
   }

   @Override
   public float aDd() {
      return this.eNC.bT(this.eND, this.eNE);
   }

   @Override
   public net.optifine.expr.f aDc() {
      return net.optifine.expr.f.ele;
   }

   @Override
   public String toString() {
      return this.eNC.aJu() == null
         ? this.eNC + ""
         : (this.eNC.aJv() == null ? this.eNC + "." + this.eNC.aJu()[this.eND] : this.eNC + "." + this.eNC.aJu()[this.eND] + "." + this.eNC.aJv()[this.eNE]);
   }
}
