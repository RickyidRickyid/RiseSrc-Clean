package net.optifine.entity.model;

import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.tileentity.RenderWitherSkull;

public class bd extends h {
   public bd() {
      super(net.minecraft.entity.projectile.j.class, "wither_skull", 0.0F);
   }

   @Override
   public net.minecraft.client.model.d aCZ() {
      return new net.minecraft.client.model.am();
   }

   @Override
   public net.minecraft.client.model.ag a(net.minecraft.client.model.d var1, String var2) {
      if (!(var1 instanceof net.minecraft.client.model.am var3)) {
         return null;
      } else {
         return var2.equals("head") ? var3.bFJ : null;
      }
   }

   @Override
   public String[] aDa() {
      return new String[]{"head"};
   }

   @Override
   public g a(net.minecraft.client.model.d var1, float var2) {
      RenderManager var3 = net.minecraft.client.d.BL().Cr();
      RenderWitherSkull var4 = new RenderWitherSkull(var3);
      if (!net.optifine.reflect.g.evP.aEm()) {
         net.minecraft.src.a.warn("Field not found: RenderWitherSkull_model");
         return null;
      } else {
         net.optifine.reflect.g.a(var4, net.optifine.reflect.g.evP, var1);
         var4.bXK = var2;
         return var4;
      }
   }
}
