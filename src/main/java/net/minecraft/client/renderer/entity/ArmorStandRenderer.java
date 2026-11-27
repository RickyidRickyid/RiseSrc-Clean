package net.minecraft.client.renderer.entity;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.layers.LayerCustomHead;
import net.minecraft.client.renderer.entity.layers.LayerHeldItem;
import net.minecraft.entity.item.a;
import net.minecraft.util.ResourceLocation;

public class ArmorStandRenderer extends RendererLivingEntity<a> {
   public static final ResourceLocation bXH = new ResourceLocation("textures/entity/armorstand/wood.png");

   public ArmorStandRenderer(RenderManager var1) {
      super(var1, new net.minecraft.client.model.a(), 0.0F);
      ArmorStandRenderer$1 var2 = new ArmorStandRenderer$1(this, this);
      this.a(var2);
      this.a(new LayerHeldItem(this));
      this.a(new LayerCustomHead(this.NV().bBY));
   }

   protected ResourceLocation a(a var1) {
      return bXH;
   }

   public net.minecraft.client.model.a NV() {
      return (net.minecraft.client.model.a)super.NW();
   }

   protected void a(a var1, float var2, float var3, float var4) {
      GlStateManager.d(180.0F - var3, 0.0F, 1.0F, 0.0F);
   }

   protected boolean b(a var1) {
      return var1.Va();
   }
}
