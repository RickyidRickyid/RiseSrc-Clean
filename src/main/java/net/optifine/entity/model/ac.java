package net.optifine.entity.model;

import net.minecraft.client.renderer.tileentity.TileEntityRendererDispatcher;
import net.minecraft.client.renderer.tileentity.TileEntitySkullRenderer;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;

public class ac extends h {
   public ac() {
      super(net.minecraft.tileentity.aj.class, "head_humanoid", 0.0F);
   }

   @Override
   public net.minecraft.client.model.d aCZ() {
      return new net.minecraft.client.model.v();
   }

   @Override
   public net.minecraft.client.model.ag a(net.minecraft.client.model.d var1, String var2) {
      if (!(var1 instanceof net.minecraft.client.model.v var3)) {
         return null;
      } else {
         return var2.equals("head")
            ? var3.bFJ
            : (
               var2.equals("head2")
                  ? (!net.optifine.reflect.g.euG.aEm() ? null : (net.minecraft.client.model.ag)net.optifine.reflect.g.a(var3, net.optifine.reflect.g.euG))
                  : null
            );
      }
   }

   @Override
   public String[] aDa() {
      return new String[]{"head"};
   }

   @Override
   public g a(net.minecraft.client.model.d var1, float var2) {
      TileEntityRendererDispatcher var3 = TileEntityRendererDispatcher.cet;
      Object var4 = var3.h(net.minecraft.tileentity.aj.class);
      if (!(var4 instanceof TileEntitySkullRenderer)) {
         return null;
      } else {
         if (((TileEntitySpecialRenderer)var4).Ob() == null) {
            var4 = new TileEntitySkullRenderer();
            ((TileEntitySpecialRenderer)var4).a(var3);
         }

         if (!net.optifine.reflect.g.ewl.aEm()) {
            net.minecraft.src.a.warn("Field not found: TileEntitySkullRenderer.humanoidHead");
            return null;
         } else {
            net.optifine.reflect.g.a(var4, net.optifine.reflect.g.ewl, var1);
            return (g)var4;
         }
      }
   }
}
