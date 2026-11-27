package net.optifine.expr;

public class h implements o {
   private final k elk;
   private final l[] ell;
   private int elm = -1;

   public h(k var1, l[] var2) {
      this.elk = var1;
      this.ell = var2;
   }

   @Override
   public float aDd() {
      l[] var1 = this.ell;
      switch (this.elk) {
         case emj:
            l var2 = var1[0];
            if (!(var2 instanceof a)) {
               float var3 = a(var1, 0);
               float var4 = var1.length > 1 ? a(var1, 1) : 1.0F;
               float var5 = var1.length > 2 ? a(var1, 2) : var4;
               if (this.elm < 0) {
                  this.elm = net.optifine.shaders.uniform.q.aJD();
               }

               return net.optifine.shaders.uniform.q.b(this.elm, var3, var4, var5);
            }
         default:
            return this.elk.c(this.ell);
      }
   }

   private static float a(l[] var0, int var1) {
      o var2 = (o)var0[var1];
      return var2.aDd();
   }

   @Override
   public f aDc() {
      return f.ele;
   }

   @Override
   public String toString() {
      return this.elk + "()";
   }
}
