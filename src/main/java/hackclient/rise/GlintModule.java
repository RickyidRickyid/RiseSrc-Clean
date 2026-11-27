package hackclient.rise;

import java.awt.Color;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderItem;
import net.minecraft.client.renderer.entity.RendererLivingEntity;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.resources.model.IBakedModel;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ac;
import net.optifine.ae;
import net.optifine.shaders.ah;
import net.optifine.shaders.aj;

@gm(
   aliases = {"module.render.glint.name"},
   description = "module.render.glint.description",
   category = Category.RENDER
)
public final class GlintModule extends gj {
   private final BooleanValue aqT = new BooleanValue("Glint Weapons", this, true);
   private final BoundsNumberValue aqU = new BoundsNumberValue("Hue", this, 0, 360, 0, 360, 1);
   private final NumberValue aqV = new NumberValue("Layers", this, 4, 1, 8, 1);
   @EventLink
   public final dk<Event_fn> aqW = var1 -> {
      ItemStack var2 = var1.bO();
      Item var3 = var2.bP();
      if (this.aqT.xq() && (var3 instanceof net.minecraft.item.cp || var3 instanceof ac)) {
         var1.m(true);
      }

      var1.cF();
      if (var1.dv() && var1.dw()) {
         this.b(var1.dx());
      }
   };
   @EventLink
   public final dk<Event_fu> aqX = var0 -> {
   };

   public void b(IBakedModel var1) {
      if (!RendererLivingEntity.caA) {
         if ((!net.minecraft.src.a.apF() || ae.aBB()) && (!net.minecraft.src.a.aps() || !ah.eBu)) {
            GlStateManager.ao(false);
            GlStateManager.cJ(514);
            GlStateManager.Km();
            GlStateManager.R(768, 1);
            aHu.Cs().bYI.a(RenderItem.bYF);
            if (net.minecraft.src.a.aps() && !aHu.Cs().bYJ) {
               aj.aHU();
            }

            GlStateManager.cR(5890);
            GlStateManager.KH();
            GlStateManager.i(8.0F, 8.0F, 8.0F);
            float var2 = (float)(net.minecraft.client.d.BV() % 3000L) / 3000.0F / 8.0F;
            GlStateManager.j(var2, 0.0F, 0.0F);

            for (int var3 = 1; var3 <= this.aqV.xq().intValue(); var3++) {
               GlStateManager.d(-50.0F, 0.0F, 0.0F, 1.0F);
               aHu.Cs()
                  .a(
                     var1,
                     new Color(
                           Color.HSBtoRGB(
                              (
                                    (float)this.aqU.xq().intValue()
                                       + (float)Math.abs(this.aqU.xC().intValue() - this.aqU.xq().intValue()) * ((float)var3 / this.aqV.xq().floatValue())
                                 )
                                 / 255.0F,
                              1.0F,
                              1.0F
                           )
                        )
                        .hashCode()
                  );
            }

            GlStateManager.KI();
            GlStateManager.cR(5888);
            GlStateManager.R(770, 771);
            GlStateManager.Kl();
            GlStateManager.cJ(515);
            GlStateManager.ao(true);
            aHu.Cs().bYI.a(TextureMap.cdc);
            if (net.minecraft.src.a.aps() && !aHu.Cs().bYJ) {
               aj.aHV();
            }
         }
      }
   }
}
