package net.optifine.shaders.uniform;

import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.EntityLivingBase;

public enum d implements net.optifine.expr.m {
   eMh("is_alive"),
   eMi("is_burning"),
   eMj("is_child"),
   eMk("is_glowing"),
   eMl("is_hurt"),
   eMm("is_in_lava"),
   eMn("is_in_water"),
   eMo("is_invisible"),
   eMp("is_on_ground"),
   eMq("is_ridden"),
   eMr("is_riding"),
   eMs("is_sneaking"),
   eMt("is_sprinting"),
   eMu("is_wet");

   private final String eMv;
   private final RenderManager eMw;
   private static final d[] eMx = values();

   private d(String var3) {
      this.eMv = var3;
      this.eMw = net.minecraft.client.d.BL().Cr();
   }

   public String getName() {
      return this.eMv;
   }

   @Override
   public net.optifine.expr.f aDc() {
      return net.optifine.expr.f.elg;
   }

   @Override
   public boolean aDf() {
      if (net.minecraft.client.d.BL().Co() instanceof EntityLivingBase var2) {
         switch (this) {
            case eMh:
               return var2.UE();
            case eMi:
               return var2.isBurning();
            case eMj:
               return var2.Vl();
            case eMk:
            default:
               break;
            case eMl:
               return var2.cxN > 0;
            case eMm:
               return var2.isInLava();
            case eMn:
               return var2.isInWater();
            case eMo:
               return var2.isInvisible();
            case eMp:
               return var2.aO;
            case eMq:
               return var2.cuY != null;
            case eMr:
               return var2.isRiding();
            case eMs:
               return var2.isSneaking();
            case eMt:
               return var2.isSprinting();
            case eMu:
               return var2.Us();
         }
      }

      return false;
   }

   public static d jS(String var0) {
      if (var0 == null) {
         return null;
      } else {
         for (int var1 = 0; var1 < eMx.length; var1++) {
            d var2 = eMx[var1];
            if (var2.getName().equals(var0)) {
               return var2;
            }
         }

         return null;
      }
   }
}
