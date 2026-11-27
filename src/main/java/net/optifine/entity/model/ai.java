package net.optifine.entity.model;

import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.entity.RenderMinecart;

public class ai extends h {
   public ai() {
      super(net.minecraft.entity.item.k.class, "minecart", 0.5F);
   }

   protected ai(Class var1, String var2, float var3) {
      super(var1, var2, var3);
   }

   @Override
   public net.minecraft.client.model.d aCZ() {
      return new net.minecraft.client.model.aa();
   }

   @Override
   public net.minecraft.client.model.ag a(net.minecraft.client.model.d var1, String var2) {
      if (!(var1 instanceof net.minecraft.client.model.aa var3)) {
         return null;
      } else {
         return var2.equals("bottom")
            ? var3.bEo[0]
            : (
               var2.equals("back")
                  ? var3.bEo[1]
                  : (
                     var2.equals("front")
                        ? var3.bEo[2]
                        : (var2.equals("right") ? var3.bEo[3] : (var2.equals("left") ? var3.bEo[4] : (var2.equals("dirt") ? var3.bEo[5] : null)))
                  )
            );
      }
   }

   @Override
   public String[] aDa() {
      return new String[]{"bottom", "back", "front", "right", "left", "dirt"};
   }

   @Override
   public g a(net.minecraft.client.model.d var1, float var2) {
      RenderManager var3 = net.minecraft.client.d.BL().Cr();
      RenderMinecart var4 = new RenderMinecart(var3);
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
