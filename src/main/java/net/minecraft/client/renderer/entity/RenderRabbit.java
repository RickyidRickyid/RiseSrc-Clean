package net.minecraft.client.renderer.entity;

import net.minecraft.client.model.d;
import net.minecraft.entity.passive.l;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.an;

public class RenderRabbit extends RenderLiving<l> {
   private static final ResourceLocation bZw = new ResourceLocation("textures/entity/rabbit/brown.png");
   private static final ResourceLocation bZx = new ResourceLocation("textures/entity/rabbit/white.png");
   private static final ResourceLocation bZy = new ResourceLocation("textures/entity/rabbit/black.png");
   private static final ResourceLocation bZz = new ResourceLocation("textures/entity/rabbit/gold.png");
   private static final ResourceLocation bZA = new ResourceLocation("textures/entity/rabbit/salt.png");
   private static final ResourceLocation bZB = new ResourceLocation("textures/entity/rabbit/white_splotched.png");
   private static final ResourceLocation bZC = new ResourceLocation("textures/entity/rabbit/toast.png");
   private static final ResourceLocation bZD = new ResourceLocation("textures/entity/rabbit/caerbannog.png");

   public RenderRabbit(RenderManager var1, d var2, float var3) {
      super(var1, var2, var3);
   }

   protected ResourceLocation a(l var1) {
      String var2 = an.gg(var1.yH());
      if (var2 != null && var2.equals("Toast")) {
         return bZC;
      } else {
         switch (var1.abK()) {
            case 0:
            default:
               return bZw;
            case 1:
               return bZx;
            case 2:
               return bZy;
            case 3:
               return bZB;
            case 4:
               return bZz;
            case 5:
               return bZA;
            case 99:
               return bZD;
         }
      }
   }
}
