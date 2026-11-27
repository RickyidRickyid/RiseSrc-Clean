package net.optifine.entity.model;

import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.entity.RenderPigZombie;

public class ao extends l {
   public ao() {
      super(net.minecraft.entity.monster.ab.class, "zombie_pigman", 0.5F);
   }

   @Override
   public net.minecraft.client.model.d aCZ() {
      return new net.minecraft.client.model.av();
   }

   @Override
   public g a(net.minecraft.client.model.d var1, float var2) {
      RenderManager var3 = net.minecraft.client.d.BL().Cr();
      RenderPigZombie var4 = new RenderPigZombie(var3);
      Render.a(var4, (net.minecraft.client.model.f)var1);
      var4.caj = var1;
      var4.bXK = var2;
      return var4;
   }
}
