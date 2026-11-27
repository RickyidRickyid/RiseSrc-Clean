package hackclient.rise;

import java.awt.Color;
import net.minecraft.client.renderer.GlStateManager;

public class akb {
   private final ajn aUy = new ajn("rogq.frag", "vertex.vsh");

   public void a(float var1, float var2, float var3, float var4, float var5, float var6, Color var7, Color var8) {
      int var9 = this.aUy.wP();
      this.aUy.kw_if();
      ajp.a(var9, "u_size", var3, var4);
      ajp.a(var9, "u_radius", var5);
      ajp.a(var9, "u_border_size", var6);
      ajp.a(var9, "u_color_1", (float)var7.getRed() / 255.0F, (float)var7.getGreen() / 255.0F, (float)var7.getBlue() / 255.0F, (float)var7.getAlpha() / 255.0F);
      ajp.a(var9, "u_color_2", (float)var8.getRed() / 255.0F, (float)var8.getGreen() / 255.0F, (float)var8.getBlue() / 255.0F, (float)var8.getAlpha() / 255.0F);
      GlStateManager.uk();
      GlStateManager.R(770, 771);
      ajn.h((double)var1, (double)var2, (double)var3, (double)var4);
      GlStateManager.ul();
      ajn.stop();
   }

   public void b(double var1, double var3, double var5, double var7, double var9, double var11, Color var13, Color var14) {
      this.a((float)var1, (float)var3, (float)var5, (float)var7, (float)var9, (float)var11, var13, var14);
   }
}
