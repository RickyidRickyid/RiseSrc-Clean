package net.optifine.entity.model;

import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.entity.RenderSnowMan;

public class ax extends h {
   public ax() {
      super(net.minecraft.entity.monster.ao.class, "snow_golem", 0.5F);
   }

   @Override
   public net.minecraft.client.model.d aCZ() {
      return new net.minecraft.client.model.ao();
   }

   @Override
   public net.minecraft.client.model.ag a(net.minecraft.client.model.d var1, String var2) {
      if (!(var1 instanceof net.minecraft.client.model.ao var3)) {
         return null;
      } else {
         return var2.equals("body")
            ? var3.bCF
            : (
               var2.equals("body_bottom")
                  ? var3.bFO
                  : (var2.equals("head") ? var3.bCE : (var2.equals("left_hand") ? var3.bFQ : (var2.equals("right_hand") ? var3.bFP : null)))
            );
      }
   }

   @Override
   public String[] aDa() {
      return new String[]{"body", "body_bottom", "head", "right_hand", "left_hand"};
   }

   @Override
   public g a(net.minecraft.client.model.d var1, float var2) {
      RenderManager var3 = net.minecraft.client.d.BL().Cr();
      RenderSnowMan var4 = new RenderSnowMan(var3);
      var4.caj = var1;
      var4.bXK = var2;
      return var4;
   }
}
