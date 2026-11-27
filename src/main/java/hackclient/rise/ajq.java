package hackclient.rise;

import java.util.List;
import lombok.Generated;
import net.minecraft.client.renderer.GlStateManager;
import org.lwjgl.opengl.Display;

public class ajq extends ajm {
   private final ajn aUf = new ajn("alpha.frag", "vertex.vsh");
   private net.minecraft.client.shader.a aUg = new net.minecraft.client.shader.a(aHu.bjX, aHu.bjY, true);
   private float arW;

   @Override
   public void a(ajo var1, float var2, List<Runnable> var3) {
      if (Display.isVisible()) {
         if (var1 == ajo.aUd) {
            this.jR();
            this.c(true);
            if (this.bd()) {
               this.aUg.aA(true);
               var3.forEach(Runnable::run);
               aHu.Bi().aA(true);
               int var4 = this.aUf.wP();
               this.aUf.kw_if();
               ajp.a(var4, "u_diffuse_sampler", 0);
               ajp.a(var4, "u_alpha", this.arW);
               GlStateManager.uk();
               GlStateManager.R(770, 771);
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
      if (aHu.bjX == this.aUg.cpA && aHu.bjY == this.aUg.cpB) {
         this.aUg.Sb();
      } else {
         this.aUg.RW();
         this.aUg = new net.minecraft.client.shader.a(aHu.bjX, aHu.bjY, true);
      }

      this.aUg.i(0.0F, 0.0F, 0.0F, 0.0F);
   }

   @Generated
   public void p(float var1) {
      this.arW = var1;
   }
}
