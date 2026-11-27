package net.optifine.entity.model;

import net.minecraft.client.renderer.entity.RenderIronGolem;
import net.minecraft.client.renderer.entity.RenderManager;

public class af extends h {
   public af() {
      super(net.minecraft.entity.monster.w.class, "iron_golem", 0.5F);
   }

   @Override
   public net.minecraft.client.model.d aCZ() {
      return new net.minecraft.client.model.w();
   }

   @Override
   public net.minecraft.client.model.ag a(net.minecraft.client.model.d var1, String var2) {
      if (!(var1 instanceof net.minecraft.client.model.w var3)) {
         return null;
      } else {
         return var2.equals("head")
            ? var3.bEf
            : (
               var2.equals("body")
                  ? var3.bEg
                  : (
                     var2.equals("left_arm")
                        ? var3.bEi
                        : (var2.equals("right_arm") ? var3.bEh : (var2.equals("left_leg") ? var3.bEj : (var2.equals("right_leg") ? var3.bEk : null)))
                  )
            );
      }
   }

   @Override
   public String[] aDa() {
      return new String[]{"head", "body", "right_arm", "left_arm", "left_leg", "right_leg"};
   }

   @Override
   public g a(net.minecraft.client.model.d var1, float var2) {
      RenderManager var3 = net.minecraft.client.d.BL().Cr();
      RenderIronGolem var4 = new RenderIronGolem(var3);
      var4.caj = var1;
      var4.bXK = var2;
      return var4;
   }
}
