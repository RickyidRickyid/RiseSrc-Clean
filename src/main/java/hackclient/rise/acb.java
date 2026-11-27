package hackclient.rise;

public class acb extends abw {
   @Override
   public void a(Vector2d var1, int var2, int var3, float var4) {
      ModeValue var5 = (ModeValue)this.aBQ;
      this.atb = var1;
      String var6 = aho.cf(this.aBQ.getName()) + ":";
      gc.ku.a(16, ge.kI).a(var6, this.atb.x, this.atb.y, acg.aCG.Z(this.aBR));
      gc.ku
         .a(16, ge.kI)
         .a(
            aho.cf(var5 instanceof BooleanModeValue ? ((BooleanModeValue)var5).xq().getName() : var5.xq().toString()),
            this.atb.x + (double)gc.ku.a(16, ge.kI).bQ(var6) + 2.0,
            this.atb.y,
            acg.aCG.Z(this.aBR)
         );
   }

   public acb(Value<?> var1) {
      super(var1);
   }

   @Override
   public boolean e(int var1, int var2, int var3) {
      if (this.atb == null) {
         return false;
      } else {
         ModeValue var4 = (ModeValue)this.aBQ;
         boolean var5 = var3 == 0;
         boolean var6 = var3 == 1;
         if (agt.c(this.atb.x, this.atb.y - 3.5, (double)(this.v().width - 70), this.jz, (double)var1, (double)var2)) {
            int var7 = var4.xH().indexOf(var4.xq());
            Object var8 = null;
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
               if (this.qD() instanceof BooleanModeValue) {
                  ((BooleanModeValue)var4).c((aks<?>)var8);
               } else {
                  var4.m(var8);
               }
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
