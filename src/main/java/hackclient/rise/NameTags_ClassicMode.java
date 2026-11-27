package hackclient.rise;

import java.awt.Color;
import java.util.List;
import javax.vecmath.Vector4d;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.EntityLivingBase;

public class NameTags_ClassicMode extends aks<NameTagsModule> {
   private final BooleanValue awH = new BooleanValue("Show Team Tag", this, false);
   private final BooleanValue awI = new BooleanValue("Show Target Tag", this, false);
   private final BooleanValue awJ = new BooleanValue("Show Friend Tag", this, false);
   private final BooleanValue awK = new BooleanValue("Shortened Tags", this, false);
   @EventLink
   public final dk<ft> awL = var1x -> {
      RiseFontRenderer var2x = aHu.fontRendererObj;
      GlStateManager.KH();
      var var3 = bv.b(this.xk().asm.xq(), this.xk().asn.xq(), this.xk().aso.xq(), this.xk().asp.xq(), this.xk().asq.xq(), true);
      if (aHu.aLB.cln != 0 && this.xk().asm.xq()) {
         var3.add(aHu.bki);
      }

      for (EntityLivingBase var5 : var3) {
         HealthBypassModule var6 = this.e(HealthBypassModule.class);
         float var7 = var6 != null && var6.isEnabled() ? HealthBypassModule.B(var5) : var5.getHealth();
         String var8 = var5.yJ().getFormattedText() + " §7[§4❤" + Math.round(var7) + "§7]";
         if (this.awH.xq() && aiv.D(var5)) {
            var8 = "§a§l" + (this.awK.xq() ? "[TM]" : "[TEAM]") + "§r " + var8;
         }

         if (this.awI.xq() && bx.n(var5.yH())) {
            var8 = "§4§l" + (this.awK.xq() ? "[T]" : "[TARGET]") + "§r " + var8;
         }

         if (this.awJ.xq() && bx.isFriend(var5.yH())) {
            var8 = "§b§l" + (this.awK.xq() ? "[F]" : "[FRIEND]") + "§r " + var8;
         }

         var5.Ud();
         Vector4d var9 = cj.e(var5);
         if (var9 != null) {
            float var10 = 2.0F;
            byte var11 = 8;
            float var12 = (float)var2x.bQ(var8);
            float var13 = (float)(var9.x + (var9.z - var9.x) / 2.0);
            float var14 = (float)var9.y - (float)var11;
            String var15 = var8;
            this.b(gh.kX).c(() -> {
               double var10000 = (double)(var13 - var12 / 2.0F - var10);
               double var10001 = (double)(var14 - var10 - 3.0F);
               double var10002 = (double)(var12 + var10 * 2.0F);
               double var10003 = (double)((float)var11 + var10 * 2.0F);
               this.sj();
               RenderUtil.d(var10000, var10001, var10002, var10003, aef.su());
               float var8x = var13 - var12 / 2.0F;
               var2x.b(var15, (double)(var8x + 0.5F), (double)(var14 - 2.0F), Color.WHITE.getRGB());
            });
         }
      }

      GlStateManager.KI();
   };

   public NameTags_ClassicMode(String var1, NameTagsModule var2) {
      super(var1, var2);
   }
}
