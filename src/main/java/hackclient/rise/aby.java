package hackclient.rise;

import java.awt.Color;

public class aby extends abw {
   private final double aBT = 100.0;
   private final rip.vantage.commons.util.time.a aBU = new rip.vantage.commons.util.time.a();
   private final double aBV = 5.0;
   public boolean aBW;
   public boolean aBX;
   private double aBY;
   private double aBZ;
   private double aCa;
   private double aCb;
   private double aCc;
   private double aCd;
   private boolean aCe;
   private float aCf;
   public final agw aCg = new agw(
      new Vector2d(0.0, 0.0),
      gc.ku.a(16, ge.kI),
      acg.aCG.qG(),
      agv.aMv,
      ((BoundsNumberValue)this.aBQ).xu().toString().replace(".0", "") + " " + ((BoundsNumberValue)this.aBQ).xD().toString().replace(".0", ""),
      100.0F,
      "1234567890. "
   );

   public aby(Value<?> var1) {
      super(var1);
      this.qF();
   }

   public void qF() {
      BoundsNumberValue var1 = (BoundsNumberValue)this.aBQ;
      double var2 = (-var1.xz().doubleValue() + var1.xq().doubleValue()) / (-var1.xz().doubleValue() + var1.xA().doubleValue());
      double var4 = (-var1.xz().doubleValue() + var1.xC().doubleValue()) / (-var1.xz().doubleValue() + var1.xA().doubleValue());
      this.aBY = Math.min(Math.max(var2, 0.0), 1.0);
      this.aBZ = Math.min(Math.max(var4, 0.0), 1.0);
   }

   @Override
   public void a(Vector2d var1, int var2, int var3, float var4) {
      this.atb = var1;
      BoundsNumberValue var5 = (BoundsNumberValue)this.aBQ;
      String var6 = String.valueOf(var5.xq().doubleValue());
      String var7 = String.valueOf(var5.xC().doubleValue());
      if (var6.endsWith(".0")) {
         var6 = var6.replace(".0", "");
      }

      if (var7.endsWith(".0")) {
         var7 = var7.replace(".0", "");
      }

      String var8 = var6 + " " + var7;
      String var9 = aho.cf(this.aBQ.getName());
      float var10 = (float)(gc.ku.a(16, ge.kI).bQ(var9) + 7);
      this.aCe = agt.c(this.atb.x + (double)var10 - 5.0, this.atb.y - 3.5, 110.0, this.jz, (double)var2, (double)var3);
      if (this.aCe) {
         this.aCf = Math.min(1.0F, this.aCf + (float)this.aBU.aLy() / 200.0F);
      } else {
         this.aCf = Math.max(0.0F, this.aCf - (float)this.aBU.aLy() / 200.0F);
      }

      gc.ku.a(16, ge.kI).a(var9, this.atb.x, this.atb.y, acg.aCG.Z(this.aBR));
      this.aCg.i(new Vector2d(this.atb.x + (double)var10 + 105.0, this.atb.y));
      if (!this.aCg.ux()) {
         this.aCg.bX(var8);
      }

      this.aCg.z(20.0F);
      this.aCg.b(ajd.d(this.aCg.oh(), this.aBR));
      this.aCg.qu();
      RenderUtil.c(this.atb.x + (double)var10, this.atb.y + 1.5, 100.0, 2.0, 1.0, acg.aCD.Y(Math.min(this.aBR, acg.aCD.qG().getAlpha())));
      this.aCa = this.atb.x + (double)var10;
      this.aCb = this.atb.x + (double)var10;
      if (this.v().aBg < 0.8) {
         this.aBW = this.aBX = false;
      }

      if (this.aBW) {
         this.aBY = (double)var2 - this.aCa;
         this.aBY /= 100.0;
         this.aBY = Math.max(Math.min(this.aBY, 1.0), 0.0);
         var5.n(Double.valueOf(var5.xz().doubleValue() + (var5.xA().doubleValue() - var5.xz().doubleValue()) * this.aBY));
         var5.n(Double.valueOf(ahr.m(var5.xq().doubleValue(), var5.xB().doubleValue())));
         if (this.aBY > this.aBZ) {
            this.aBZ = this.aBY;
            var5.a(var5.xz().doubleValue() + (var5.xA().doubleValue() - var5.xz().doubleValue()) * this.aBZ);
            var5.a(ahr.m(var5.xC().doubleValue(), var5.xB().doubleValue()));
         }
      } else if (this.aBX) {
         this.aBZ = (double)var2 - this.aCb;
         this.aBZ /= 100.0;
         this.aBZ = Math.max(Math.min(this.aBZ, 1.0), 0.0);
         var5.a(var5.xz().doubleValue() + (var5.xA().doubleValue() - var5.xz().doubleValue()) * this.aBZ);
         var5.a(ahr.m(var5.xC().doubleValue(), var5.xB().doubleValue()));
         if (this.aBZ < this.aBY) {
            this.aBY = this.aBZ;
            var5.n(Double.valueOf(var5.xz().doubleValue() + (var5.xA().doubleValue() - var5.xz().doubleValue()) * this.aBY));
            var5.n(Double.valueOf(ahr.m(var5.xq().doubleValue(), var5.xB().doubleValue())));
         }
      }

      for (int var12 = 0; (long)var12 <= this.aBU.aLy(); var12++) {
         this.aCc = (this.aCc * 29.0 + this.aBY) / 30.0;
         this.aCd = (this.aCd * 29.0 + this.aBZ) / 30.0;
      }

      double var18 = this.aCa + this.aCc * 100.0;
      double var14 = this.aCb + this.aCd * 100.0;
      double var16 = var14 - var18;
      if (this.aBY != this.aBZ) {
         RenderUtil.c(var18, this.atb.y + 1.5, var16, 2.0, 1.0, ajd.d(this.sj().sk(), Math.min(70, this.aBR)));
      }

      RenderUtil.c(var18 - 2.5, this.atb.y, 5.0, 5.0, 2.5, ajd.d(this.sj().sk(), this.aBR));
      if (this.aBY != this.aBZ) {
         RenderUtil.c(var14 - 2.5, this.atb.y, 5.0, 5.0, 2.5, ajd.d(this.sj().sk(), this.aBR));
      }

      this.aBU.aX();
   }

   @Override
   public boolean e(int var1, int var2, int var3) {
      if (this.atb == null) {
         return false;
      } else {
         boolean var4 = var3 == 0;
         if (var4 && this.aCe) {
            double var5 = Math.abs((double)var1 - (this.aCa + this.aCc * 100.0));
            double var7 = Math.abs((double)var1 - (this.aCb + this.aCd * 100.0));
            if (var5 < var7) {
               this.aBW = true;
            } else {
               this.aBX = true;
            }

            return true;
         } else {
            this.aCg.d(var1, var2, var3);
            return false;
         }
      }
   }

   @Override
   public void qk() {
      this.aBW = this.aBX = false;
   }

   @Override
   public void ci() {
      if (this.atb != null) {
         double var1 = this.aCa + this.aCc * 100.0;
         double var3 = this.aCb + this.aCd * 100.0;
         Color var5 = ajd.d(this.sj().sk(), this.aBR);
         RenderUtil.c(var1 - 2.5, this.atb.y, 5.0, 5.0, 2.5, var5);
         RenderUtil.c(var3 - 2.5, this.atb.y, 5.0, 5.0, 2.5, var5);
      }
   }

   @Override
   public void b(char var1, int var2) {
      if (var2 != 28) {
         this.aCg.b(var1, var2);
      } else {
         BoundsNumberValue var3 = (BoundsNumberValue)this.aBQ;
         String[] var4 = this.aCg.getText().split(" ");
         if (!this.aCg.isEmpty() && var4.length == 2 && !var4[0].replace(" ", "").isEmpty() && !var4[1].replace(" ", "").isEmpty()) {
            var3.n(Double.valueOf(Double.parseDouble(var4[0])));
            var3.a(Double.parseDouble(var4[1]));
         } else {
            var3.n(var3.xu());
            var3.a(var3.xD());
         }

         this.aCg.J(false);
         this.qF();
      }
   }
}
