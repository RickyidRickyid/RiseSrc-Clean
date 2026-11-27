package hackclient.rise;

import java.awt.Color;
import net.minecraft.util.ResourceLocation;

public class ads extends adw {
   private static final agm aFn = gc.ku.a(24, ge.kJ);
   private final ResourceLocation aFo;

   public ads(double var1, double var3, double var5, double var7, Runnable var9, String var10, ResourceLocation var11) {
      super(var1, var3, var5, var7, var9, var10);
      this.aFo = var11;
   }

   @Override
   public void c(int var1, int var2, float var3) {
      this.pw().S(ael.a(this.getX(), this.getY(), this.px(), this.db(), var1, var2) ? 100.0 : 45.0);
      double var4 = this.getY();
      Color var6 = ajd.d(Color.BLACK, 150);
      Color var7 = ajd.d(Color.WHITE, (int)(150.0 + this.pw().tp()));
      this.b(gh.kW).c(() -> RenderUtil.c(this.getX(), this.getY(), this.px(), this.db(), 5.0, Color.WHITE));
      this.b(gh.kV).c(() -> RenderUtil.c(this.getX() + 0.5, var4 + 0.5, this.px() - 1.0, this.db() - 1.0, 6.0, var6));
      this.b(gh.kX)
         .c(
            () -> {
               RenderUtil.c(this.getX(), var4, this.px(), this.db(), 5.0, ajd.d(aFj, (int)this.pw().tp() - 15));
               RenderUtil.a(this.getX(), var4, this.px(), this.db(), 5.0, 1.0, ajd.d(aFd, 32), ajd.d(aFc, 32));
               byte var4x = 64;
               RenderUtil.a(
                  this.aFo,
                  this.getX() + this.px() / 2.0 - (double)(var4x / 2),
                  var4 + this.db() / 2.0 - (double)(var4x / 2),
                  (double)var4x,
                  (double)var4x,
                  var7
               );
               agm var5 = aFn;
               float var6x = (float)(this.px() - 8.0);

               for (int var7x = 24; var7x > 11 && (float)var5.bQ(this.gK) > var6x; var7x--) {
                  var5 = gc.ku.a(var7x, ge.kJ);
               }

               var5.c(
                  this.gK,
                  (double)((float)(this.getX() + this.px() / 2.0)),
                  (double)((float)(var4 + this.db() / 2.0 - (double)(var4x / 2) - 24.0)),
                  var7.getRGB()
               );
            }
         );
   }
}
