package net.optifine.entity.model;

import net.minecraft.client.renderer.entity.RenderEnderman;
import net.minecraft.client.renderer.entity.RenderManager;

public class y extends l {
   public y() {
      super(net.minecraft.entity.monster.e.class, "enderman", 0.5F);
   }

   @Override
   public net.minecraft.client.model.d aCZ() {
      return new net.minecraft.client.model.r(0.0F);
   }

   @Override
   public g a(net.minecraft.client.model.d var1, float var2) {
      RenderManager var3 = net.minecraft.client.d.BL().Cr();
      RenderEnderman var4 = new RenderEnderman(var3);
      var4.caj = var1;
      var4.bXK = var2;
      return var4;
   }
}
