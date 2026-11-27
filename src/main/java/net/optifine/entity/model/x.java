package net.optifine.entity.model;

import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.tileentity.RenderEnderCrystal;

public class x extends h {
   public x() {
      this("end_crystal");
   }

   protected x(String var1) {
      super(net.minecraft.entity.item.c.class, var1, 0.5F);
   }

   @Override
   public net.minecraft.client.model.d aCZ() {
      return new net.minecraft.client.model.p(0.0F, true);
   }

   @Override
   public net.minecraft.client.model.ag a(net.minecraft.client.model.d var1, String var2) {
      if (!(var1 instanceof net.minecraft.client.model.p var3)) {
         return null;
      } else {
         return var2.equals("cube")
            ? (net.minecraft.client.model.ag)net.optifine.reflect.g.a(var3, net.optifine.reflect.g.euS, 0)
            : (
               var2.equals("glass")
                  ? (net.minecraft.client.model.ag)net.optifine.reflect.g.a(var3, net.optifine.reflect.g.euS, 1)
                  : (var2.equals("base") ? (net.minecraft.client.model.ag)net.optifine.reflect.g.a(var3, net.optifine.reflect.g.euS, 2) : null)
            );
      }
   }

   @Override
   public String[] aDa() {
      return new String[]{"cube", "glass", "base"};
   }

   @Override
   public g a(net.minecraft.client.model.d var1, float var2) {
      RenderManager var3 = net.minecraft.client.d.BL().Cr();
      Render var4 = var3.Oj().get(net.minecraft.entity.item.c.class);
      if (!(var4 instanceof RenderEnderCrystal var5)) {
         net.minecraft.src.a.warn("Not an instance of RenderEnderCrystal: " + var4);
         return null;
      } else if (!net.optifine.reflect.g.euU.aEm()) {
         net.minecraft.src.a.warn("Field not found: RenderEnderCrystal.modelEnderCrystal");
         return null;
      } else {
         net.optifine.reflect.g.a(var5, net.optifine.reflect.g.euU, var1);
         var5.bXK = var2;
         return var5;
      }
   }
}
