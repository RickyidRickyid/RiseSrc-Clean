package net.optifine.entity.model;

import net.minecraft.client.renderer.entity.RenderCaveSpider;
import net.minecraft.client.renderer.entity.RenderManager;

public class p extends ay {
   public p() {
      super(net.minecraft.entity.monster.c.class, "cave_spider", 0.7F);
   }

   @Override
   public g a(net.minecraft.client.model.d var1, float var2) {
      RenderManager var3 = net.minecraft.client.d.BL().Cr();
      RenderCaveSpider var4 = new RenderCaveSpider(var3);
      var4.caj = var1;
      var4.bXK = var2;
      return var4;
   }
}
