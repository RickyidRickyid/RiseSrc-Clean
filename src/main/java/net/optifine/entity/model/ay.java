package net.optifine.entity.model;

import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.entity.RenderSpider;

public class ay extends h {
   public ay() {
      super(net.minecraft.entity.monster.ap.class, "spider", 1.0F);
   }

   protected ay(Class var1, String var2, float var3) {
      super(var1, var2, var3);
   }

   @Override
   public net.minecraft.client.model.d aCZ() {
      return new net.minecraft.client.model.ap();
   }

   @Override
   public net.minecraft.client.model.ag a(net.minecraft.client.model.d var1, String var2) {
      if (!(var1 instanceof net.minecraft.client.model.ap var3)) {
         return null;
      } else {
         return var2.equals("head")
            ? var3.bFR
            : (
               var2.equals("neck")
                  ? var3.bFS
                  : (
                     var2.equals("body")
                        ? var3.bFT
                        : (
                           var2.equals("leg1")
                              ? var3.bFU
                              : (
                                 var2.equals("leg2")
                                    ? var3.bFV
                                    : (
                                       var2.equals("leg3")
                                          ? var3.bFW
                                          : (
                                             var2.equals("leg4")
                                                ? var3.bFX
                                                : (
                                                   var2.equals("leg5")
                                                      ? var3.bFY
                                                      : (
                                                         var2.equals("leg6")
                                                            ? var3.bFZ
                                                            : (var2.equals("leg7") ? var3.bGa : (var2.equals("leg8") ? var3.bGb : null))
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
      return new String[]{"head", "neck", "body", "leg1", "leg2", "leg3", "leg4", "leg5", "leg6", "leg7", "leg8"};
   }

   @Override
   public g a(net.minecraft.client.model.d var1, float var2) {
      RenderManager var3 = net.minecraft.client.d.BL().Cr();
      RenderSpider var4 = new RenderSpider(var3);
      var4.caj = var1;
      var4.bXK = var2;
      return var4;
   }
}
