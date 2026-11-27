package net.minecraft.client.renderer.tileentity;

import com.google.common.collect.Maps;
import hackclient.rise.RiseFontRenderer;
import java.util.Map;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.crash.a;
import net.minecraft.crash.i;
import net.minecraft.entity.Entity;
import net.minecraft.tileentity.ab;
import net.minecraft.tileentity.ae;
import net.minecraft.tileentity.ag;
import net.minecraft.tileentity.aj;
import net.minecraft.tileentity.d;
import net.minecraft.tileentity.h;
import net.minecraft.tileentity.j;
import net.minecraft.tileentity.m;
import net.minecraft.tileentity.u;
import net.minecraft.tileentity.v;
import net.minecraft.tileentity.w;
import net.minecraft.util.b;
import net.minecraft.util.cl;
import net.minecraft.world.World;
import net.optifine.aq;
import net.optifine.reflect.g;

public class TileEntityRendererDispatcher {
   public Map<Class, TileEntitySpecialRenderer> ces = Maps.newHashMap();
   public static TileEntityRendererDispatcher cet = new TileEntityRendererDispatcher();
   public RiseFontRenderer brT;
   public static double ceu;
   public static double cev;
   public static double cew;
   public TextureManager aLn;
   public World bes;
   public Entity jN;
   public float cex;
   public float cey;
   public double cez;
   public double ceA;
   public double ceB;
   public d ceC;
   private final Tessellator ceD = new Tessellator(2097152);
   private boolean ceE = false;

   private TileEntityRendererDispatcher() {
      this.ces.put(ag.class, new TileEntitySignRenderer());
      this.ces.put(ab.class, new TileEntityMobSpawnerRenderer());
      this.ces.put(ae.class, new TileEntityPistonRenderer());
      this.ces.put(m.class, new TileEntityChestRenderer());
      this.ces.put(w.class, new TileEntityEnderChestRenderer());
      this.ces.put(u.class, new TileEntityEnchantmentTableRenderer());
      this.ces.put(v.class, new TileEntityEndPortalRenderer());
      this.ces.put(j.class, new TileEntityBeaconRenderer());
      this.ces.put(aj.class, new TileEntitySkullRenderer());
      this.ces.put(h.class, new TileEntityBannerRenderer());

      for (TileEntitySpecialRenderer var2 : this.ces.values()) {
         var2.a(this);
      }
   }

   public <T extends d> TileEntitySpecialRenderer<T> h(Class<? extends d> var1) {
      TileEntitySpecialRenderer var2 = this.ces.get(var1);
      if (var2 == null && var1 != d.class) {
         var2 = this.h(var1.getSuperclass());
         this.ces.put(var1, var2);
      }

      return var2;
   }

   public <T extends d> TileEntitySpecialRenderer<T> b(d var1) {
      return var1 != null && !var1.aqD() ? this.h((Class<? extends d>)var1.getClass()) : null;
   }

   public void a(World var1, TextureManager var2, RiseFontRenderer var3, Entity var4, float var5) {
      if (this.bes != var1) {
         this.b(var1);
      }

      this.aLn = var2;
      this.jN = var4;
      this.brT = var3;
      this.cex = var4.cvh + (var4.pn - var4.cvh) * var5;
      this.cey = var4.cvj + (var4.po - var4.cvj) * var5;
      this.cez = var4.cvC + (var4.gW - var4.cvC) * (double)var5;
      this.ceA = var4.cvD + (var4.gX - var4.cvD) * (double)var5;
      this.ceB = var4.cvE + (var4.gY - var4.cvE) * (double)var5;
   }

   public void a(d var1, float var2) {
      if (var1.O(this.cez, this.ceA, this.ceB) < var1.aqB()) {
         RenderHelper.LS();
         b var3 = var1.AN();
         if (!this.bes.b(var3, false)) {
            return;
         }

         this.b(var1, (double)var3.xf() - ceu, (double)var3.xg() - cev, (double)var3.xj() - cew, var2, -1);
      }
   }

   public void b(d var1, float var2) {
      if (var1.O(this.cez, this.ceA, this.ceB) < var1.aqB()) {
         GlStateManager.Kk();
         GlStateManager.ul();
         b var3 = var1.AN();
         if (!this.bes.b(var3, false)) {
            return;
         }

         this.a(var1, (double)var3.xf() - ceu, (double)var3.xg() - cev, (double)var3.xj() - cew, var2, -1);
      }
   }

   public void a(d var1, float var2, int var3) {
      if (var1.O(this.cez, this.ceA, this.ceB) < var1.aqB()) {
         boolean var4 = true;
         if (g.esV.aEm()) {
            var4 = !this.ceE || !g.b(var1, g.esV);
         }

         if (var4) {
            RenderHelper.LS();
            int var5 = this.bes.b(var1.AN(), 0);
            int var6 = var5 % 65536;
            int var7 = var5 / 65536;
            OpenGlHelper.a(OpenGlHelper.bQh, (float)var6, (float)var7);
            GlStateManager.e(1.0F, 1.0F, 1.0F, 1.0F);
         }

         b var8 = var1.AN();
         if (!this.bes.b(var8, false)) {
            return;
         }

         if (aq.bd()) {
            aq.aBY();
         }

         this.b(var1, (double)var8.xf() - ceu, (double)var8.xg() - cev, (double)var8.xj() - cew, var2, var3);
         if (aq.bd()) {
            if (aq.aBZ()) {
               aq.aCa();
               this.b(var1, (double)var8.xf() - ceu, (double)var8.xg() - cev, (double)var8.xj() - cew, var2, var3);
               aq.aCb();
            }

            aq.aCc();
         }
      }
   }

   public void a(d var1, double var2, double var4, double var6, float var8) {
      this.b(var1, var2, var4, var6, var8, -1);
   }

   public void b(d var1, double var2, double var4, double var6, float var8, int var9) {
      TileEntitySpecialRenderer var10 = this.b(var1);
      if (var10 != null) {
         try {
            this.ceC = var1;
            var10.b(var1, var2, var4, var6, var8, var9);
            this.ceC = null;
         } catch (Throwable var14) {
            a var12 = a.a(var14, "Rendering Block Entity");
            i var13 = var12.eb("Block Entity Details");
            var1.b(var13);
            throw new cl(var12);
         }
      }
   }

   public void a(d var1, double var2, double var4, double var6, float var8, int var9) {
      TileEntitySpecialRenderer var10 = this.b(var1);
      if (var10 != null) {
         try {
            this.ceC = var1;
            var10.a(var1, var2, var4, var6, var8, var9);
            this.ceC = null;
         } catch (Throwable var14) {
            a var12 = a.a(var14, "Rendering Block Entity");
            i var13 = var12.eb("Block Entity Details");
            var1.b(var13);
            throw new cl(var12);
         }
      }
   }

   public void b(World var1) {
      this.bes = var1;
   }

   public RiseFontRenderer Fm() {
      return this.brT;
   }

   public void Pr() {
      this.ceD.LV().a(7, DefaultVertexFormats.ceT);
      this.ceE = true;
   }

   public void dN(int var1) {
      this.aLn.a(TextureMap.cdc);
      RenderHelper.LR();
      GlStateManager.R(770, 771);
      GlStateManager.uk();
      GlStateManager.Ku();
      if (net.minecraft.client.d.BJ()) {
         GlStateManager.cP(7425);
      } else {
         GlStateManager.cP(7424);
      }

      if (var1 > 0) {
         this.ceD.LV().l((float)ceu, (float)cev, (float)cew);
      }

      this.ceD.qu();
      RenderHelper.LS();
      this.ceE = false;
   }
}
