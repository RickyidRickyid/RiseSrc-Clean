package net.minecraft.client.renderer.entity;

import java.util.Random;
import net.minecraft.block.material.Material;
import net.minecraft.client.model.r;
import net.minecraft.client.renderer.entity.layers.LayerEndermanEyes;
import net.minecraft.client.renderer.entity.layers.LayerHeldBlock;
import net.minecraft.entity.monster.e;
import net.minecraft.util.ResourceLocation;

public class RenderEnderman extends RenderLiving<e> {
   private static final ResourceLocation bYe = new ResourceLocation("textures/entity/enderman/enderman.png");
   private final r bYf;
   private final Random bYg = new Random();

   public RenderEnderman(RenderManager var1) {
      super(var1, new r(0.0F), 0.5F);
      this.bYf = (r)super.caj;
      this.a(new LayerEndermanEyes(this));
      this.a(new LayerHeldBlock(this));
   }

   public void a(e var1, double var2, double var4, double var6, float var8, float var9) {
      this.bYf.bDk = var1.ZT().dg().xO() != Material.bhM;
      this.bYf.bDl = var1.ZU();
      if (var1.ZU()) {
         double var10 = 0.02;
         var2 += this.bYg.nextGaussian() * 0.02;
         var6 += this.bYg.nextGaussian() * 0.02;
      }

      super.a(var1, var2, var4, var6, var8, var9);
   }

   protected ResourceLocation a(e var1) {
      return bYe;
   }
}
