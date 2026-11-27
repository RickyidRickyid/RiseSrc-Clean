package hackclient.rise;

import java.awt.Color;
import net.minecraft.client.renderer.GlStateManager;

public final class aka {
   private final ajn aUxx = new ajn("rgqtest.glsl", "vertex.vsh");

   public void a(
      float var1,
      float var2,
      float var3,
      float var4,
      float var5,
      Color var6,
      Color var7,
      boolean var8,
      boolean var9,
      boolean var10,
      boolean var11,
      boolean var12
   ) {
      int var13 = this.aUxx.wP();
      this.aUxx.kw_if();
      ajp.a(var13, "u_size", var3, var4);
      ajp.a(var13, "u_radius", var5);
      ajp.a(
         var13,
         "u_first_color",
         (float)var6.getRed() / 255.0F,
         (float)var6.getGreen() / 255.0F,
         (float)var6.getBlue() / 255.0F,
         (float)var6.getAlpha() / 255.0F
      );
      ajp.a(
         var13,
         "u_second_color",
         (float)var7.getRed() / 255.0F,
         (float)var7.getGreen() / 255.0F,
         (float)var7.getBlue() / 255.0F,
         (float)var7.getAlpha() / 255.0F
      );
      ajp.a(var13, "u_direction", var8 ? 1 : 0);
      ajp.a(var13, "u_time", (float)(System.currentTimeMillis() - net.minecraft.client.d.BL().Cy()) / 1000.0F);
      ajp.a(var13, "u_edges", var9 ? 1.0F : 0.0F, var10 ? 1.0F : 0.0F, var11 ? 1.0F : 0.0F, var12 ? 1.0F : 0.0F);
      GlStateManager.uk();
      GlStateManager.R(770, 771);
      ajn.h((double)var1, (double)var2, (double)var3, (double)var4);
      GlStateManager.ul();
      ajn.stop();
   }

   public void c(double var1, double var3, double var5, double var7, double var9, Color var11, Color var12, boolean var13) {
      this.a((float)var1, (float)var3, (float)var5, (float)var7, (float)var9, var11, var12, var13, true, true, true, true);
   }
}
