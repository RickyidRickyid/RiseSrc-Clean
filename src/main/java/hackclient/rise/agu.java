package hackclient.rise;

import java.awt.Color;
import lombok.Generated;
import org.lwjgl.input.Mouse;

public class agu implements aeh {
   public double aMq;
   public double scroll;
   public double aMr = 25.0;
   public rip.vantage.commons.util.time.a rI = new rip.vantage.commons.util.time.a();
   public rip.vantage.commons.util.time.a aMs = new rip.vantage.commons.util.time.a();
   public boolean aMt;
   public boolean dj;
   public boolean aMu;
   private boolean Ui;

   public void ri() {
      this.F(true);
   }

   public void F(boolean var1) {
      if (this.aMs.T(50L)) {
         float var2 = var1 ? (float)(Mouse.getDWheel() * (this.Ui ? -1 : 1)) : 0.0F;
         double var3 = 30.0;
         this.dj = var2 != 0.0F;
         if (!this.dj) {
         }

         this.aMq = Math.min(Math.max(this.aMq + (double)(var2 / 2.0F), this.aMr - (var2 == 0.0F ? 0.0 : var3)), var2 == 0.0F ? 0.0 : var3);
         this.aMs.aX();
      }

      for (int var5 = 0; (long)var5 < this.rI.aLy(); var5++) {
         this.scroll = ahr.n(this.scroll, this.aMq, 0.01F);
      }

      this.aMu = Math.abs(this.scroll - this.aMq) > 0.5;
      this.rI.aX();
   }

   public void a(Vector2d var1, double var2) {
      double var4 = (this.Ui ? this.uo() - this.un() : this.un()) / this.uo();
      double var6 = var2 - this.uo() / (this.uo() - var2) * var2;
      this.aMt = var6 < var2;
      if (this.aMt) {
         double var8 = var1.x;
         double var10 = var1.y + var2 * var4 - var6 * var4;
         Color var12 = ajd.d(Color.WHITE, 60);
         RenderUtil.c(var8, var10, 1.0, var6, 0.5, var12);
      }
   }

   public void aX() {
      this.scroll = 0.0;
      this.aMq = 0.0;
   }

   @Generated
   public double um() {
      return this.aMq;
   }

   @Generated
   public double un() {
      return this.scroll;
   }

   @Generated
   public double uo() {
      return this.aMr;
   }

   @Generated
   public rip.vantage.commons.util.time.a mz() {
      return this.rI;
   }

   @Generated
   public rip.vantage.commons.util.time.a up() {
      return this.aMs;
   }

   @Generated
   public boolean uq() {
      return this.aMt;
   }

   @Generated
   public boolean bd() {
      return this.dj;
   }

   @Generated
   public boolean ur() {
      return this.aMu;
   }

   @Generated
   public boolean us() {
      return this.Ui;
   }

   @Generated
   public void W(double var1) {
      this.aMq = var1;
   }

   @Generated
   public void setScroll(double var1) {
      this.scroll = var1;
   }

   @Generated
   public void X(double var1) {
      this.aMr = var1;
   }

   @Generated
   public void c(rip.vantage.commons.util.time.a var1) {
      this.rI = var1;
   }

   @Generated
   public void d(rip.vantage.commons.util.time.a var1) {
      this.aMs = var1;
   }

   @Generated
   public void G(boolean var1) {
      this.aMt = var1;
   }

   @Generated
   public void c(boolean var1) {
      this.dj = var1;
   }

   @Generated
   public void H(boolean var1) {
      this.aMu = var1;
   }

   @Generated
   public void I(boolean var1) {
      this.Ui = var1;
   }
}
