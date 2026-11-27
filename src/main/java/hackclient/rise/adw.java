package hackclient.rise;

import java.awt.Color;
import lombok.Generated;

public class adw extends adr {
   private agm ls = gc.ku.a(24, ge.kJ);
   public String gK;
   private float aFv = 5.0F;
   private int aFw = 32;

   public adw(double var1, double var3, double var5, double var7, Runnable var9, String var10) {
      super(var1, var3, var5, var7, var9);
      this.gK = var10;
   }

   @Override
   public void c(int var1, int var2, float var3) {
      super.c(var1, var2, var3);
      double var4 = this.getY();
      Color var6 = ajd.d(Color.BLACK, 150);
      Color var7 = ajd.d(aFh, (int)(150.0 + this.pw().tp()));
      this.b(gh.kW).c(() -> RenderUtil.c(this.getX(), this.getY(), this.px(), this.db(), (double)this.aFv, Color.WHITE));
      this.b(gh.kV).c(() -> RenderUtil.c(this.getX() + 0.5, var4 + 0.5, this.px() - 1.0, this.db() - 1.0, (double)(this.aFv + 1.0F), var6));
      this.b(gh.kX).c(() -> {
         RenderUtil.c(this.getX(), var4, this.px(), this.db(), (double)this.aFv, ajd.d(aFj, (int)this.pw().tp() - 15));
         RenderUtil.a(this.getX(), var4, this.px(), this.db(), (double)this.aFv, 1.0, ajd.d(aFd, this.aFw), ajd.d(aFc, this.aFw));
         this.ls.c(this.gK, (double)((float)(this.getX() + this.px() / 2.0)), (double)((float)(var4 + this.db() / 2.0 - 4.0)), var7.getRGB());
      });
   }

   @Generated
   public void c(agm var1) {
      this.ls = var1;
   }

   @Generated
   public void x(float var1) {
      this.aFv = var1;
   }

   @Generated
   public void ah(int var1) {
      this.aFw = var1;
   }
}
