package net.minecraft.client.renderer.entity;

import net.minecraft.client.model.ar;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.layers.LayerCustomHead;
import net.minecraft.entity.passive.z;
import net.minecraft.util.ResourceLocation;

public class RenderVillager extends RenderLiving<z> {
   private static final ResourceLocation bZO = new ResourceLocation("textures/entity/villager/villager.png");
   private static final ResourceLocation bZP = new ResourceLocation("textures/entity/villager/farmer.png");
   private static final ResourceLocation bZQ = new ResourceLocation("textures/entity/villager/librarian.png");
   private static final ResourceLocation bZR = new ResourceLocation("textures/entity/villager/priest.png");
   private static final ResourceLocation bZS = new ResourceLocation("textures/entity/villager/smith.png");
   private static final ResourceLocation bZT = new ResourceLocation("textures/entity/villager/butcher.png");

   public RenderVillager(RenderManager var1) {
      super(var1, new ar(0.0F), 0.5F);
      this.a(new LayerCustomHead(this.Oo().bGe));
   }

   public ar Oo() {
      return (ar)super.NW();
   }

   protected ResourceLocation a(z var1) {
      switch (var1.acc()) {
         case 0:
            return bZP;
         case 1:
            return bZQ;
         case 2:
            return bZR;
         case 3:
            return bZS;
         case 4:
            return bZT;
         default:
            return bZO;
      }
   }

   protected void a(z var1, float var2) {
      float var3 = 0.9375F;
      if (var1.Vj() < 0) {
         var3 = (float)((double)var3 * 0.5);
         this.bXK = 0.25F;
      } else {
         this.bXK = 0.5F;
      }

      GlStateManager.i(var3, var3, var3);
   }
}
