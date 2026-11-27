package net.optifine.entity.model.anim;

import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.entity.RendererLivingEntity;
import net.minecraft.entity.EntityLivingBase;
import net.optifine.expr.m;

public enum h implements m {
   ekj("is_alive"),
   ekk("is_burning"),
   ekl("is_child"),
   ekm("is_glowing"),
   ekn("is_hurt"),
   eko("is_in_lava"),
   ekp("is_in_water"),
   ekq("is_invisible"),
   ekr("is_on_ground"),
   eks("is_ridden"),
   ekt("is_riding"),
   eku("is_sneaking"),
   ekv("is_sprinting"),
   ekw("is_wet");

   private final String ekx;
   private final RenderManager eky;
   private static final h[] ekz = values();

   private h(String var3) {
      this.ekx = var3;
      this.eky = net.minecraft.client.d.BL().Cr();
   }

   public String getName() {
      return this.ekx;
   }

   @Override
   public net.optifine.expr.f aDc() {
      return net.optifine.expr.f.elg;
   }

   @Override
   public boolean aDf() {
      Render var1 = this.eky.bZk;
      if (var1 == null) {
         return false;
      } else {
         if (var1 instanceof RendererLivingEntity var2) {
            EntityLivingBase var3 = var2.cap;
            if (var3 == null) {
               return false;
            }

            switch (this) {
               case ekj:
                  return var3.UE();
               case ekk:
                  return var3.isBurning();
               case ekl:
                  return var3.Vl();
               case ekm:
               default:
                  break;
               case ekn:
                  return var3.cxN > 0;
               case eko:
                  return var3.isInLava();
               case ekp:
                  return var3.isInWater();
               case ekq:
                  return var3.isInvisible();
               case ekr:
                  return var3.aO;
               case eks:
                  return var3.cuY != null;
               case ekt:
                  return var3.isRiding();
               case eku:
                  return var3.isSneaking();
               case ekv:
                  return var3.isSprinting();
               case ekw:
                  return var3.Us();
            }
         }

         return false;
      }
   }

   public static h kw_if(String var0) {
      if (var0 == null) {
         return null;
      } else {
         for (int var1 = 0; var1 < ekz.length; var1++) {
            h var2 = ekz[var1];
            if (var2.getName().equals(var0)) {
               return var2;
            }
         }

         return null;
      }
   }
}
