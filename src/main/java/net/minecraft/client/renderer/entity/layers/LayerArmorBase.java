package net.minecraft.client.renderer.entity.layers;

import com.google.common.collect.Maps;
import java.util.Map;
import net.minecraft.client.model.d;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RendererLivingEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import net.minecraft.item.y;
import net.minecraft.src.a;
import net.minecraft.util.ResourceLocation;
import net.optifine.ae;
import net.optifine.reflect.g;
import net.optifine.reflect.l;
import net.optifine.shaders.ah;
import net.optifine.shaders.aj;

public abstract class LayerArmorBase<T extends d> implements LayerRenderer<EntityLivingBase> {
   protected static final ResourceLocation caC = new ResourceLocation("textures/misc/enchanted_item_glint.png");
   protected T caD;
   protected T caE;
   private final RendererLivingEntity<?> caF;
   private final float caG = 1.0F;
   private final float caH = 1.0F;
   private final float caI = 1.0F;
   private final float caJ = 1.0F;
   private boolean caK;
   private static final Map<String, ResourceLocation> caL = Maps.newHashMap();

   public LayerArmorBase(RendererLivingEntity<?> var1) {
      this.caF = var1;
      this.NX();
   }

   @Override
   public void d(EntityLivingBase var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      this.a(var1, var2, var3, var4, var5, var6, var7, var8, 4);
      this.a(var1, var2, var3, var4, var5, var6, var7, var8, 3);
      this.a(var1, var2, var3, var4, var5, var6, var7, var8, 2);
      this.a(var1, var2, var3, var4, var5, var6, var7, var8, 1);
   }

   @Override
   public boolean Ot() {
      return false;
   }

   private void a(EntityLivingBase var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, int var9) {
      ItemStack var10 = this.a(var1, var9);
      if (var10 != null && var10.bP() instanceof y) {
         y var11 = (y)var10.bP();
         d var12 = this.dA(var9);
         var12.a(this.caF.NW());
         var12.a(var1, var2, var3, var4);
         if (g.esj.aEm()) {
            var12 = this.a(var1, var10, var9, (T)var12);
         }

         this.a((T)var12, var9);
         boolean var13 = this.dB(var9);
         if (!a.apF() || !ae.a(var10, var13 ? 2 : 1, null)) {
            if (g.esq.aEm()) {
               this.caF.a(this.a(var1, var10, var13 ? 2 : 1, null));
            } else {
               this.caF.a(this.a(var11, var13));
            }
         }

         if (g.esq.aEm()) {
            if (l.a(var11, var10)) {
               int var18 = var11.az(var10);
               float var19 = (float)(var18 >> 16 & 0xFF) / 255.0F;
               float var20 = (float)(var18 >> 8 & 0xFF) / 255.0F;
               float var21 = (float)(var18 & 0xFF) / 255.0F;
               GlStateManager.e(1.0F * var19, 1.0F * var20, 1.0F * var21, 1.0F);
               var12.a(var1, var2, var3, var5, var6, var7, var8);
               if (!a.apF() || !ae.a(var10, var13 ? 2 : 1, "overlay")) {
                  this.caF.a(this.a(var1, var10, var13 ? 2 : 1, "overlay"));
               }
            }

            GlStateManager.e(1.0F, 1.0F, 1.0F, 1.0F);
            var12.a(var1, var2, var3, var5, var6, var7, var8);
            if (!this.caK && var10.afa() && (!a.apF() || !ae.a(var1, var10, var12, var2, var3, var4, var5, var6, var7, var8))) {
               this.a(var1, (T)var12, var2, var3, var4, var5, var6, var7, var8);
            }

            return;
         }

         switch (var11.aez()) {
            case cZb:
               int var14 = var11.az(var10);
               float var15 = (float)(var14 >> 16 & 0xFF) / 255.0F;
               float var16 = (float)(var14 >> 8 & 0xFF) / 255.0F;
               float var17 = (float)(var14 & 0xFF) / 255.0F;
               GlStateManager.e(1.0F * var15, 1.0F * var16, 1.0F * var17, 1.0F);
               var12.a(var1, var2, var3, var5, var6, var7, var8);
               if (!a.apF() || !ae.a(var10, var13 ? 2 : 1, "overlay")) {
                  this.caF.a(this.a(var11, var13, "overlay"));
               }
            case cZc:
            case cZd:
            case cZe:
            case cZf:
               GlStateManager.e(1.0F, 1.0F, 1.0F, 1.0F);
               var12.a(var1, var2, var3, var5, var6, var7, var8);
         }

         if (!RendererLivingEntity.caA && !this.caK && var10.afd() && (!a.apF() || !ae.a(var1, var10, var12, var2, var3, var4, var5, var6, var7, var8))) {
            this.a(var1, (T)var12, var2, var3, var4, var5, var6, var7, var8);
         }
      }
   }

   public ItemStack a(EntityLivingBase var1, int var2) {
      return var1.eH(var2 - 1);
   }

   public T dA(int var1) {
      return this.dB(var1) ? this.caD : this.caE;
   }

   private boolean dB(int var1) {
      return var1 == 2;
   }

   private void a(EntityLivingBase var1, T var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9) {
      if (!a.aps() || !ah.eBu) {
         float var10 = (float)var1.aUE + var5;
         this.caF.a(caC);
         if (a.aps()) {
            aj.aHU();
         }

         GlStateManager.uk();
         GlStateManager.cJ(514);
         GlStateManager.ao(false);
         float var11 = 0.5F;
         GlStateManager.e(0.5F, 0.5F, 0.5F, 1.0F);

         for (int var12 = 0; var12 < 2; var12++) {
            GlStateManager.Km();
            GlStateManager.R(768, 1);
            float var13 = 0.76F;
            GlStateManager.e(0.38F, 0.19F, 0.608F, 1.0F);
            GlStateManager.cR(5890);
            GlStateManager.KG();
            float var14 = 0.33333334F;
            GlStateManager.i(0.33333334F, 0.33333334F, 0.33333334F);
            GlStateManager.d(30.0F - (float)var12 * 60.0F, 0.0F, 0.0F, 1.0F);
            GlStateManager.j(0.0F, var10 * (0.001F + (float)var12 * 0.003F) * 20.0F, 0.0F);
            GlStateManager.cR(5888);
            var2.a(var1, var3, var4, var6, var7, var8, var9);
         }

         GlStateManager.cR(5890);
         GlStateManager.KG();
         GlStateManager.cR(5888);
         GlStateManager.Kl();
         GlStateManager.ao(true);
         GlStateManager.cJ(515);
         GlStateManager.ul();
         if (a.aps()) {
            aj.aHV();
         }
      }
   }

   private ResourceLocation a(y var1, boolean var2) {
      return this.a(var1, var2, null);
   }

   private ResourceLocation a(y var1, boolean var2, String var3) {
      String var4 = String.format("textures/models/armor/%s_layer_%d%s.png", var1.aez().getName(), var2 ? 2 : 1, var3 == null ? "" : String.format("_%s", var3));
      ResourceLocation var5 = caL.get(var4);
      if (var5 == null) {
         var5 = new ResourceLocation(var4);
         caL.put(var4, var5);
      }

      return var5;
   }

   protected abstract void NX();

   protected abstract void a(T var1, int var2);

   protected T a(EntityLivingBase var1, ItemStack var2, int var3, T var4) {
      return (T)var4;
   }

   public ResourceLocation a(Entity var1, ItemStack var2, int var3, String var4) {
      y var5 = (y)var2.bP();
      String var6 = var5.aez().getName();
      String var7 = "minecraft";
      int var8 = var6.indexOf(58);
      if (var8 != -1) {
         var7 = var6.substring(0, var8);
         var6 = var6.substring(var8 + 1);
      }

      String var9 = String.format(
         "%s:textures/models/armor/%s_layer_%d%s.png", var7, var6, this.dB(var3) ? 2 : 1, var4 == null ? "" : String.format("_%s", var4)
      );
      var9 = g.f(g.esq, var1, var2, var9, var3, var4);
      ResourceLocation var10 = caL.get(var9);
      if (var10 == null) {
         var10 = new ResourceLocation(var9);
         caL.put(var9, var10);
      }

      return var10;
   }
}
