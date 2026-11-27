package net.optifine.entity.model;

import net.minecraft.client.renderer.tileentity.TileEntityRendererDispatcher;
import net.minecraft.client.renderer.tileentity.TileEntitySignRenderer;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;

public class at extends h {
   public at() {
      super(net.minecraft.tileentity.ag.class, "sign", 0.0F);
   }

   @Override
   public net.minecraft.client.model.d aCZ() {
      return new net.minecraft.client.model.aj();
   }

   @Override
   public net.minecraft.client.model.ag a(net.minecraft.client.model.d var1, String var2) {
      if (!(var1 instanceof net.minecraft.client.model.aj var3)) {
         return null;
      } else {
         return var2.equals("board") ? var3.bFC : (var2.equals("stick") ? var3.bFD : null);
      }
   }

   @Override
   public String[] aDa() {
      return new String[]{"board", "stick"};
   }

   @Override
   public g a(net.minecraft.client.model.d var1, float var2) {
      TileEntityRendererDispatcher var3 = TileEntityRendererDispatcher.cet;
      Object var4 = var3.h(net.minecraft.tileentity.ag.class);
      if (!(var4 instanceof TileEntitySignRenderer)) {
         return null;
      } else {
         if (((TileEntitySpecialRenderer)var4).Ob() == null) {
            var4 = new TileEntitySignRenderer();
            ((TileEntitySpecialRenderer)var4).a(var3);
         }

         if (!net.optifine.reflect.g.ewi.aEm()) {
            net.minecraft.src.a.warn("Field not found: TileEntitySignRenderer.model");
            return null;
         } else {
            net.optifine.reflect.g.a(var4, net.optifine.reflect.g.ewi, var1);
            return (g)var4;
         }
      }
   }
}
