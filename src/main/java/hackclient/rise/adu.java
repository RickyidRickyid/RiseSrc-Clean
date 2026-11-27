package hackclient.rise;

import java.awt.Color;
import net.minecraft.util.ResourceLocation;

public class adu extends adr {
   private final ResourceLocation aFr;

   public adu(double var1, double var3, double var5, double var7, Runnable var9, ResourceLocation var10) {
      super(var1, var3, var5, var7, var9);
      this.aFr = var10;
   }

   @Override
   public void c(int var1, int var2, float var3) {
      super.c(var1, var2, var3);
      double var4 = this.getY();
      double var6 = var4 / this.getY();
      Color var8 = ajd.d(Color.BLACK, (int)(var6 * 100.0));
      Color var9 = ajd.d(Color.WHITE, (int)(var6 * (50.0 + this.pw().tp() * 2.0)));
      this.b(gh.kW).c(() -> RenderUtil.c(this.getX(), this.getY(), this.px(), this.db(), 5.0, Color.WHITE));
      this.b(gh.kV).c(() -> RenderUtil.c(this.getX() + 0.5, var4 + 0.5, this.px() - 1.0, this.db() - 1.0, 6.0, var8));
      this.b(gh.kX).c(() -> {
         RenderUtil.c(this.getX(), var4, this.px(), this.db(), 5.0, ajd.d(Color.WHITE, (int)this.pw().tp() / 3));
         RenderUtil.a(this.getX(), var4, this.px(), this.db(), 5.0, 0.5, ajd.d(Color.WHITE, (int)this.pw().tp() / 3));
         RenderUtil.a(this.aFr, this.getX() + this.px() / 2.0 - 8.0, var4 + this.db() / 2.0 - 8.0, 16.0, 16.0, var9);
      });
   }
}
