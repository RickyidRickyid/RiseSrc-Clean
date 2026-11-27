package net.optifine.entity.model;

import net.minecraft.client.renderer.entity.RenderLeashKnot;
import net.minecraft.client.renderer.entity.RenderManager;

public class ag extends h {
   public ag() {
      super(net.minecraft.entity.m.class, "lead_knot", 0.0F);
   }

   @Override
   public net.minecraft.client.model.d aCZ() {
      return new net.minecraft.client.model.y();
   }

   @Override
   public net.minecraft.client.model.ag a(net.minecraft.client.model.d var1, String var2) {
      if (!(var1 instanceof net.minecraft.client.model.y var3)) {
         return null;
      } else {
         return var2.equals("knot") ? var3.bEl : null;
      }
   }

   @Override
   public String[] aDa() {
      return new String[]{"knot"};
   }

   @Override
   public g a(net.minecraft.client.model.d var1, float var2) {
      RenderManager var3 = net.minecraft.client.d.BL().Cr();
      RenderLeashKnot var4 = new RenderLeashKnot(var3);
      if (!net.optifine.reflect.g.evi.aEm()) {
         net.minecraft.src.a.warn("Field not found: RenderLeashKnot.leashKnotModel");
         return null;
      } else {
         net.optifine.reflect.g.a(var4, net.optifine.reflect.g.evi, var1);
         var4.bXK = var2;
         return var4;
      }
   }
}
