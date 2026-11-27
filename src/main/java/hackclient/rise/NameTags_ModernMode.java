package hackclient.rise;

import java.awt.Color;
import java.util.List;
import javax.vecmath.Vector4d;
import net.minecraft.entity.EntityLivingBase;

public class NameTags_ModernMode extends aks<NameTagsModule> {
   private final BooleanValue awM = new BooleanValue("Show Health", this, true);
   private final BooleanValue awN = new BooleanValue("Overlays (Bloom/Blur)", this, true);
   private final agm awO = gc.ku.a(14, ge.kG);
   @EventLink
   public final dk<ft> awP = var1x -> {
      var var2x = bv.b(this.xk().asm.xq(), this.xk().asn.xq(), this.xk().aso.xq(), this.xk().asp.xq(), this.xk().asq.xq(), true);
      if (aHu.aLB.cln != 0) {
         var2x.add(aHu.bki);
      }

      for (EntityLivingBase var4 : var2x) {
         if (RenderUtil.y(var4)) {
            var4.Ud();
            Vector4d var5 = cj.e(var4);
            if (var5 != null) {
               String var6 = var4.yH();
               double var7 = (double)this.xk().a(var6, gc.ku.a(17, ge.kG));
               HealthBypassModule var9 = this.e(HealthBypassModule.class);
               float var10 = var9 != null && var9.isEnabled() ? HealthBypassModule.B(var4) : var4.getHealth();
               double var11 = var5.x + (var5.z - var5.x) / 2.0;
               double var13 = var5.y - 2.0;
               double var18 = (double)(gc.ku.a(17, ge.kG).tZ() - 2.0F + (this.awM.xq() ? this.awO.tZ() : 0.0F)) + 4.0;
               double var20 = var13 - var18 + 1.0;
               boolean var22 = var4.a(net.minecraft.potion.a.djQ);
               Color var23 = new Color(255, 30, 30, 235);
               Color var24 = var22 ? var23 : Color.BLACK;
               this.sj();
               Color var25 = aef.su();
               Color var26 = new Color(255, 40, 40, var25.getAlpha());
               Color var27 = var22 ? a(var25, var26, 0.35F) : var25;
               if (this.awN.xq()) {
                  this.b(gh.kV)
                     .c(() -> RenderUtil.c(var11 - 2.0 - var7 / 2.0 + 0.5, var20 + 0.5, var7 + 4.0 - 1.0, var18 - 1.0, (double)this.sj().pW(), var24));
               }

               this.b(gh.kX).c(() -> {
                  RenderUtil.c(var11 - 2.0 - var7 / 2.0, var20, var7 + 4.0, var18, (double)(this.sj().pW() - 1), var27);
                  gc.ku.a(17, ge.kG).c(var6, var11 - 0.5, var20 - 0.5 + 4.0, this.sj().sk().getRGB());
                  if (this.awM.xq()) {
                     this.awO.c(String.valueOf((int)var10), var11, var13 + 5.0 - 2.0 - (double)RiseFontRenderer.aLi, Color.WHITE.getRGB());
                  }
               });
               if (this.awN.xq()) {
                  this.b(gh.kW).c(() -> RenderUtil.c(var11 - 2.0 - var7 / 2.0, var20, var7 + 4.0, var18, (double)this.sj().pW(), var24));
               }
            }
         }
      }
   };

   public NameTags_ModernMode(String var1, NameTagsModule var2) {
      super(var1, var2);
   }

   private static Color a(Color var0, Color var1, float var2) {
      var2 = Math.max(0.0F, Math.min(1.0F, var2));
      int var3 = (int)((float)var0.getRed() + (float)(var1.getRed() - var0.getRed()) * var2);
      int var4 = (int)((float)var0.getGreen() + (float)(var1.getGreen() - var0.getGreen()) * var2);
      int var5 = (int)((float)var0.getBlue() + (float)(var1.getBlue() - var0.getBlue()) * var2);
      int var6 = (int)((float)var0.getAlpha() + (float)(var1.getAlpha() - var0.getAlpha()) * var2);
      return new Color(var3, var4, var5, var6);
   }
}
