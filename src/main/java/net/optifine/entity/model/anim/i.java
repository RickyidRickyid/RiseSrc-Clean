package net.optifine.entity.model.anim;

import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.entity.RendererLivingEntity;
import net.minecraft.entity.EntityLivingBase;
import net.optifine.expr.o;

public enum i implements o {
   ekB("limb_swing"),
   ekC("limb_speed"),
   ekD("age"),
   ekE("head_yaw"),
   ekF("head_pitch"),
   ekG("scale"),
   ekH("health"),
   ekI("hurt_time"),
   ekJ("idle_time"),
   ekK("max_health"),
   ekL("move_forward"),
   ekM("move_strafing"),
   ekN("partial_ticks"),
   ekO("pos_x"),
   ekP("pos_Y"),
   ekQ("pos_Z"),
   ekR("revenge_time"),
   ekS("swing_progress");

   private final String ekT;
   private final RenderManager ekU;
   private static final i[] ekV = values();

   private i(String var3) {
      this.ekT = var3;
      this.ekU = net.minecraft.client.d.BL().Cr();
   }

   public String getName() {
      return this.ekT;
   }

   @Override
   public net.optifine.expr.f aDc() {
      return net.optifine.expr.f.ele;
   }

   @Override
   public float aDd() {
      Render var1 = this.ekU.bZk;
      if (var1 == null) {
         return 0.0F;
      } else {
         if (var1 instanceof RendererLivingEntity var2) {
            switch (this) {
               case ekB:
                  return var2.caq;
               case ekC:
                  return var2.car;
               case ekD:
                  return var2.cas;
               case ekE:
                  return var2.cat;
               case ekF:
                  return var2.cau;
               case ekG:
                  return var2.cav;
               default:
                  EntityLivingBase var3 = var2.cap;
                  if (var3 == null) {
                     return 0.0F;
                  }

                  switch (this) {
                     case ekH:
                        return var3.getHealth();
                     case ekI:
                        return (float)var3.cxN;
                     case ekJ:
                        return (float)var3.Ws();
                     case ekK:
                        return var3.getMaxHealth();
                     case ekL:
                        return var3.cyp;
                     case ekM:
                        return var3.cyo;
                     case ekN:
                     default:
                        break;
                     case ekO:
                        return (float)var3.gW;
                     case ekP:
                        return (float)var3.gX;
                     case ekQ:
                        return (float)var3.gY;
                     case ekR:
                        return (float)var3.Wp();
                     case ekS:
                        return var3.ba(var2.caw);
                  }
            }
         }

         return 0.0F;
      }
   }

   public static i ig(String var0) {
      if (var0 == null) {
         return null;
      } else {
         for (int var1 = 0; var1 < ekV.length; var1++) {
            i var2 = ekV[var1];
            if (var2.getName().equals(var0)) {
               return var2;
            }
         }

         return null;
      }
   }
}
