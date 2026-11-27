package net.optifine.entity.model;

import net.minecraft.client.renderer.tileentity.TileEntityEnchantmentTableRenderer;
import net.minecraft.client.renderer.tileentity.TileEntityRendererDispatcher;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;

public class o extends h {
   public o() {
      super(net.minecraft.tileentity.u.class, "book", 0.0F);
   }

   @Override
   public net.minecraft.client.model.d aCZ() {
      return new net.minecraft.client.model.i();
   }

   @Override
   public net.minecraft.client.model.ag a(net.minecraft.client.model.d var1, String var2) {
      if (!(var1 instanceof net.minecraft.client.model.i var3)) {
         return null;
      } else {
         return var2.equals("cover_right")
            ? var3.bCl
            : (
               var2.equals("cover_left")
                  ? var3.bCm
                  : (
                     var2.equals("pages_right")
                        ? var3.bCn
                        : (
                           var2.equals("pages_left")
                              ? var3.bCo
                              : (
                                 var2.equals("flipping_page_right")
                                    ? var3.bCp
                                    : (var2.equals("flipping_page_left") ? var3.bCq : (var2.equals("book_spine") ? var3.bCr : null))
                              )
                        )
                  )
            );
      }
   }

   @Override
   public String[] aDa() {
      return new String[]{"cover_right", "cover_left", "pages_right", "pages_left", "flipping_page_right", "flipping_page_left", "book_spine"};
   }

   @Override
   public g a(net.minecraft.client.model.d var1, float var2) {
      TileEntityRendererDispatcher var3 = TileEntityRendererDispatcher.cet;
      Object var4 = var3.h(net.minecraft.tileentity.u.class);
      if (!(var4 instanceof TileEntityEnchantmentTableRenderer)) {
         return null;
      } else {
         if (((TileEntitySpecialRenderer)var4).Ob() == null) {
            var4 = new TileEntityEnchantmentTableRenderer();
            ((TileEntitySpecialRenderer)var4).a(var3);
         }

         if (!net.optifine.reflect.g.ewc.aEm()) {
            net.minecraft.src.a.warn("Field not found: TileEntityEnchantmentTableRenderer.modelBook");
            return null;
         } else {
            net.optifine.reflect.g.a(var4, net.optifine.reflect.g.ewc, var1);
            return (g)var4;
         }
      }
   }
}
