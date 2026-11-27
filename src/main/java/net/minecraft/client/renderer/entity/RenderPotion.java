package net.minecraft.client.renderer.entity;

import net.minecraft.entity.projectile.f;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;

public class RenderPotion extends RenderSnowball<f> {
   public RenderPotion(RenderManager var1, RenderItem var2) {
      super(var1, Items.cUT, var2);
   }

   public ItemStack a(f var1) {
      return new ItemStack(this.bZK, 1, var1.adC());
   }
}
