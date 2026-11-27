package hackclient.rise;

import net.minecraft.network.play.server.t;

@gm(
   aliases = {"module.render.hurtcamera.name"},
   description = "module.render.hurtcamera.description",
   category = Category.RENDER
)
public final class HurtCameraModule extends gj {
   public final NumberValue arg = new NumberValue("Intensity", this, 1, 0, 1, 0.1);
   @EventLink
   public final dk<Event_fi> arh = var0 -> {
      if (var0.ds() instanceof t var2 && var2.getEntityID() == aHu.bki.getEntityId()) {
         double var3 = (double)var2.dgh / 8000.0;
         double var5 = (double)var2.dgj / 8000.0;
         aHu.bki.cxP = (float)(net.minecraft.util.bt.z(var3, var5) * 180.0 / abs.aKp - (double)aHu.bki.pn);
      }
   };

   @Override
   public void onDisable() {
      aHu.bki.cxP = 0.0F;
   }
}
