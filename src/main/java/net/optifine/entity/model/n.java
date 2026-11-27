package net.optifine.entity.model;

import net.minecraft.client.renderer.entity.RenderBoat;
import net.minecraft.client.renderer.entity.RenderManager;

public class n extends h {
   public n() {
      super(net.minecraft.entity.item.b.class, "boat", 0.5F);
   }

   @Override
   public net.minecraft.client.model.d aCZ() {
      return new net.minecraft.client.model.h();
   }

   @Override
   public net.minecraft.client.model.ag a(net.minecraft.client.model.d var1, String var2) {
      if (!(var1 instanceof net.minecraft.client.model.h var3)) {
         return null;
      } else {
         return var2.equals("bottom")
            ? var3.bCk[0]
            : (
               var2.equals("back")
                  ? var3.bCk[1]
                  : (var2.equals("front") ? var3.bCk[2] : (var2.equals("right") ? var3.bCk[3] : (var2.equals("left") ? var3.bCk[4] : null)))
            );
      }
   }

   @Override
   public String[] aDa() {
      return new String[]{"bottom", "back", "front", "right", "left"};
   }

   @Override
   public g a(net.minecraft.client.model.d var1, float var2) {
      RenderManager var3 = net.minecraft.client.d.BL().Cr();
      RenderBoat var4 = new RenderBoat(var3);
      if (!net.optifine.reflect.g.evL.aEm()) {
         net.minecraft.src.a.warn("Field not found: RenderBoat.modelBoat");
         return null;
      } else {
         net.optifine.reflect.g.a(var4, net.optifine.reflect.g.evL, var1);
         var4.bXK = var2;
         return var4;
      }
   }
}
