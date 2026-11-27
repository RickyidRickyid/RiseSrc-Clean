package hackclient.rise;

import com.google.common.base.Predicates;
import java.util.List;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderGlobal;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.tileentity.s;
import net.minecraft.tileentity.t;
import net.minecraft.tileentity.w;
import net.minecraft.tileentity.y;
import net.minecraft.tileentity.z;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.Vec3;
import net.minecraft.util.ah;
import org.lwjgl.opengl.GL11;

@gm(
   aliases = {"module.exploit.ghosthand.name"},
   description = "module.exploit.ghosthand.description",
   category = Category.EXPLOIT
)
public final class GhostHandModule extends gj {
   private final NumberValue wR = new NumberValue("Range", this, 5.6, 1, 6, 0.1);
   @EventLink
   public final dk<Event_eb> wS = var1 -> {
      if (aHu.bki != null && aHu.bkd != null) {
         net.minecraft.util.ce var2 = this.l(this.wR.xq().doubleValue());
         if (var2 != null) {
            aHu.bkA = var2;
         }
      }
   };
   @EventLink
   public final dk<Event_fu> wT = var1 -> {
      if (aHu.bki != null && aHu.bkd != null) {
         net.minecraft.util.ce var2 = this.l(this.wR.xq().doubleValue());
         if (var2 != null) {
            if (var2.dCK == net.minecraft.util.cf.dCO && var2.dh() != null) {
               net.minecraft.util.b var3 = var2.dh();
               this.c(new AxisAlignedBB(var3, var3.C(1, 1, 1)));
               this.b(gh.kV).c(() -> this.c(new AxisAlignedBB(var3, var3.C(1, 1, 1))));
            }
         }
      }
   };

   private net.minecraft.util.ce l(double var1) {
      if (aHu.bkA != null && aHu.bkA.dCK == net.minecraft.util.cf.dCO) {
         net.minecraft.util.b var3 = aHu.bkA.dh();
         if (this.b(var3)) {
            return this.c(var3);
         }
      }

      if (aHu.bkA != null && aHu.bkA.dCK == net.minecraft.util.cf.dCP && this.m(aHu.bkA.dCM)) {
         return aHu.bkA;
      } else {
         Vec3 var15 = aHu.bki.aQ(1.0F);
         Vec3 var4 = aHu.bki.O(1.0F);
         Vec3 var5 = var15.an(var4.dDW * var1, var4.dDX * var1, var4.dDY * var1);
         net.minecraft.util.ce var6 = this.a(var15, var5, var1);
         net.minecraft.util.b var7 = null;
         net.minecraft.util.ce var8 = null;

         for (double var11 = 0.0; var11 <= var1; var11 += 0.1) {
            Vec3 var13 = var15.an(var4.dDW * var11, var4.dDX * var11, var4.dDY * var11);
            net.minecraft.util.b var14 = new net.minecraft.util.b(var13);
            if (!var14.equals(var7)) {
               var7 = var14;
               if (this.b(var14)) {
                  var8 = this.c(var14);
                  break;
               }
            }
         }

         if (var6 == null || var6.dCM == null || var6.dCM instanceof EntityPlayer || var8 != null && !(var15.x(var6.dei) <= var15.x(var8.dei))) {
            return var8 != null ? var8 : var6;
         } else {
            return var6;
         }
      }
   }

   private net.minecraft.util.ce a(Vec3 var1, Vec3 var2, double var3) {
      List var6 = aHu.bkd
         .a(
            aHu.bki,
            aHu.bki.Ve().ae(var2.dDW - var1.dDW, var2.dDX - var1.dDX, var2.dDY - var1.dDY).af(1.0, 1.0, 1.0),
            Predicates.and(ah.dyZ, var0 -> var0 != null && var0.UA())
         );
      net.minecraft.util.ce var7 = null;
      double var8 = var3;
      net.minecraft.util.ce var10 = null;
      double var11 = var3;

      for (Entity var14 : (Iterable<Entity>)(Object)(var6)) {
         if (this.m(var14)) {
            float var15 = var14.UJ() + 0.2F;
            AxisAlignedBB var16 = var14.Ve().af((double)var15, (double)var15, (double)var15);
            net.minecraft.util.ce var17 = var16.c(var1, var2);
            if (var17 != null || var16.o(var1)) {
               Vec3 var18 = var17 != null ? var17.dei : var1;
               double var19 = var1.x(var18);
               net.minecraft.util.ce var21 = new net.minecraft.util.ce(var14, var18);
               if (var14 instanceof EntityPlayer) {
                  if (var19 < var11) {
                     var11 = var19;
                     var10 = var21;
                  }
               } else if (var19 < var8) {
                  var8 = var19;
                  var7 = var21;
               }
            }
         }
      }

      return var7 != null ? var7 : var10;
   }

   private boolean m(Entity var1) {
      return var1 != null && var1 != aHu.bki && var1.UE() && var1.UA();
   }

   private boolean b(net.minecraft.util.b var1) {
      net.minecraft.tileentity.d var2 = aHu.bkd.K(var1);
      return var2 instanceof net.minecraft.tileentity.m
         || var2 instanceof w
         || var2 instanceof s
         || var2 instanceof t
         || var2 instanceof z
         || var2 instanceof y
         || var2 instanceof net.minecraft.tileentity.l;
   }

   private net.minecraft.util.ce c(net.minecraft.util.b var1) {
      return new net.minecraft.util.ce(new Vec3(var1).an(0.5, 0.5, 0.5), net.minecraft.util.ao.dzH, var1);
   }

   private void c(AxisAlignedBB var1) {
      double var2 = aHu.Cr().bZe;
      double var4 = aHu.Cr().bZf;
      double var6 = aHu.Cr().bZg;
      GlStateManager.KH();
      GlStateManager.Ki();
      GlStateManager.uk();
      GlStateManager.KA();
      GlStateManager.Km();
      GlStateManager.Kp();
      GL11.glDepthMask(false);
      GL11.glLineWidth(1.0F);
      RenderUtil.e(this.sj().sk());
      RenderGlobal.j(var1.af(0.002, 0.002, 0.002).ag(-var2, -var4, -var6));
      GL11.glDepthMask(true);
      GlStateManager.Kq();
      GlStateManager.Kz();
      GlStateManager.Kl();
      GlStateManager.ul();
      GlStateManager.Kj();
      GlStateManager.KI();
      GlStateManager.KJ();
   }
}
