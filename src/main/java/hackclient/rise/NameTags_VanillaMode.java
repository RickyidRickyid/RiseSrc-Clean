package hackclient.rise;

import java.awt.Color;
import java.util.List;
import javax.vecmath.Vector4d;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.EntityLivingBase;

public class NameTags_VanillaMode extends aks<NameTagsModule> {
   private final BooleanValue awQ = new BooleanValue("Show Team Tag", this, false);
   private final BooleanValue awR = new BooleanValue("Show Target Tag", this, false);
   private final BooleanValue awS = new BooleanValue("Show Friend Tag", this, false);
   private final BooleanValue awT = new BooleanValue("Shortened Tags", this, false);
   @EventLink
   public final dk<ft> awU = var1x -> {
      RiseFontRenderer var2x = aHu.fontRendererObj;
      GlStateManager.KH();
      var var3 = bv.b(this.xk().asm.xq(), this.xk().asn.xq(), this.xk().aso.xq(), this.xk().asp.xq(), this.xk().asq.xq(), true);
      if (aHu.aLB.cln != 0) {
         var3.add(aHu.bki);
      }

      for (EntityLivingBase var5 : var3) {
         String var6 = var5.yJ().asc();
         if (this.awQ.xq() && aiv.D(var5)) {
            var6 = "§a§l" + (this.awT.xq() ? "[TM]" : "[TEAM]") + "§r " + var6;
         }

         if (this.awR.xq() && bx.n(var5.yH())) {
            var6 = "§4§l" + (this.awT.xq() ? "[T]" : "[TARGET]") + "§r " + var6;
         }

         if (this.awS.xq() && bx.isFriend(var5.yH())) {
            var6 = "§b§l" + (this.awT.xq() ? "[F]" : "[FRIEND]") + "§r " + var6;
         }

         var5.Ud();
         Vector4d var7 = cj.e(var5);
         if (var7 != null) {
            float var8 = 2.0F;
            byte var9 = 8;
            float var10 = this.xk().a(var6, var2x);
            float var11 = (float)(var7.x + (var7.z - var7.x) / 2.0);
            float var12 = (float)var7.y - (float)var9;
            this.b(gh.kV)
               .c(
                  () -> RenderUtil.d(
                        (double)(var11 - var10 / 2.0F - var8),
                        (double)(var12 - var8 - 3.0F),
                        (double)(var10 + var8 * 2.0F),
                        (double)((float)var9 + var8 * 2.0F),
                        this.sj().so()
                     )
               );
            this.b(gh.kW)
               .c(
                  () -> RenderUtil.d(
                        (double)(var11 - var10 / 2.0F - var8),
                        (double)(var12 - var8 - 3.0F),
                        (double)(var10 + var8 * 2.0F),
                        (double)((float)var9 + var8 * 2.0F),
                        Color.BLACK
                     )
               );
            String var13 = var6;
            this.b(gh.kX).c(() -> {
               double var10000 = (double)(var11 - var10 / 2.0F - var8);
               double var10001 = (double)(var12 - var8 - 3.0F);
               double var10002 = (double)(var10 + var8 * 2.0F);
               double var10003 = (double)((float)var9 + var8 * 2.0F);
               this.sj();
               RenderUtil.d(var10000, var10001, var10002, var10003, aef.su());
               float var8x = var11 - var10 / 2.0F;
               var2x.b(var13, (double)(var8x + 0.5F), (double)(var12 - 2.0F), Color.WHITE.getRGB());
            });
         }
      }

      GlStateManager.KI();
   };

   public NameTags_VanillaMode(String var1, NameTagsModule var2) {
      super(var1, var2);
   }
}
