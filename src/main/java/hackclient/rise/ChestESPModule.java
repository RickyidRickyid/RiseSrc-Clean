package hackclient.rise;

import java.util.ConcurrentModificationException;
import net.minecraft.client.renderer.entity.RendererLivingEntity;
import net.minecraft.client.renderer.tileentity.TileEntityRendererDispatcher;
import net.minecraft.tileentity.w;

@gm(
   aliases = {"module.render.chestesp.name"},
   description = "module.render.chestesp.description",
   category = Category.RENDER
)
public final class ChestESPModule extends gj {
   @EventLink
   public final dk<Event_fu> aqp = var1 -> {
      Runnable var2 = () -> {
         try {
            aHu.bkd.dGk.forEach(var2xx -> {
               if (var2xx instanceof net.minecraft.tileentity.m || var2xx instanceof w) {
                  RendererLivingEntity.f(this.sj().sk());
                  TileEntityRendererDispatcher.cet.b(var2xx, var1.getPartialTicks());
                  RendererLivingEntity.Op();
               }
            });
         } catch (ConcurrentModificationException var2x) {
         }
      };
      this.b(gh.kV).c(var2);
   };
}
