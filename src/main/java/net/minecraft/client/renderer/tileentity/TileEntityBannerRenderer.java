package net.minecraft.client.renderer.tileentity;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.minecraft.client.d;
import net.minecraft.client.model.c;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.texture.LayeredColorMaskTexture;
import net.minecraft.init.Blocks;
import net.minecraft.tileentity.h;
import net.minecraft.tileentity.i;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.b;
import net.minecraft.util.bt;

public class TileEntityBannerRenderer extends TileEntitySpecialRenderer<h> {
   private static final Map<String, TileEntityBannerRenderer$TimedBannerTexture> cdP = Maps.newHashMap();
   private static final ResourceLocation cdQ = new ResourceLocation("textures/entity/banner_base.png");
   private final c cdR = new c();

   public void a(h var1, double var2, double var4, double var6, float var8, int var9) {
      boolean var10 = var1.df() != null;
      boolean var11 = !var10 || var1.ahX() == Blocks.cSc;
      int var12 = var10 ? var1.zS() : 0;
      long var13 = var10 ? var1.df().getTotalWorldTime() : 0L;
      GlStateManager.KH();
      float var15 = 0.6666667F;
      if (var11) {
         GlStateManager.j((float)var2 + 0.5F, (float)var4 + 0.5F, (float)var6 + 0.5F);
         float var16 = (float)(var12 * 360) / 16.0F;
         GlStateManager.d(-var16, 0.0F, 1.0F, 0.0F);
         this.cdR.bBK.bFj = true;
      } else {
         float var19 = 0.0F;
         if (var12 == 2) {
            var19 = 180.0F;
         }

         if (var12 == 4) {
            var19 = 90.0F;
         }

         if (var12 == 5) {
            var19 = -90.0F;
         }

         GlStateManager.j((float)var2 + 0.5F, (float)var4 - 0.16666667F, (float)var6 + 0.5F);
         GlStateManager.d(-var19, 0.0F, 1.0F, 0.0F);
         GlStateManager.j(0.0F, -0.3125F, -0.4375F);
         this.cdR.bBK.bFj = false;
      }

      b var20 = var1.AN();
      float var17 = (float)(var20.xf() * 7 + var20.xg() * 9 + var20.xj() * 13) + (float)var13 + var8;
      this.cdR.bBJ.bFd = (-0.0125F + 0.01F * bt.bB(var17 * (float) Math.PI * 0.02F)) * (float) Math.PI;
      GlStateManager.KE();
      ResourceLocation var18 = this.a(var1);
      if (var18 != null) {
         this.a(var18);
         GlStateManager.KH();
         GlStateManager.i(0.6666667F, -0.6666667F, -0.6666667F);
         this.cdR.HK();
         GlStateManager.KI();
      }

      GlStateManager.e(1.0F, 1.0F, 1.0F, 1.0F);
      GlStateManager.KI();
   }

   public void b(h var1, double var2, double var4, double var6, float var8, int var9) {
   }

   private ResourceLocation a(h var1) {
      String var2 = var1.aqM();
      if (var2.isEmpty()) {
         return null;
      } else {
         TileEntityBannerRenderer$TimedBannerTexture var3 = cdP.get(var2);
         if (var3 == null) {
            if (cdP.size() >= 256) {
               long var4 = System.currentTimeMillis();
               Iterator var6 = cdP.keySet().iterator();

               while (var6.hasNext()) {
                  String var7 = (String)var6.next();
                  TileEntityBannerRenderer$TimedBannerTexture var8 = cdP.get(var7);
                  if (var4 - var8.bjD > 60000L) {
                     d.BL().Cc().l(var8.cdS);
                     var6.remove();
                  }
               }

               if (cdP.size() >= 256) {
                  return null;
               }
            }

            List var9 = var1.aqJ();
            List var5 = var1.aqL();
            ArrayList var10 = Lists.newArrayList();

            for (i var12 : var9) {
               var10.add("textures/entity/banner/" + var12.aqO() + ".png");
            }

            var3 = new TileEntityBannerRenderer$TimedBannerTexture();
            var3.cdS = new ResourceLocation(var2);
            d.BL().Cc().a(var3.cdS, new LayeredColorMaskTexture(cdQ, var10, var5));
            cdP.put(var2, var3);
         }

         var3.bjD = System.currentTimeMillis();
         return var3.cdS;
      }
   }
}
