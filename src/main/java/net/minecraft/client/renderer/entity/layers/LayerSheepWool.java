package net.minecraft.client.renderer.entity.layers;

import net.minecraft.client.model.ah;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderSheep;
import net.minecraft.entity.passive.u;
import net.minecraft.item.b;
import net.minecraft.src.a;
import net.minecraft.util.ResourceLocation;
import net.optifine.s;

public class LayerSheepWool implements LayerRenderer<u> {
   private static final ResourceLocation cbo = new ResourceLocation("textures/entity/sheep/sheep_fur.png");
   private final RenderSheep cbp;
   public ah cbq = new ah();

   public LayerSheepWool(RenderSheep var1) {
      this.cbp = var1;
   }

   public void a(u var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      if (!var1.abV() && !var1.isInvisible()) {
         this.cbp.a(cbo);
         if (var1.yI() && "jeb_".equals(var1.UZ())) {
            byte var17 = 25;
            int var10 = var1.aUE / 25 + var1.getEntityId();
            int var11 = b.values().length;
            int var12 = var10 % var11;
            int var13 = (var10 + 1) % var11;
            float var14 = ((float)(var1.aUE % 25) + var4) / 25.0F;
            float[] var15 = u.a(b.fS(var12));
            float[] var16 = u.a(b.fS(var13));
            if (a.api()) {
               var15 = s.b(b.fS(var12), var15);
               var16 = s.b(b.fS(var13), var16);
            }

            GlStateManager.k(
               var15[0] * (1.0F - var14) + var16[0] * var14, var15[1] * (1.0F - var14) + var16[1] * var14, var15[2] * (1.0F - var14) + var16[2] * var14
            );
         } else {
            float[] var9 = u.a(var1.abU());
            if (a.api()) {
               var9 = s.b(var1.abU(), var9);
            }

            GlStateManager.k(var9[0], var9[1], var9[2]);
         }

         this.cbq.a(this.cbp.NW());
         this.cbq.a(var1, var2, var3, var4);
         this.cbq.a(var1, var2, var3, var5, var6, var7, var8);
      }
   }

   @Override
   public boolean Ot() {
      return true;
   }
}
