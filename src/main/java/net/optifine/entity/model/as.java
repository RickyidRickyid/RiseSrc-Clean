package net.optifine.entity.model;

import java.util.Iterator;
import java.util.List;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.entity.RenderSheep;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;
import net.minecraft.client.renderer.entity.layers.LayerSheepWool;

public class as extends ap {
   public as() {
      super(net.minecraft.entity.passive.u.class, "sheep_wool", 0.7F);
   }

   @Override
   public net.minecraft.client.model.d aCZ() {
      return new net.minecraft.client.model.ah();
   }

   @Override
   public g a(net.minecraft.client.model.d var1, float var2) {
      RenderManager var3 = net.minecraft.client.d.BL().Cr();
      Object var4 = var3.Oj().get(net.minecraft.entity.passive.u.class);
      if (!(var4 instanceof RenderSheep)) {
         net.minecraft.src.a.warn("Not a RenderSheep: " + var4);
         return null;
      } else {
         if (((Render)var4).Ob() == null) {
            var4 = new RenderSheep(var3, new net.minecraft.client.model.ai(), 0.7F);
         }

         RenderSheep var5 = (RenderSheep)var4;
         List var6 = var5.Os();
         Iterator var7 = var6.iterator();

         while (var7.hasNext()) {
            LayerRenderer var8 = (LayerRenderer)var7.next();
            if (var8 instanceof LayerSheepWool) {
               var7.remove();
            }
         }

         LayerSheepWool var9 = new LayerSheepWool(var5);
         var9.cbq = (net.minecraft.client.model.ah)var1;
         var5.a(var9);
         return var5;
      }
   }
}
