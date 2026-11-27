package net.optifine.entity.model;

import net.minecraft.client.renderer.entity.RenderChicken;
import net.minecraft.client.renderer.entity.RenderManager;

public class s extends h {
   public s() {
      super(net.minecraft.entity.passive.d.class, "chicken", 0.3F);
   }

   @Override
   public net.minecraft.client.model.d aCZ() {
      return new net.minecraft.client.model.l();
   }

   @Override
   public net.minecraft.client.model.ag a(net.minecraft.client.model.d var1, String var2) {
      if (!(var1 instanceof net.minecraft.client.model.l var3)) {
         return null;
      } else {
         return var2.equals("head")
            ? var3.bCE
            : (
               var2.equals("body")
                  ? var3.bCF
                  : (
                     var2.equals("right_leg")
                        ? var3.bCG
                        : (
                           var2.equals("left_leg")
                              ? var3.bCH
                              : (
                                 var2.equals("right_wing")
                                    ? var3.bCI
                                    : (var2.equals("left_wing") ? var3.bCJ : (var2.equals("bill") ? var3.bCK : (var2.equals("chin") ? var3.bCL : null)))
                              )
                        )
                  )
            );
      }
   }

   @Override
   public String[] aDa() {
      return new String[]{"head", "body", "right_leg", "left_leg", "right_wing", "left_wing", "bill", "chin"};
   }

   @Override
   public g a(net.minecraft.client.model.d var1, float var2) {
      RenderManager var3 = net.minecraft.client.d.BL().Cr();
      return new RenderChicken(var3, var1, var2);
   }
}
