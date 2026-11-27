package hackclient.rise;

import java.awt.Color;

public class adv extends adw {
   private static final agm aFs = gc.ku.a(14, ge.kG);
   private static final Color aFt = ajd.d(Color.WHITE, 150);
   private final Color aFu;

   public adv(double var1, double var3, double var5, double var7, Runnable var9, String var10, Color var11) {
      super(var1, var3, var5, var7, var9, var10);
      this.aFu = ajd.d(var11, 150);
   }

   @Override
   public void c(int var1, int var2, float var3) {
      RenderUtil.c(this.getX(), this.getY(), this.px(), this.db(), 2.0, this.aFu);
      aFs.a(
         this.gK,
         this.getX() + this.px() / 2.0 - (double)((float)aFs.bQ(this.gK) / 2.0F),
         this.getY() + this.db() / 2.0 - (double)(aFs.tZ() / 4.0F) + 0.5,
         aFt.getRGB()
      );
   }
}
