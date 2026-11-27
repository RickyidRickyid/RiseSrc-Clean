package net.optifine.entity.model;

import net.minecraft.client.renderer.entity.RenderDragon;
import net.minecraft.client.renderer.entity.RenderManager;

public class v extends h {
   public v() {
      super(net.minecraft.entity.boss.b.class, "dragon", 0.5F);
   }

   @Override
   public net.minecraft.client.model.d aCZ() {
      return new net.minecraft.client.model.o(0.0F);
   }

   @Override
   public net.minecraft.client.model.ag a(net.minecraft.client.model.d var1, String var2) {
      if (!(var1 instanceof net.minecraft.client.model.o var3)) {
         return null;
      } else {
         return var2.equals("head")
            ? (net.minecraft.client.model.ag)net.optifine.reflect.g.a(var3, net.optifine.reflect.g.euQ, 0)
            : (
               var2.equals("spine")
                  ? (net.minecraft.client.model.ag)net.optifine.reflect.g.a(var3, net.optifine.reflect.g.euQ, 1)
                  : (
                     var2.equals("jaw")
                        ? (net.minecraft.client.model.ag)net.optifine.reflect.g.a(var3, net.optifine.reflect.g.euQ, 2)
                        : (
                           var2.equals("body")
                              ? (net.minecraft.client.model.ag)net.optifine.reflect.g.a(var3, net.optifine.reflect.g.euQ, 3)
                              : (
                                 var2.equals("rear_leg")
                                    ? (net.minecraft.client.model.ag)net.optifine.reflect.g.a(var3, net.optifine.reflect.g.euQ, 4)
                                    : (
                                       var2.equals("front_leg")
                                          ? (net.minecraft.client.model.ag)net.optifine.reflect.g.a(var3, net.optifine.reflect.g.euQ, 5)
                                          : (
                                             var2.equals("rear_leg_tip")
                                                ? (net.minecraft.client.model.ag)net.optifine.reflect.g.a(var3, net.optifine.reflect.g.euQ, 6)
                                                : (
                                                   var2.equals("front_leg_tip")
                                                      ? (net.minecraft.client.model.ag)net.optifine.reflect.g.a(var3, net.optifine.reflect.g.euQ, 7)
                                                      : (
                                                         var2.equals("rear_foot")
                                                            ? (net.minecraft.client.model.ag)net.optifine.reflect.g.a(var3, net.optifine.reflect.g.euQ, 8)
                                                            : (
                                                               var2.equals("front_foot")
                                                                  ? (net.minecraft.client.model.ag)net.optifine.reflect.g.a(var3, net.optifine.reflect.g.euQ, 9)
                                                                  : (
                                                                     var2.equals("wing")
                                                                        ? (net.minecraft.client.model.ag)net.optifine.reflect.g.a(
                                                                           var3, net.optifine.reflect.g.euQ, 10
                                                                        )
                                                                        : (
                                                                           var2.equals("wing_tip")
                                                                              ? (net.minecraft.client.model.ag)net.optifine.reflect.g.a(
                                                                                 var3, net.optifine.reflect.g.euQ, 11
                                                                              )
                                                                              : null
                                                                        )
                                                                  )
                                                            )
                                                      )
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
      return new String[]{
         "head", "spine", "jaw", "body", "rear_leg", "front_leg", "rear_leg_tip", "front_leg_tip", "rear_foot", "front_foot", "wing", "wing_tip"
      };
   }

   @Override
   public g a(net.minecraft.client.model.d var1, float var2) {
      RenderManager var3 = net.minecraft.client.d.BL().Cr();
      RenderDragon var4 = new RenderDragon(var3);
      var4.caj = var1;
      var4.bXK = var2;
      return var4;
   }
}
