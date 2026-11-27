package net.optifine.entity.model;

import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.entity.RenderTntMinecart;

public class ak extends ai {
   public ak() {
      super(net.minecraft.entity.item.s.class, "tnt_minecart", 0.5F);
   }

   @Override
   public g a(net.minecraft.client.model.d var1, float var2) {
      RenderManager var3 = net.minecraft.client.d.BL().Cr();
      RenderTntMinecart var4 = new RenderTntMinecart(var3);
      if (!net.optifine.reflect.g.evN.aEm()) {
         net.minecraft.src.a.warn("Field not found: RenderMinecart.modelMinecart");
         return null;
      } else {
         net.optifine.reflect.g.a(var4, net.optifine.reflect.g.evN, var1);
         var4.bXK = var2;
         return var4;
      }
   }
}
