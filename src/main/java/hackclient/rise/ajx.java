package hackclient.rise;

import java.util.List;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.entity.RendererLivingEntity;
import org.lwjgl.opengl.Display;

public class ajx extends ajm {
   private final ajn aUu = new ajn("outline.frag", "vertex.vsh");
   private net.minecraft.client.shader.a aUg = new net.minecraft.client.shader.a(aHu.bjX, aHu.bjY, true);

   @Override
   public void a(ajo var1, float var2, List<Runnable> var3) {
      if (Display.isVisible()) {
         switch (ajy.aUv[var1.ordinal()]) {
            case 1:
               this.jR();
               this.c(!var3.isEmpty());
               if (this.bd()) {
                  RendererLivingEntity.can = 0.0F;
                  RendererLivingEntity.cao = 0.0F;
                  this.aUg.aA(true);
                  var3.forEach(Runnable::run);
                  aHu.Bi().aA(true);
                  RendererLivingEntity.can = 64.0F;
                  RendererLivingEntity.cao = 32.0F;
                  RenderHelper.LR();
                  aHu.bkr.JV();
               }
               break;
            case 2:
               this.c(this.bd() || !var3.isEmpty());
               if (this.bd()) {
                  this.aUg.aA(true);
                  var3.forEach(Runnable::run);
                  int var5 = this.aUu.wP();
                  aHu.Bi().aA(true);
                  this.aUu.kw_if();
                  ajp.a(var5, "u_texture", 0);
                  ajp.a(var5, "u_radius", 1.0F);
                  ajp.a(var5, "u_texel_size", 1.0F / (float)aHu.bjX, 1.0F / (float)aHu.bjY);
                  GlStateManager.uk();
                  GlStateManager.h(770, 771, 1, 0);
                  GlStateManager.e(516, 0.0F);
                  this.aUg.RY();
                  ajn.wO();
                  GlStateManager.ul();
                  ajn.stop();
               }
         }
      }
   }

   @Override
   public void jR() {
      this.c(false);
      if (aHu.bjX == this.aUg.cpA && aHu.bjY == this.aUg.cpB) {
         this.aUg.Sb();
      } else {
         this.aUg.RW();
         this.aUg = new net.minecraft.client.shader.a(aHu.bjX, aHu.bjY, true);
      }
   }
}
