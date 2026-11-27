package net.minecraft.client.renderer.entity;

import com.google.common.collect.Maps;
import java.util.Map;
import net.minecraft.client.d;
import net.minecraft.client.model.u;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.texture.LayeredTexture;
import net.minecraft.entity.passive.f;
import net.minecraft.util.ResourceLocation;

public class RenderHorse extends RenderLiving<f> {
   private static final Map<String, ResourceLocation> bYy = Maps.newHashMap();
   private static final ResourceLocation bYz = new ResourceLocation("textures/entity/horse/horse_white.png");
   private static final ResourceLocation bYA = new ResourceLocation("textures/entity/horse/mule.png");
   private static final ResourceLocation bYB = new ResourceLocation("textures/entity/horse/donkey.png");
   private static final ResourceLocation bYC = new ResourceLocation("textures/entity/horse/horse_zombie.png");
   private static final ResourceLocation bYD = new ResourceLocation("textures/entity/horse/horse_skeleton.png");

   public RenderHorse(RenderManager var1, u var2, float var3) {
      super(var1, var2, var3);
   }

   protected void a(f var1, float var2) {
      float var3 = 1.0F;
      int var4 = var1.aaJ();
      if (var4 == 1) {
         var3 *= 0.87F;
      } else if (var4 == 2) {
         var3 *= 0.92F;
      }

      GlStateManager.i(var3, var3, var3);
      super.c(var1, var2);
   }

   protected ResourceLocation a(f var1) {
      if (!var1.abh()) {
         switch (var1.aaJ()) {
            case 0:
            default:
               return bYz;
            case 1:
               return bYB;
            case 2:
               return bYA;
            case 3:
               return bYC;
            case 4:
               return bYD;
         }
      } else {
         return this.b(var1);
      }
   }

   private ResourceLocation b(f var1) {
      String var2 = var1.abl();
      if (!var1.abj()) {
         return null;
      } else {
         ResourceLocation var3 = bYy.get(var2);
         if (var3 == null) {
            var3 = new ResourceLocation(var2);
            d.BL().Cc().a(var3, new LayeredTexture(var1.abm()));
            bYy.put(var2, var3);
         }

         return var3;
      }
   }
}
