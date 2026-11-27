package net.optifine.entity.model;

import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.entity.RenderWolf;

public class be extends h {
   public be() {
      super(net.minecraft.entity.passive.ai.class, "wolf", 0.5F);
   }

   @Override
   public net.minecraft.client.model.d aCZ() {
      return new net.minecraft.client.model.au();
   }

   @Override
   public net.minecraft.client.model.ag a(net.minecraft.client.model.d var1, String var2) {
      if (!(var1 instanceof net.minecraft.client.model.au var3)) {
         return null;
      } else {
         return var2.equals("head")
            ? var3.bGp
            : (
               var2.equals("body")
                  ? var3.bGq
                  : (
                     var2.equals("leg1")
                        ? var3.bGr
                        : (
                           var2.equals("leg2")
                              ? var3.bGs
                              : (
                                 var2.equals("leg3")
                                    ? var3.bGt
                                    : (
                                       var2.equals("leg4")
                                          ? var3.bGu
                                          : (
                                             var2.equals("tail")
                                                ? (net.minecraft.client.model.ag)net.optifine.reflect.g.a(var3, net.optifine.reflect.g.evF)
                                                : (
                                                   var2.equals("mane")
                                                      ? (net.minecraft.client.model.ag)net.optifine.reflect.g.a(var3, net.optifine.reflect.g.evG)
                                                      : null
                                                )
                                          )
                                    )
                              )
                        )
                  )
            );
      }
   }

   @Override
   public String[] aDa() {
      return new String[]{"head", "body", "leg1", "leg2", "leg3", "leg4", "tail", "mane"};
   }

   @Override
   public g a(net.minecraft.client.model.d var1, float var2) {
      RenderManager var3 = net.minecraft.client.d.BL().Cr();
      return new RenderWolf(var3, var1, var2);
   }
}
