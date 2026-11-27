package net.optifine.entity.model;

import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.entity.RenderVillager;

public class ba extends h {
   public ba() {
      super(net.minecraft.entity.passive.z.class, "villager", 0.5F);
   }

   @Override
   public net.minecraft.client.model.d aCZ() {
      return new net.minecraft.client.model.ar(0.0F);
   }

   @Override
   public net.minecraft.client.model.ag a(net.minecraft.client.model.d var1, String var2) {
      if (!(var1 instanceof net.minecraft.client.model.ar var3)) {
         return null;
      } else {
         return var2.equals("head")
            ? var3.bGe
            : (
               var2.equals("body")
                  ? var3.bGf
                  : (
                     var2.equals("arms")
                        ? var3.bGg
                        : (var2.equals("left_leg") ? var3.bGi : (var2.equals("right_leg") ? var3.bGh : (var2.equals("nose") ? var3.bGj : null)))
                  )
            );
      }
   }

   @Override
   public String[] aDa() {
      return new String[]{"head", "body", "arms", "right_leg", "left_leg", "nose"};
   }

   @Override
   public g a(net.minecraft.client.model.d var1, float var2) {
      RenderManager var3 = net.minecraft.client.d.BL().Cr();
      RenderVillager var4 = new RenderVillager(var3);
      var4.caj = var1;
      var4.bXK = var2;
      return var4;
   }
}
