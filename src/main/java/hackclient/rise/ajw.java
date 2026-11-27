package hackclient.rise;

import java.util.List;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import org.lwjgl.opengl.Display;

public class ajw extends ajm {
   private final ajn aUt = new ajn("main_menu/background.frag", "vertex.vsh");
   private net.minecraft.client.shader.a aUi = new net.minecraft.client.shader.a(aHu.bjX, aHu.bjY, true);

   @Override
   public void a(ajo var1, float var2, List<Runnable> var3) {
      if (Display.isVisible()) {
         if (var1 == ajo.aUd) {
            this.jR();
            int var4 = this.aUt.wP();
            new ScaledResolution(aHu);
            GlStateManager.uk();
            GlStateManager.R(770, 771);
            GlStateManager.Kk();
            aHu.Bi().aA(true);
            this.aUt.kw_if();
            ajp.a(var4, "resolution", (float)aHu.bjX, (float)aHu.bjY);
            ajp.a(var4, "time", (float)(System.currentTimeMillis() - aHu.Cy()) / 1000.0F);
            ajn.wO();
            ajn.stop();
         }
      }
   }

   @Override
   public void jR() {
      this.c(true);
      if (aHu.bjX == this.aUi.cpA && aHu.bjY == this.aUi.cpB) {
         this.aUi.Sb();
      } else {
         this.aUi.RW();
         this.aUi = new net.minecraft.client.shader.a(aHu.bjX, aHu.bjY, true);
      }
   }
}
