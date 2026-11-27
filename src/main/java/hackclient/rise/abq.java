package hackclient.rise;

import lombok.Generated;
import net.minecraft.util.ResourceLocation;

public class abq implements aeh {
   private final ahn aBE;
   private final String aBF;
   private final String aBG;
   private double au;

   public void I(double var1) {
      Vector2f var3 = this.v().pH();
      double var4 = this.v().pJ().aBA;
      RenderUtil.c((double)var3.getX() + var4 + 8.0, (double)var3.getY() + var1, 285.0, 38.0, 6.0, acg.aCI.qG());
      gc.ku
         .a(20, ge.kI)
         .a(
            this.aBG,
            (double)var3.getX() + var4 + 18.0,
            (double)var3.getY() + var1 + 9.0,
            a.a.d().equals(this.aBE) ? this.sj().k(new Vector2d(0.0, (double)(var3.y / 5.0F))).getRGB() : acg.aCF.qH()
         );
      gc.ku.a(17, ge.kI).a(this.aBF, (double)var3.getX() + var4 + 18.0, (double)var3.getY() + var1 + 24.0, acg.aCF.Z(100));
      RenderUtil.a(
         new ResourceLocation("rise/icons/language/" + this.aBE.vn() + ".png"),
         (double)var3.getX() + var4 + (double)gc.ku.a(20, ge.kI).bQ(this.aBG) + 25.0,
         (double)var3.getY() + var1 + 5.0,
         15.0,
         15.0
      );
      this.au = var1;
   }

   public void j(double var1, double var3) {
      Vector2f var5 = this.v().pH();
      double var6 = this.v().pJ().aBA;
      if (agt.c((double)var5.getX() + var6 + 8.0, (double)var5.getY() + this.au, 285.0, 38.0, var1, var3)) {
         a.a.a(this.aBE);
      }
   }

   @Generated
   public ahn d() {
      return this.aBE;
   }

   @Generated
   public String qs() {
      return this.aBF;
   }

   @Generated
   public String qt() {
      return this.aBG;
   }

   @Generated
   public double ag() {
      return this.au;
   }

   @Generated
   public abq(ahn var1, String var2, String var3) {
      this.aBE = var1;
      this.aBF = var2;
      this.aBG = var3;
   }
}
