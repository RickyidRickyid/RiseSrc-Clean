package net.optifine.entity.model;

import net.minecraft.client.renderer.tileentity.TileEntityBannerRenderer;
import net.minecraft.client.renderer.tileentity.TileEntityRendererDispatcher;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;

public class j extends h {
   public j() {
      super(net.minecraft.tileentity.h.class, "banner", 0.0F);
   }

   @Override
   public net.minecraft.client.model.d aCZ() {
      return new net.minecraft.client.model.c();
   }

   @Override
   public net.minecraft.client.model.ag a(net.minecraft.client.model.d var1, String var2) {
      if (!(var1 instanceof net.minecraft.client.model.c var3)) {
         return null;
      } else {
         return var2.equals("slate") ? var3.bBJ : (var2.equals("stand") ? var3.bBK : (var2.equals("top") ? var3.bBL : null));
      }
   }

   @Override
   public String[] aDa() {
      return new String[]{"slate", "stand", "top"};
   }

   @Override
   public g a(net.minecraft.client.model.d var1, float var2) {
      TileEntityRendererDispatcher var3 = TileEntityRendererDispatcher.cet;
      Object var4 = var3.h(net.minecraft.tileentity.h.class);
      if (!(var4 instanceof TileEntityBannerRenderer)) {
         return null;
      } else {
         if (((TileEntitySpecialRenderer)var4).Ob() == null) {
            var4 = new TileEntityBannerRenderer();
            ((TileEntitySpecialRenderer)var4).a(var3);
         }

         if (!net.optifine.reflect.g.evR.aEm()) {
            net.minecraft.src.a.warn("Field not found: TileEntityBannerRenderer.bannerModel");
            return null;
         } else {
            net.optifine.reflect.g.a(var4, net.optifine.reflect.g.evR, var1);
            return (g)var4;
         }
      }
   }
}
