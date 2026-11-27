package hackclient.rise;

public class acd extends abw {
   private static final double aCt = 100.0;
   private final double aCu = 5.0;
   private final rip.vantage.commons.util.time.a aCv = new rip.vantage.commons.util.time.a();
   public boolean aCw;
   private double aCx;
   private double aCy;
   private double aCz;
   private boolean aCe;
   private float aCf;
   public final agw aCA = new agw(
      new Vector2d(0.0, 0.0), gc.ku.a(16, ge.kI), acg.aCG.qG(), agv.aMv, ((NumberValue)this.aBQ).xu().toString().replace(".0", ""), 45.0F, "1234567890."
   );

   public acd(Value<?> var1) {
      super(var1);
      this.qF();
   }

   public void qF() {
      NumberValue var1 = (NumberValue)this.aBQ;
      this.aCx = Math.min(Math.max(0.0, (-var1.xz().doubleValue() + var1.xq().doubleValue()) / (-var1.xz().doubleValue() + var1.xA().doubleValue())), 1.0);
   }

   @Override
   public void a(Vector2d var1, int var2, int var3, float var4) {
      this.atb = var1;
      NumberValue var5 = (NumberValue)this.aBQ;
      String var6 = String.valueOf(var5.xq().doubleValue());
      String var7 = aho.cf(this.aBQ.getName());
      float var8 = (float)(gc.ku.a(16, ge.kI).bQ(var7) + 7);
      if (var6.endsWith(".0")) {
         var6 = var6.replace(".0", "");
      }

      this.aCe = agt.c(this.atb.x + (double)var8 - 5.0, this.atb.y - 3.5, 110.0, this.jz, (double)var2, (double)var3);
      if (this.aCe) {
         this.aCf = Math.min(1.0F, this.aCf + (float)this.aCv.aLy() / 200.0F);
      } else {
         this.aCf = Math.max(0.0F, this.aCf - (float)this.aCv.aLy() / 200.0F);
      }

      gc.ku.a(16, ge.kI).a(var7, this.atb.x, this.atb.y, acg.aCG.Z(this.aBR));
      this.aCA.i(new Vector2d(this.atb.x + (double)var8 + 105.0, this.atb.y));
      if (!this.aCA.ux()) {
         this.aCA.bX(var6);
      }

      this.aCA.z(20.0F);
      this.aCA.b(ajd.d(this.aCA.oh(), this.aBR));
      this.aCA.qu();
      RenderUtil.c(this.atb.x + (double)var8, this.atb.y + 1.5, 100.0, 2.0, 1.0, acg.aCD.Y(this.aBR));
      this.aCy = this.atb.x + (double)var8;
      if (this.v().aBg < 0.8) {
         this.aCw = false;
      }

      if (this.aCw) {
         this.aCx = (double)var2 - this.aCy;
         this.aCx /= 100.0;
         this.aCx = Math.max(Math.min(this.aCx, 1.0), 0.0);
         var5.n(Double.valueOf(var5.xz().doubleValue() + (var5.xA().doubleValue() - var5.xz().doubleValue()) * this.aCx));
         var5.n(Double.valueOf(ahr.m(var5.xq().doubleValue(), (double)var5.xB().floatValue())));
      }

      for (int var10 = 0; (long)var10 <= this.aCv.aLy(); var10++) {
         this.aCz = (this.aCz * 29.0 + this.aCx) / 30.0;
      }

      double var12 = this.aCy + this.aCz * 100.0;
      RenderUtil.c(var12 - 2.5, this.atb.y, 5.0, 5.0, 2.5, ajd.d(this.sj().sk(), this.aBR));
      this.aCv.aX();
   }

   @Override
   public boolean e(int var1, int var2, int var3) {
      if (this.atb == null) {
         return false;
      } else {
         boolean var4 = var3 == 0;
         if (var4 && this.aCe) {
            this.aCw = true;
            return true;
         } else {
            this.aCA.d(var1, var2, var3);
            return false;
         }
      }
   }

   @Override
   public void qk() {
      this.aCw = false;
   }

   @Override
   public void ci() {
      if (this.atb != null) {
         double var1 = this.aCy + this.aCz * 100.0;
         RenderUtil.c(var1 - 2.5, this.atb.y, 5.0, 5.0, 2.5, ajd.d(this.sj().sk(), this.aBR));
      }
   }

   @Override
   public void b(char var1, int var2) {
      if (var2 == 28) {
         NumberValue var3 = (NumberValue)this.aBQ;
         if (this.aCA.getText().isEmpty()) {
            var3.n(var3.xu());
         } else {
            double var4 = Double.parseDouble(this.aCA.getText());
            var3.n(Double.valueOf(var4));
         }

         this.aCA.J(false);
         this.qF();
      } else {
         this.aCA.b(var1, var2);
      }
   }
}
