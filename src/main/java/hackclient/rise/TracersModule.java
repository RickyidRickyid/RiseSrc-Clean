package hackclient.rise;

import java.awt.Color;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.Entity;

@gm(
   aliases = {"module.render.tracers.name"},
   description = "module.render.tracers.description",
   category = Category.RENDER
)
public final class TracersModule extends gj {
   @EventLink
   public final dk<Event_fu> atg = var1 -> {
      if (!aHu.aLB.clm) {
         GlStateManager.KH();
         GlStateManager.KG();
         aHu.bkr.ao(aHu.bka.caw);

         for (Entity var3 : bv.b(true, true, false, false, false)) {
            if (var3 != aHu.bki && !var3.cvw && !a.a.x().a(var3)) {
               double var4 = var3.cvC + (var3.gW - var3.cvC) * (double)var1.getPartialTicks();
               double var6 = var3.cvD + (var3.gX - var3.cvD) * (double)var1.getPartialTicks() + 1.62F;
               double var8 = var3.cvE + (var3.gY - var3.cvE) * (double)var1.getPartialTicks();
               Color var10 = ajd.d(ajd.a(this.sj().sl(), this.sj().sk(), (double)Math.min(1.0F, aHu.bki.T(var3) / 50.0F)), 128);
               aHu.Cr();
               double var10000 = RenderManager.bYY;
               aHu.Cr();
               double var10001 = RenderManager.bYZ + (double)aHu.bki.getEyeHeight();
               aHu.Cr();
               RenderUtil.a(var10000, var10001, RenderManager.bZa, var4, var6, var8, var10, 1.5F);
            }
         }

         GlStateManager.KJ();
         GlStateManager.KI();
      }
   };
}
