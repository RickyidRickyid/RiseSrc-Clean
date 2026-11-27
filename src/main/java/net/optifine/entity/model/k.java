package net.optifine.entity.model;

import net.minecraft.client.renderer.entity.RenderBat;
import net.minecraft.client.renderer.entity.RenderManager;

public class k extends h {
   public k() {
      super(net.minecraft.entity.passive.c.class, "bat", 0.25F);
   }

   @Override
   public net.minecraft.client.model.d aCZ() {
      return new net.minecraft.client.model.e();
   }

   @Override
   public net.minecraft.client.model.ag a(net.minecraft.client.model.d var1, String var2) {
      if (!(var1 instanceof net.minecraft.client.model.e var3)) {
         return null;
      } else {
         return var2.equals("head")
            ? (net.minecraft.client.model.ag)net.optifine.reflect.g.a(var3, net.optifine.reflect.g.euI, 0)
            : (
               var2.equals("body")
                  ? (net.minecraft.client.model.ag)net.optifine.reflect.g.a(var3, net.optifine.reflect.g.euI, 1)
                  : (
                     var2.equals("right_wing")
                        ? (net.minecraft.client.model.ag)net.optifine.reflect.g.a(var3, net.optifine.reflect.g.euI, 2)
                        : (
                           var2.equals("left_wing")
                              ? (net.minecraft.client.model.ag)net.optifine.reflect.g.a(var3, net.optifine.reflect.g.euI, 3)
                              : (
                                 var2.equals("outer_right_wing")
                                    ? (net.minecraft.client.model.ag)net.optifine.reflect.g.a(var3, net.optifine.reflect.g.euI, 4)
                                    : (
                                       var2.equals("outer_left_wing")
                                          ? (net.minecraft.client.model.ag)net.optifine.reflect.g.a(var3, net.optifine.reflect.g.euI, 5)
                                          : null
                                    )
                              )
                        )
                  )
            );
      }
   }

   @Override
   public String[] aDa() {
      return new String[]{"head", "body", "right_wing", "left_wing", "outer_right_wing", "outer_left_wing"};
   }

   @Override
   public g a(net.minecraft.client.model.d var1, float var2) {
      RenderManager var3 = net.minecraft.client.d.BL().Cr();
      RenderBat var4 = new RenderBat(var3);
      var4.caj = var1;
      var4.bXK = var2;
      return var4;
   }
}
