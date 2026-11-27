package net.minecraft.client.renderer.entity;

import net.minecraft.client.model.av;
import net.minecraft.client.renderer.entity.layers.LayerHeldItem;
import net.minecraft.entity.monster.ab;
import net.minecraft.util.ResourceLocation;

public class RenderPigZombie extends RenderBiped<ab> {
   private static final ResourceLocation bZu = new ResourceLocation("textures/entity/zombie_pigman.png");

   public RenderPigZombie(RenderManager var1) {
      super(var1, new av(), 0.5F, 1.0F);
      this.a(new LayerHeldItem(this));
      this.a(new RenderPigZombie$1(this, this));
   }

   protected ResourceLocation a(ab var1) {
      return bZu;
   }
}
