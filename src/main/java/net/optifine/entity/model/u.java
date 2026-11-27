package net.optifine.entity.model;

import net.minecraft.client.renderer.entity.RenderCreeper;
import net.minecraft.client.renderer.entity.RenderManager;

public class u extends h {
   public u() {
      super(net.minecraft.entity.monster.d.class, "creeper", 0.5F);
   }

   @Override
   public net.minecraft.client.model.d aCZ() {
      return new net.minecraft.client.model.n();
   }

   @Override
   public net.minecraft.client.model.ag a(net.minecraft.client.model.d var1, String var2) {
      if (!(var1 instanceof net.minecraft.client.model.n var3)) {
         return null;
      } else {
         return var2.equals("head")
            ? var3.bCE
            : (
               var2.equals("armor")
                  ? var3.bCM
                  : (
                     var2.equals("body")
                        ? var3.bCF
                        : (
                           var2.equals("leg1")
                              ? var3.bCN
                              : (var2.equals("leg2") ? var3.bCO : (var2.equals("leg3") ? var3.bCP : (var2.equals("leg4") ? var3.bCQ : null)))
                        )
                  )
            );
      }
   }

   @Override
   public String[] aDa() {
      return new String[]{"head", "armor", "body", "leg1", "leg2", "leg3", "leg4"};
   }

   @Override
   public g a(net.minecraft.client.model.d var1, float var2) {
      RenderManager var3 = net.minecraft.client.d.BL().Cr();
      RenderCreeper var4 = new RenderCreeper(var3);
      var4.caj = var1;
      var4.bXK = var2;
      return var4;
   }
}
