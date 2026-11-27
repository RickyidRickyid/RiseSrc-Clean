package net.optifine.entity.model;

import net.minecraft.client.renderer.tileentity.TileEntityChestRenderer;
import net.minecraft.client.renderer.tileentity.TileEntityRendererDispatcher;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;

public class r extends h {
   public r() {
      super(net.minecraft.tileentity.m.class, "chest_large", 0.0F);
   }

   @Override
   public net.minecraft.client.model.d aCZ() {
      return new net.minecraft.client.model.x();
   }

   @Override
   public net.minecraft.client.model.ag a(net.minecraft.client.model.d var1, String var2) {
      if (!(var1 instanceof net.minecraft.client.model.k var3)) {
         return null;
      } else {
         return var2.equals("lid") ? var3.bCB : (var2.equals("base") ? var3.bCC : (var2.equals("knob") ? var3.bCD : null));
      }
   }

   @Override
   public String[] aDa() {
      return new String[]{"lid", "base", "knob"};
   }

   @Override
   public g a(net.minecraft.client.model.d var1, float var2) {
      TileEntityRendererDispatcher var3 = TileEntityRendererDispatcher.cet;
      Object var4 = var3.h(net.minecraft.tileentity.m.class);
      if (!(var4 instanceof TileEntityChestRenderer)) {
         return null;
      } else {
         if (((TileEntitySpecialRenderer)var4).Ob() == null) {
            var4 = new TileEntityChestRenderer();
            ((TileEntitySpecialRenderer)var4).a(var3);
         }

         if (!net.optifine.reflect.g.evY.aEm()) {
            net.minecraft.src.a.warn("Field not found: TileEntityChestRenderer.largeChest");
            return null;
         } else {
            net.optifine.reflect.g.a(var4, net.optifine.reflect.g.evY, var1);
            return (g)var4;
         }
      }
   }
}
