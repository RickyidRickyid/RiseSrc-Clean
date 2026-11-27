package net.optifine.player;

import java.awt.Dimension;
import java.awt.image.BufferedImage;
import net.minecraft.client.model.ag;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.util.ResourceLocation;

public class h {
   private Dimension epu = null;
   private boolean epv = false;
   private j[] epw = new j[0];
   private ResourceLocation bFy = null;
   private BufferedImage epx = null;
   private DynamicTexture epy = null;
   private final ResourceLocation epz = new ResourceLocation("textures/blocks/wool_colored_red.png");
   public static final int epA = 0;
   public static final int epB = 1;
   public static final int epC = 2;
   public static final int epD = 3;
   public static final int epE = 4;
   public static final int epF = 5;
   public static final int epG = 6;

   public h(Dimension var1, boolean var2, j[] var3) {
      this.epu = var1;
      this.epv = var2;
      this.epw = var3;
   }

   public void b(net.minecraft.client.model.f var1, net.minecraft.client.entity.a var2, float var3, float var4) {
      TextureManager var5 = net.minecraft.src.a.Cc();
      if (this.epv) {
         var5.a(var2.DP());
      } else if (this.bFy != null) {
         if (this.epy == null && this.epx != null) {
            this.epy = new DynamicTexture(this.epx);
            net.minecraft.client.d.BL().Cc().a(this.bFy, this.epy);
         }

         var5.a(this.bFy);
      } else {
         var5.a(this.epz);
      }

      for (int var6 = 0; var6 < this.epw.length; var6++) {
         j var7 = this.epw[var6];
         GlStateManager.KH();
         if (var2.isSneaking()) {
            GlStateManager.j(0.0F, 0.2F, 0.0F);
         }

         var7.a(var1, var3);
         GlStateManager.KI();
      }
   }

   public static ag b(net.minecraft.client.model.f var0, int var1) {
      switch (var1) {
         case 0:
            return var0.bCa;
         case 1:
            return var0.bBY;
         case 2:
            return var0.bCc;
         case 3:
            return var0.bCb;
         case 4:
            return var0.bCe;
         case 5:
            return var0.bCd;
         default:
            return null;
      }
   }

   public BufferedImage aEg() {
      return this.epx;
   }

   public void g(BufferedImage var1) {
      this.epx = var1;
   }

   public DynamicTexture aEh() {
      return this.epy;
   }

   public ResourceLocation HS() {
      return this.bFy;
   }

   public void g(ResourceLocation var1) {
      this.bFy = var1;
   }

   public boolean aEi() {
      return this.epv;
   }
}
