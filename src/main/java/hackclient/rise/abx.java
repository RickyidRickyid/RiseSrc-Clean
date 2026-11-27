package hackclient.rise;

public class abx extends abw {
   private final rip.vantage.commons.util.time.a aBS = new rip.vantage.commons.util.time.a();
   private double aAD;

   public abx(Value<?> var1) {
      super(var1);
   }

   @Override
   public void a(Vector2d var1, int var2, int var3, float var4) {
      this.atb = var1;
      BooleanValue var5 = (BooleanValue)this.aBQ;
      String var6 = aho.cf(this.aBQ.getName());
      gc.ku.a(16, ge.kI).a(var6, this.atb.x, this.atb.y, acg.aCG.Z(this.aBR));
      double var7 = this.atb.x + (double)gc.ku.a(16, ge.kI).bQ(var6) + 3.0;
      if (var5.xq()) {
         this.aAD = Math.min(5.0, this.aAD + (double)((float)this.aBS.aLy() / 20.0F));
      } else {
         this.aAD = Math.max(0.0, this.aAD - (double)((float)this.aBS.aLy() / 20.0F));
      }

      RenderUtil.c(var7 - 2.5 + 5.0, this.atb.y - 2.5 + 2.5, 5.0, 5.0, 2.5, acg.aCD.Y(this.aBR));
      if (this.aAD != 0.0) {
         RenderUtil.c(var7 - this.aAD / 2.0 + 5.0, this.atb.y - this.aAD / 2.0 + 2.5, this.aAD, this.aAD, this.aAD / 2.0, ajd.d(this.sj().sk(), this.aBR));
      }

      this.aBS.aX();
   }

   @Override
   public boolean e(int var1, int var2, int var3) {
      if (this.atb == null) {
         return false;
      } else {
         BooleanValue var4 = (BooleanValue)this.aBQ;
         if (agt.c(this.atb.x, this.atb.y - 3.5, (double)(this.v().width - 70), this.jz, (double)var1, (double)var2)) {
            var4.c(!var4.xq());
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
      if (this.atb != null) {
         String var1 = aho.cf(this.aBQ.getName());
         double var2 = this.atb.x + (double)gc.ku.a(16, ge.kI).bQ(var1) + 2.0;
         RenderUtil.c(var2 - this.aAD / 2.0 + 4.0, this.atb.y - this.aAD / 2.0 + 2.5, this.aAD, this.aAD, this.aAD / 2.0, ajd.d(this.sj().sk(), this.aBR));
      }
   }

   @Override
   public void b(char var1, int var2) {
   }
}
