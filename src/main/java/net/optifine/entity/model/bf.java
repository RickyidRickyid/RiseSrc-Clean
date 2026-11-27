package net.optifine.entity.model;

import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.entity.RenderZombie;

public class bf extends l {
   public bf() {
      super(net.minecraft.entity.monster.au.class, "zombie", 0.5F);
   }

   @Override
   public net.minecraft.client.model.d aCZ() {
      return new net.minecraft.client.model.av();
   }

   @Override
   public g a(net.minecraft.client.model.d var1, float var2) {
      RenderManager var3 = net.minecraft.client.d.BL().Cr();
      RenderZombie var4 = new RenderZombie(var3);
      Render.a(var4, (net.minecraft.client.model.f)var1);
      var4.caj = var1;
      var4.bXK = var2;
      return var4;
   }
}
