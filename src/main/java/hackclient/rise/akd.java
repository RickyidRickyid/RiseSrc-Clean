package hackclient.rise;

import java.awt.Color;
import net.minecraft.client.renderer.GlStateManager;

public class akd {
   private final ajn aUA = new ajn("rq.frag", "vertex.vsh");

   public void a(float var1, float var2, float var3, float var4, float var5, Color var6, boolean var7, boolean var8, boolean var9, boolean var10) {
      int var11 = this.aUA.wP();
      this.aUA.kw_if();
      ajp.a(var11, "u_size", var3, var4);
      ajp.a(var11, "u_radius", var5);
      ajp.a(var11, "u_color", (float)var6.getRed() / 255.0F, (float)var6.getGreen() / 255.0F, (float)var6.getBlue() / 255.0F, (float)var6.getAlpha() / 255.0F);
      ajp.a(var11, "u_edges", var7 ? 1.0F : 0.0F, var8 ? 1.0F : 0.0F, var9 ? 1.0F : 0.0F, var10 ? 1.0F : 0.0F);
      GlStateManager.uk();
      ajn.h((double)var1, (double)var2, (double)var3, (double)var4);
      GlStateManager.ul();
      ajn.stop();
   }

   public void b(double var1, double var3, double var5, double var7, double var9, Color var11, boolean var12, boolean var13, boolean var14, boolean var15) {
      this.a((float)var1, (float)var3, (float)var5, (float)var7, (float)var9, var11, var12, var13, var14, var15);
   }

   public void d(double var1, double var3, double var5, double var7, double var9, Color var11) {
      this.a((float)var1, (float)var3, (float)var5, (float)var7, (float)var9, var11, true, true, true, true);
   }
}
