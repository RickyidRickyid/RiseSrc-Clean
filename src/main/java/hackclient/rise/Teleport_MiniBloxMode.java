package hackclient.rise;

import java.awt.Color;
import java.util.List;
import net.minecraft.block.BlockAir;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import org.lwjgl.opengl.GL11;

@gl
public final class Teleport_MiniBloxMode extends aks<TeleportModule> {
   private aim Vb = new aim(0.0, 0.0, 0.0);
   @EventLink
   public final dk<Event_fe> Vc = var1x -> this.toggle();
   @EventLink
   public final dk<Event_el> Vd = Event_dh::cF;
   @EventLink
   public final dk<ft> Ve = var1x -> gc.ku
         .a(17, ge.kG)
         .c(
            "hold sneak to teleport",
            (double)((float)aHu.ka.getScaledWidth() / 2.0F),
            (double)((float)aHu.ka.getScaledHeight() / 2.0F + 30.0F),
            this.sj().sk().getRGB()
         );
   @EventLink
   public final dk<Event_fu> Vf = var1x -> {
      float var2x = aHu.bka.caw;
      net.minecraft.client.entity.c var3 = aHu.bki;
      if (var3 != null) {
         double var4 = Math.toRadians((double)(var3.cvh + (var3.pn - var3.cvh) * var2x));
         double var6 = (double)(aHu.bki.po + 2.0F) * 1.8;
         double var8 = var3.aTq + (var3.gW - var3.aTq) * (double)var2x - Math.sin(var4) * var6;
         double var10 = var3.aTr + (var3.gX - var3.aTr) * (double)var2x;
         double var12 = var3.aTs + (var3.gY - var3.aTs) * (double)var2x + Math.cos(var4) * var6;
         this.Vb = new aim(var8, var10, var12);
         Color var14 = ajd.d(this.sj().sk(), 100);
         if (var14.getAlpha() > 0) {
            RenderUtil.e(var14);
            GlStateManager.KH();
            GlStateManager.Ki();
            GlStateManager.uk();
            GlStateManager.KA();
            GlStateManager.Km();
            GL11.glDepthMask(false);
            double var15 = 0.14;
            RenderUtil.g(var3.Ve().ag(-var3.gW, -var3.gX, -var3.gY).ag(var8, var10, var12).af(var15, var15, var15));
            GlStateManager.Kz();
            GlStateManager.Kl();
            GlStateManager.ul();
            GL11.glDepthMask(true);
            GlStateManager.Kj();
            GlStateManager.KI();
            GlStateManager.KJ();
            RenderHelper.LR();
            aHu.bkr.JV();
         }
      }
   };
   @EventLink
   public final dk<Event_ek> Vg = var1x -> {
      if (aHu.aLB.ckP.RQ()) {
         aim var2x = new aim(aHu.bki.gW, aHu.bki.gX, aHu.bki.gY);
         var var3 = aii.a(var2x, this.Vb, true);
         if (var3 != null && !var3.isEmpty()) {
            if (aHu.bki.aO) {
               aHu.bki.setPosition(aHu.bki.gW, aHu.bki.gX - 1.0E-4, aHu.bki.gY);
            }

            for (aim var5 : var3) {
               ahu.n(new net.minecraft.network.play.client.f(var5.getX(), var5.getY(), var5.getZ(), true));
            }
         }
      }
   };
   @EventLink
   public final dk<Event_et> Vh = var0 -> {
      if (var0.dg() instanceof BlockAir) {
         double var10000 = (double)var0.dh().xf();
         double var3 = (double)var0.dh().xg();
         var10000 = (double)var0.dh().xj();
         if (var3 < aHu.bki.gX) {
         }
      }
   };

   public Teleport_MiniBloxMode(String var1, TeleportModule var2) {
      super(var1, var2);
   }
}
