package net.optifine.entity.model;

import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.entity.RenderSkeleton;

public class av extends l {
   public av() {
      super(net.minecraft.entity.monster.ah.class, "skeleton", 0.7F);
   }

   @Override
   public net.minecraft.client.model.d aCZ() {
      return new net.minecraft.client.model.al();
   }

   @Override
   public g a(net.minecraft.client.model.d var1, float var2) {
      RenderManager var3 = net.minecraft.client.d.BL().Cr();
      RenderSkeleton var4 = new RenderSkeleton(var3);
      Render.a(var4, (net.minecraft.client.model.f)var1);
      var4.caj = var1;
      var4.bXK = var2;
      return var4;
   }
}
