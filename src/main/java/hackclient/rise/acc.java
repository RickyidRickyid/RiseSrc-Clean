package hackclient.rise;

public class acc extends abw {
   public acc(Value<?> var1) {
      super(var1);
   }

   @Override
   public void a(Vector2d var1, int var2, int var3, float var4) {
      BooleanModeValue var5 = (BooleanModeValue)this.aBQ;
      this.atb = var1;
      String var6 = aho.cf(this.aBQ.getName()) + ":";
      gc.ku.a(16, ge.kI).a(var6, this.atb.x, this.atb.y, acg.aCG.Z(Math.min(this.aBR, acg.aCG.qG().getAlpha())));
      gc.ku
         .a(16, ge.kI)
         .a(
            aho.cf(var5.xq().getName()),
            this.atb.x + (double)gc.ku.a(16, ge.kI).bQ(var6) + 2.0,
            this.atb.y,
            acg.aCG.Z(Math.min(this.aBR, acg.aCG.qG().getAlpha()))
         );
   }

   @Override
   public boolean e(int var1, int var2, int var3) {
      if (this.atb == null) {
         return false;
      } else {
         BooleanModeValue var4 = (BooleanModeValue)this.aBQ;
         boolean var5 = var3 == 0;
         boolean var6 = var3 == 1;
         if (agt.c(this.atb.x, this.atb.y - 3.5, (double)(this.v().width - 70), this.jz, (double)var1, (double)var2)) {
            int var7 = var4.xH().indexOf(var4.xq());
            aks var8 = null;
            if (var5) {
               if (var4.xH().size() <= var7 + 1) {
                  var8 = var4.xH().get(0);
               } else {
                  var8 = var4.xH().get(var7 + 1);
               }
            } else if (var6) {
               if (0 > var7 - 1) {
                  var8 = var4.xH().get(var4.xH().size() - 1);
               } else {
                  var8 = var4.xH().get(var7 - 1);
               }
            }

            if (var8 != null) {
               var4.c(var8);
            }

            return true;
         } else {
            return false;
         }
      }
   }

   @Override
   public void qk() {
   }

   @Override
   public void ci() {
   }

   @Override
   public void b(char var1, int var2) {
   }
}
