package net.minecraft.client.renderer.entity;

import com.google.common.collect.Lists;
import java.util.List;
import net.minecraft.client.model.av;
import net.minecraft.client.model.aw;
import net.minecraft.client.model.f;
import net.minecraft.client.renderer.entity.layers.LayerCustomHead;
import net.minecraft.client.renderer.entity.layers.LayerHeldItem;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;
import net.minecraft.client.renderer.entity.layers.LayerVillagerArmor;
import net.minecraft.entity.monster.au;
import net.minecraft.util.ResourceLocation;

public class RenderZombie extends RenderBiped<au> {
   private static final ResourceLocation cab = new ResourceLocation("textures/entity/zombie/zombie.png");
   private static final ResourceLocation cac = new ResourceLocation("textures/entity/zombie/zombie_villager.png");
   private final f cad;
   private final aw cae;
   private final List<LayerRenderer<au>> caf;
   private final List<LayerRenderer<au>> cag;

   public RenderZombie(RenderManager var1) {
      super(var1, new av(), 0.5F, 1.0F);
      LayerRenderer var2 = this.cam.get(0);
      this.cad = this.bXR;
      this.cae = new aw();
      this.a(new LayerHeldItem(this));
      RenderZombie$1 var3 = new RenderZombie$1(this, this);
      this.a(var3);
      this.cag = Lists.newArrayList(this.cam);
      if (var2 instanceof LayerCustomHead) {
         this.b(var2);
         this.a(new LayerCustomHead(this.cae.bBY));
      }

      this.b(var3);
      this.a(new LayerVillagerArmor(this));
      this.caf = Lists.newArrayList(this.cam);
   }

   public void a(au var1, double var2, double var4, double var6, float var8, float var9) {
      this.b(var1);
      super.a(var1, var2, var4, var6, var8, var9);
   }

   protected ResourceLocation a(au var1) {
      return var1.aaA() ? cac : cab;
   }

   private void b(au var1) {
      if (var1.aaA()) {
         this.caj = this.cae;
         this.cam = this.caf;
      } else {
         this.caj = this.cad;
         this.cam = this.cag;
      }

      this.bXR = (f)this.caj;
   }

   protected void a(au var1, float var2, float var3, float var4) {
      if (var1.aaB()) {
         var3 += (float)(Math.cos((double)var1.aUE * 3.25) * Math.PI * 0.25);
      }

      super.b(var1, var2, var3, var4);
   }
}
