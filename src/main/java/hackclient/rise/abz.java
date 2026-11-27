package hackclient.rise;

import java.awt.Color;

public class abz extends abw {
   private static final double aCh = 5.0;
   private boolean aCi = false;
   private boolean aCj;
   private boolean aCk;
   private final float aCl = 10.0F;
   private final float aCm = 0.5F;
   private float aCn = 0.0F;
   private double aCo = 90.0;
   private double aCp = 80.0;
   private Vector2f aCq = new Vector2f(1.0F, 1.0F);
   private Color aCr = Color.RED;

   public abz(Value<?> var1) {
      super(var1);
   }

   @Override
   public void a(Vector2d var1, int var2, int var3, float var4) {
      this.atb = var1;
      this.aCo = 105.0;
      this.aCp = 120.0;
      ColorValue var5 = (ColorValue)this.aBQ;
      String var6 = aho.cf(this.aBQ.getName());
      float var7 = (float)(gc.ku.a(16, ge.kI).bQ(var6) + 4);
      gc.ku.a(16, ge.kI).a(var6, this.atb.x, this.atb.y, acg.aCG.qH());
      RenderUtil.c(this.atb.x + (double)var7, this.atb.y, 15.0, 7.0, 2.5, var5.xq());
      this.jz = this.aCi ? 110.0 : 15.0;
      if (this.aCi) {
         double var8 = this.atb.x + 0.5 + 10.0 + (double)var7 + 8.0;
         double var10 = this.atb.y + 0.5;
         RenderUtil.a(
            10, (double)((float)var8), (double)((float)var10), (double)((float)this.aCo), (double)((float)this.aCp - 15.0F), 40.0, (double)(this.v().aBj * 2)
         );
         RenderUtil.c(var8 - 0.5, this.atb.y, this.aCo, this.aCp - 15.0, (double)(this.v().aBj - 3), acg.aCE.qG());
         RenderUtil.c(var8, var10, this.aCo - 1.0, this.aCp - 1.0 - 15.0, (double)(this.v().aBj - 3), acg.aCD.qG());
         double var12 = this.aCp * 0.55;
         RenderUtil.a(var8, var10, this.aCo - 1.0, var12, 7.0, Color.WHITE, this.aCr, false);
         RenderUtil.a(var8 - 0.5, var10, this.aCo - 1.0 + 1.0, var12 + 0.5, 0.5, Color.BLACK, new Color(0, 0, 0, 0), true);
         double var14 = 8.5;
         double var16 = var8 + var14;
         double var18 = var10 + var14 + var12 - 5.0;
         double var20 = this.aCo - var14 * 2.0;
         RenderUtil.rainbowRectangle(var16, var18 + 2.5, var20, (double)(this.v().aBj - 5));
         RenderUtil.a(
            30,
            (double)((float)(var8 + var14)),
            (double)((float)(var10 + var12 + var14 + var14 + (double)this.v().aBj - 11.0)),
            15.0,
            15.5,
            40.0,
            (double)((float)this.v().aBj / 2.0F)
         );
         RenderUtil.c(var8 + var14, var10 + var12 + var14 + var14 + (double)this.v().aBj - 11.0, 15.0, 15.5, 3.5, var5.xq());
         if (this.aCj) {
            this.aCq = new Vector2f((float)((double)var2 - var8), (float)((double)var3 - var10));
            this.aCq.x = net.minecraft.util.bt.I(this.aCq.x, 0.0F, (float)this.aCo);
            this.aCq.y = net.minecraft.util.bt.I(this.aCq.y, 0.0F, (float)var12);
            Color var22 = ajd.a(new Color(0, 0, 0, 0), ajd.a(this.aCr, Color.WHITE, (double)this.aCq.x / this.aCo), (double)this.aCq.y / var12);
            var5.n(var22);
         } else if (this.aCk) {
            this.aCn = (float)((double)var2 - var16);
            this.aCn = net.minecraft.util.bt.I(this.aCn, 0.0F, (float)var20);
            this.aCr = Color.getHSBColor((float)((double)this.aCn / var20), 1.0F, 1.0F);
            Color var27 = ajd.a(new Color(0, 0, 0, 0), ajd.a(this.aCr, Color.WHITE, (double)this.aCq.x / this.aCo), (double)this.aCq.y / var12);
            var5.n(var27);
         }

         RenderUtil.c(
            var16 + (double)this.aCn - (double)((float)this.v().aBj / 2.0F) + 0.5,
            var18 + 0.5,
            (double)(this.v().aBj - 1),
            (double)(this.v().aBj - 1),
            (double)((float)this.v().aBj / 3.0F + 1.0F),
            this.aCr
         );
         RenderUtil.a(
            var16 + (double)this.aCn - (double)((float)this.v().aBj / 2.0F) + 0.5,
            var18 + 0.5,
            (double)(this.v().aBj - 1),
            (double)(this.v().aBj - 1),
            (double)((float)this.v().aBj / 5.0F + 1.0F),
            1.0,
            Color.BLACK
         );
         if (this.aCq.x != -1.0F && this.aCq.y != -1.0F) {
            RenderUtil.c(var8 - 1.0 + (double)this.aCq.x - 2.5, var10 - 1.0 + (double)this.aCq.y - 2.5, 7.0, 7.0, 3.5, Color.WHITE);
            RenderUtil.c(var8 - 0.5 + (double)this.aCq.x - 2.5, var10 - 0.5 + (double)this.aCq.y - 2.5, 6.0, 6.0, 3.0, Color.BLACK);
            RenderUtil.c(var8 + (double)this.aCq.x - 2.5, var10 + (double)this.aCq.y - 2.5, 5.0, 5.0, 2.5, var5.xq());
         }

         Color var28 = var5.xq();
         double var23 = var8 + var14 * 2.0 + 15.0;
         double var25 = var10 + var12 + var14 + var14 + (double)this.v().aBj - 11.0;
         gc.ku.a(17, ge.kI).c(var28.getRed() + "", var23 + var14, var25, acg.aCG.qH());
         gc.ku.a(17, ge.kI).c(var28.getGreen() + "", var23 + 30.0, var25, acg.aCG.qH());
         gc.ku.a(17, ge.kI).c(var28.getBlue() + "", var23 + var14 * 6.0, var25, acg.aCG.qH());
         var25 += 13.0;
         gc.ku
            .a(13, ge.kI)
            .a(String.format("#%02X%02X%02X", var28.getRed(), var28.getGreen(), var28.getBlue()), var23, var25, new Color(55, 59, 61).hashCode());
      }
   }

   @Override
   public boolean e(int var1, int var2, int var3) {
      if (this.atb == null) {
         return false;
      } else {
         float var4 = (float)(gc.ku.a(16, ge.kI).bQ(aho.cf(this.aBQ.getName())) + 4);
         this.aCj = this.aCi && agt.c(this.atb.x + 10.0 + (double)var4, this.atb.y, this.aCo, this.aCp * 0.55, (double)var1, (double)var2);
         this.aCk = this.aCi && agt.c(this.atb.x + 10.0 + (double)var4, this.atb.y + this.aCp * 0.55, this.aCo, 20.0, (double)var1, (double)var2);
         double var5 = this.atb.x + 14.5 + (double)var4;
         double var7 = this.atb.y + 0.5;
         double var9 = var5 + 32.0;
         double var11 = var7 + this.aCp - 40.0 + (double)this.v().aBj;
         if (agt.c(var9, var11, 60.0, 10.0, (double)var1, (double)var2)) {
            Color var13 = (Color)this.aBQ.xq();
            net.minecraft.client.gui.bp.setClipboardString(var13.getRed() + ", " + var13.getBlue() + ", " + var13.getGreen());
         } else if (agt.c(var9, var11 + 13.0, 60.0, 10.0, (double)var1, (double)var2)) {
            Color var14 = (Color)this.aBQ.xq();
            net.minecraft.client.gui.bp.setClipboardString(String.format("#%02X%02X%02X", var14.getRed(), var14.getGreen(), var14.getBlue()));
         }

         this.aCi = (this.v().aBl == null || this.aCi)
            && (
               this.aCj
                  || agt.c(this.atb.x + 10.0 + (double)var4, this.atb.y + this.aCp * 0.55, this.aCo, 52.0, (double)var1, (double)var2)
                  || !this.aCi && agt.c(this.atb.x, this.atb.y - 3.5, (double)(this.v().width - 70), this.jz, (double)var1, (double)var2)
            );
         return false;
      }
   }

   @Override
   public void qk() {
      this.aCj = this.aCk = false;
   }

   @Override
   public void ci() {
   }

   @Override
   public void b(char var1, int var2) {
      if (this.atb == null) {
      }
   }
}
