package net.minecraft.client.renderer.entity;

import hackclient.rise.Event_fr;
import hackclient.rise.KillAuraModule;
import hackclient.rise.RiseFontRenderer;
import net.minecraft.client.entity.a;
import net.minecraft.client.entity.c;
import net.minecraft.client.model.ad;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.layers.LayerArrow;
import net.minecraft.client.renderer.entity.layers.LayerBipedArmor;
import net.minecraft.client.renderer.entity.layers.LayerCape;
import net.minecraft.client.renderer.entity.layers.LayerCustomHead;
import net.minecraft.client.renderer.entity.layers.LayerDeadmau5Head;
import net.minecraft.client.renderer.entity.layers.LayerHeldItem;
import net.minecraft.entity.player.f;
import net.minecraft.item.ItemStack;
import net.minecraft.scoreboard.d;
import net.minecraft.scoreboard.g;
import net.minecraft.scoreboard.i;
import net.minecraft.util.ResourceLocation;

public class RenderPlayer extends RendererLivingEntity<a> {
   private final boolean bZv;

   public RenderPlayer(RenderManager var1) {
      this(var1, false);
   }

   public RenderPlayer(RenderManager var1, boolean var2) {
      super(var1, new ad(0.0F, var2), 0.5F);
      this.bZv = var2;
      this.a(new LayerBipedArmor(this));
      this.a(new LayerHeldItem(this));
      this.a(new LayerArrow(this));
      this.a(new LayerDeadmau5Head(this));
      this.a(new LayerCape(this));
      this.a(new LayerCustomHead(this.Ol().bBY));
   }

   public ad Ol() {
      return (ad)super.NW();
   }

   public void a(a var1, double var2, double var4, double var6, float var8, float var9) {
      if (!var1.Ef() || this.bXJ.bZb == var1) {
         double var10 = var4;
         if (var1.isSneaking() && !(var1 instanceof c)) {
            var10 = var4 - 0.125;
         }

         this.c(var1);
         super.a(var1, var2, var10, var6, var8, var9);
      }
   }

   private void c(a var1) {
      ad var2 = this.Ol();
      if (var1.DL()) {
         var2.al(false);
         var2.bBY.bFj = true;
         var2.bBZ.bFj = true;
      } else {
         ItemStack var3 = var1.cLn.adq();
         var2.al(true);
         var2.bBZ.bFj = var1.c(f.cMM);
         var2.bEC.bFj = var1.c(f.cMH);
         var2.bEA.bFj = var1.c(f.cMK);
         var2.bEB.bFj = var1.c(f.cML);
         var2.bEy.bFj = var1.c(f.cMI);
         var2.bEz.bFj = var1.c(f.cMJ);
         var2.bCf = 0;
         var2.bCh = false;
         var2.bCg = var1.isSneaking();
         if (var3 == null) {
            var2.ke = 0;
         } else {
            var2.ke = 1;
            boolean var4 = var1 instanceof c
               && hackclient.rise.a.a.g().c(KillAuraModule.class).isEnabled()
               && !hackclient.rise.a.a.g().c(KillAuraModule.class).lX.xq().getName().equals("None")
               && hackclient.rise.a.a.g().c(KillAuraModule.class).jF != null
               && hackclient.rise.a.a.g().c(KillAuraModule.class).eZ();
            if (var4 || var1.acs() > 0) {
               net.minecraft.item.a var5 = var3.aeU();
               if (var5 == net.minecraft.item.a.cXP) {
                  var2.ke = 3;
               } else if (var5 == net.minecraft.item.a.cXQ) {
                  var2.bCh = true;
               }
            }
         }

         if (var1 instanceof c) {
            Event_fr var6 = new Event_fr(var3, var2.ke);
            hackclient.rise.a.a.e().d(var6);
            var2.ke = var6.dB();
         }
      }
   }

   protected ResourceLocation d(a var1) {
      return var1.DP();
   }

   @Override
   public void Od() {
      GlStateManager.j(0.0F, 0.1875F, 0.0F);
   }

   protected void b(a var1, float var2) {
      float var3 = 0.9375F;
      GlStateManager.i(0.9375F, 0.9375F, 0.9375F);
   }

   protected void a(a var1, double var2, double var4, double var6, String var8, float var9, double var10) {
      if (var10 < 100.0) {
         i var12 = var1.acO();
         g var13 = var12.gY(2);
         if (var13 != null) {
            d var14 = var12.b(var1.yH(), var13);
            this.a(var1, var14.akY() + " " + var13.getDisplayName(), var2, var4, var6);
            this.NZ();
            var4 += (double)((float)RiseFontRenderer.aLi * 1.15F * var9);
         }
      }

      super.a(var1, var2, var4, var6, var8, var9, var10);
   }

   public void e(a var1) {
      float var2 = 1.0F;
      GlStateManager.k(1.0F, 1.0F, 1.0F);
      ad var3 = this.Ol();
      this.c(var1);
      var3.ko = 0.0F;
      var3.bCg = false;
      var3.a(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0625F, var1);
      var3.HN();
   }

   public void f(a var1) {
      float var2 = 1.0F;
      GlStateManager.k(1.0F, 1.0F, 1.0F);
      ad var3 = this.Ol();
      this.c(var1);
      var3.bCg = false;
      var3.ko = 0.0F;
      var3.a(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0625F, var1);
      var3.HO();
   }

   protected void b(a var1, double var2, double var4, double var6) {
      if (var1.UE() && var1.WS()) {
         super.a(var1, var2 + (double)var1.cLD, var4 + (double)var1.cLE, var6 + (double)var1.cLF);
      } else {
         super.a(var1, var2, var4, var6);
      }
   }

   protected void b(a var1, float var2, float var3, float var4) {
      if (var1.UE() && var1.WS()) {
         GlStateManager.d(var1.acD(), 0.0F, 1.0F, 0.0F);
         GlStateManager.d(this.G(var1), 0.0F, 0.0F, 1.0F);
         GlStateManager.d(270.0F, 0.0F, 1.0F, 0.0F);
      } else {
         super.b(var1, var2, var3, var4);
      }
   }
}
