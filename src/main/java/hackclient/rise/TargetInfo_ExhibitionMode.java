package hackclient.rise;

import java.awt.Color;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import org.lwjgl.opengl.GL11;

public class TargetInfo_ExhibitionMode extends aks<TargetInfoModule> {
   private TargetInfoModule axu;
   @EventLink
   public final dk<ft> axO = var1x -> {
      if (this.axu == null) {
         this.axu = this.e(TargetInfoModule.class);
      }

      Entity var2x = this.axu.by;
      boolean var3 = !this.axu.atc || this.axu.rI.T(1000L);
      if (var2x != null && !var3) {
         String var4 = var2x.yH();
         String var5 = bf.c(var4, var4);
         double var6 = this.axu.atb.x;
         double var8 = this.axu.atb.y;
         RenderUtil.d(var6, var8, 140.0, 50.0, new Color(0, 0, 0));
         RenderUtil.d(var6 + 0.5, var8 + 0.5, 139.0, 49.0, new Color(60, 60, 60));
         RenderUtil.d(var6 + 1.5, var8 + 1.5, 137.0, 47.0, new Color(0, 0, 0));
         RenderUtil.d(var6 + 2.0, var8 + 2.0, 136.0, 46.0, new Color(25, 25, 24));
         aHu.fontRendererObj.a(var5, var6 + 40.0, var8 + 6.0, Color.WHITE.getRGB());
         GlStateManager.KH();
         GlStateManager.D(0.7, 0.7, 0.7);
         net.minecraft.client.entity.a var10 = (net.minecraft.client.entity.a)var2x;
         HealthBypassModule var11 = this.e(HealthBypassModule.class);
         float var12 = var11 != null && var11.isEnabled() ? HealthBypassModule.B(var10) : var10.getHealth();
         aHu.fontRendererObj
            .a(
               "HP: " + Math.round(var12) + " | Dist: " + Math.round(aHu.bki.T(var2x)),
               (var6 + 40.0) * 1.4285714285714286,
               (var8 + 17.0) * 1.4285714285714286,
               Color.WHITE.getRGB()
            );
         GlStateManager.KI();
         this.axu.asZ.aKs = new Vector2d(140.0, 50.0);
         double var13 = Math.min(!this.axu.atc ? 0.0 : ahr.a((double)var12, 1), (double)var10.getMaxHealth());
         Color var15 = c(var12, var10.getMaxHealth());
         double var16 = var6 + 40.0;
         RenderUtil.d(var16, var8 + 25.0, 91.0, 5.0, ajd.d(var15, 50));
         RenderUtil.d(var16, var8 + 25.0, 91.0 * (var13 / (double)var10.getMaxHealth()), 6.0, var15);
         RenderUtil.d(var16, var8 + 25.0, 91.0, 1.0, Color.BLACK);
         RenderUtil.d(var16, var8 + 30.0, 91.0, 1.0, Color.BLACK);

         for (int var18 = 0; var18 < 10; var18++) {
            RenderUtil.d(var16 + (double)(10 * var18), var8 + 25.0, 1.0, 6.0, Color.BLACK);
         }

         RenderUtil.a(var16, var8 + 31.0, -1, var10.VW());
         RenderUtil.a(var16 + 15.0, var8 + 31.0, -1, var10.eG(4));
         RenderUtil.a(var16 + 30.0, var8 + 31.0, -1, var10.eG(3));
         RenderUtil.a(var16 + 45.0, var8 + 31.0, -1, var10.eG(2));
         RenderUtil.a(var16 + 60.0, var8 + 31.0, -1, var10.eG(1));
         GlStateManager.KH();
         GlStateManager.D(0.4, 0.4, 0.4);
         GlStateManager.E((var6 + 20.0) * 2.5, (var8 + 44.0) * 2.5, 100.0);
         a(var2x.pn, var2x.po, (EntityLivingBase)var2x);
         GlStateManager.KI();
      }
   };

   public TargetInfo_ExhibitionMode(String var1, TargetInfoModule var2) {
      super(var1, var2);
   }

   private static Color c(float var0, float var1) {
      Color var2 = new Color(0, 165, 0);
      if (var0 < var1 / 1.5F) {
         var2 = new Color(200, 200, 0);
      }

      if (var0 < var1 / 2.5F) {
         var2 = new Color(200, 155, 0);
      }

      if (var0 < var1 / 4.0F) {
         var2 = new Color(120, 0, 0);
      }

      return var2;
   }

   public static void a(float var0, float var1, EntityLivingBase var2) {
      GlStateManager.KJ();
      GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
      GlStateManager.Kn();
      GlStateManager.KH();
      GlStateManager.j(0.0F, 0.0F, 50.0F);
      GlStateManager.i(-50.0F, 50.0F, 50.0F);
      GlStateManager.d(180.0F, 0.0F, 0.0F, 1.0F);
      float var3 = var2.cxY;
      float var4 = var2.pn;
      float var5 = var2.po;
      float var6 = var2.cya;
      float var7 = var2.pp;
      GlStateManager.d(135.0F, 0.0F, 1.0F, 0.0F);
      RenderHelper.LS();
      GlStateManager.d(-135.0F, 0.0F, 1.0F, 0.0F);
      GlStateManager.d((float)(-Math.atan((double)(var1 / 40.0F)) * 20.0), 1.0F, 0.0F, 0.0F);
      var2.cxY = var0 - 0.4F;
      var2.pn = var0 - 0.2F;
      var2.po = var1;
      var2.pp = var2.pn;
      var2.cya = var2.pn;
      GlStateManager.j(0.0F, 0.0F, 0.0F);
      RenderManager var8 = aHu.Cr();
      var8.aC(180.0F);
      var8.at(false);
      var8.e(var2, 0.0, 0.0, 0.0, 0.0F, 1.0F);
      var8.at(true);
      var2.cxY = var3;
      var2.pn = var4;
      var2.po = var5;
      var2.cya = var6;
      var2.pp = var7;
      GlStateManager.KI();
      RenderHelper.LR();
      GlStateManager.KF();
      GlStateManager.cN(OpenGlHelper.bQh);
      GlStateManager.KA();
      GlStateManager.cN(OpenGlHelper.bQg);
      GlStateManager.KJ();
   }
}
