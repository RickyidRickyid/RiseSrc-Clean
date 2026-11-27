package hackclient.rise;

import java.awt.Color;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.entity.RenderItem;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;

@gm(
   aliases = {"module.render.hotbar.name"},
   description = "module.render.hotbar.description",
   category = Category.RENDER,
   autoEnabled = true,
   allowDisable = false
)
public class HotBarModule extends gj {
   private final DragValue aqY = new DragValue("", this, new Vector2d(200.0, 200.0), false, true);
   private static final ResourceLocation aqZ = new ResourceLocation("textures/gui/widgets.png");
   private final rip.vantage.commons.util.time.a ara = new rip.vantage.commons.util.time.a();
   private float arb;
   private float arc = 0.0F;
   private InterfaceModule aps;
   private KillAuraModule gj;
   public final BooleanValue ard = new BooleanValue("Show XP Bar", this, true);
   private final agm are = gc.ku.a(18, ge.kH);
   @EventLink
   public final dk<ft> arf = var1 -> {
      if (aHu.Co() instanceof EntityPlayer) {
         ScaledResolution var2 = var1.dz();
         EntityPlayer var3 = (EntityPlayer)aHu.Co();
         this.aqY.atb = new Vector2d(
            (double)((int)((float)var2.getScaledWidth() / 2.0F - 92.0F)), (double)((float)(var2.getScaledHeight() - 21) - a.a.k().sj().qO()) - 17.5
         );
         this.aqY.aKs = new Vector2d(182.0, 40.0);
         if (this.aps == null) {
            this.aps = this.e(InterfaceModule.class);
         }

         String var4 = this.aps.my().xq().getName();
         int var5 = var2.getScaledWidth() / 2;
         this.arb = ahr.e(this.arb, (float)(var5 - 92 + var3.cLn.cMU * 20), 0.03F * (float)this.ara.aLy());
         this.ara.aX();
         if ("Rise".equals(var4)) {
            double var6 = this.aps != null ? this.aps.mp() : 9.0;
            this.b(gh.kW).c(() -> RenderUtil.c(this.aqY.atb.x + 1.0, this.aqY.atb.y + 18.0, this.aqY.aKs.x - 0.0, this.aqY.aKs.y - 18.0, var6, Color.BLACK));
         }

         if (this.ard.xq() && var3.cLM > 0.0F && "Rise".equals(var4)) {
            double var8 = this.aps != null ? Math.min(this.aps.mp(), 2.0) : 2.0;
            this.b(gh.kW).c(() -> RenderUtil.c(this.aqY.atb.x + 1.0, this.aqY.atb.y + 14.0, this.aqY.aKs.x - 0.0, 3.0, var8, Color.BLACK));
         }

         this.b(gh.kX, 1).c(() -> {
            GlStateManager.KE();
            GlStateManager.uk();
            GlStateManager.h(770, 771, 1, 0);
            RenderHelper.LT();
            if (this.ard.xq() && var3.cLM > 0.0F) {
               this.a(var2, var3);
            }

            a.a.k().sj();
            this.a(aef.su());
            if ("Rise".equals(var4)) {
               double var10000 = (double)(this.arb + 1.0F);
               double var10001 = (double)(var2.getScaledHeight() - 26);
               this.sj();
               RenderUtil.c(var10000, var10001, 22.0, 22.0, 8.0, aef.su());
            } else if ("Traditional".equals(var4)) {
               aHu.Cc().a(aqZ);
               GlStateManager.uf();
               RenderUtil.e(Color.WHITE);
               aHu.bky.drawTexturedModalRect(this.arb + 1.0F, (int)(this.aqY.atb.y + 17.0), 0, 22, 24, 24);
            }

            for (int var5x = 0; var5x < 9; var5x++) {
               int var6x = var2.getScaledWidth() / 2 - 90 + var5x * 20 + 2;
               int var7 = var2.getScaledHeight() - 16 - 3 - 4;
               this.a(var5x, var6x, var7, var1.getPartialTicks(), var3);
            }

            RenderHelper.LR();
            GlStateManager.KF();
            GlStateManager.ul();
         });
         if ("Rise".equals(var4)) {
            this.b(gh.kV).c(this::mg);
         }

         if ("Rise".equals(var4) && this.ard.xq() && var3.cLK > 0) {
            this.b(gh.kX, 1).c(() -> {
               String var3x = String.valueOf(var3.cLK);
               float var4x = (float)this.are.bQ(var3x);
               float var5x = ((float)var2.getScaledWidth() - var4x) / 2.0F;
               float var6x = (float)(this.aqY.atb.y - (double)this.are.tZ() + 17.0);
               GlStateManager.uk();
               this.are.b(var3x, (double)var5x, (double)var6x, Color.WHITE.getRGB());
               GlStateManager.ul();
            });
            this.b(gh.kV).c(() -> {
               String var3x = String.valueOf(var3.cLK);
               float var4x = (float)this.are.bQ(var3x);
               float var5x = ((float)var2.getScaledWidth() - var4x) / 2.0F;
               float var6x = (float)(this.aqY.atb.y - (double)this.are.tZ() + 17.0);
               GlStateManager.uk();
               this.are.b(var3x, (double)var5x, (double)var6x, this.sj().sn().getRGB());
               GlStateManager.ul();
            });
         }
      }
   };

   private void a(ScaledResolution var1, EntityPlayer var2) {
      String var3 = this.aps.my().xq().getName();
      byte var5 = -1;
      label38:
      switch (var3.hashCode()) {
         case -469838457:
            if (!var3.equals("Traditional")) {
               return;
            }

            var5 = 1;
         default:
            switch (var5) {
               case 0:
                  break label38;
               case 1:
                  if (!this.ard.xq()) {
                     return;
                  }

                  float var6 = var2.cLM;
                  if (var6 <= 0.0F) {
                     return;
                  }

                  short var7 = 182;
                  int var8 = (int)(var6 * 182.0F);
                  int var9 = var1.getScaledWidth() / 2 - 91;
                  float var10 = (float)var1.getScaledHeight() - 28.5F;
                  GlStateManager.e(1.0F, 1.0F, 1.0F, 1.0F);
                  aHu.Cc().a(Gui.icons);
                  aHu.bky.drawTexturedModalRect((float)var9, var10, 0, 64, 182, 5);
                  aHu.bky.drawTexturedModalRect((float)var9, var10, 0, 69, var8, 5);
                  String var11 = String.valueOf(var2.cLK);
                  int var12 = aHu.fontRendererObj.bQ(var11);
                  int var13 = var1.getScaledWidth() / 2 - var12 / 2;
                  float var14 = var10 - 5.0F;
                  aHu.fontRendererObj.b(var11, (double)var13, (double)var14, 8388383);
                  return;
               default:
                  return;
            }
         case 2547433:
            if (!var3.equals("Rise")) {
               return;
            }

            boolean var19 = false;
      }

      float var20 = var2.cLM;
      if (!(var20 <= 0.0F)) {
         this.arc = ahr.e(this.arc, var20, 0.1F);
         double var21 = this.aqY.atb.x + 1.0;
         double var22 = this.aqY.atb.y + 14.4;
         double var23 = this.aqY.aKs.x - 1.0;
         double var24 = var23 * (double)this.arc;
         double var15 = 3.0;
         double var17 = this.aps != null ? Math.min(this.aps.mp(), 2.0) : 2.0;
         this.sj();
         RenderUtil.c(var21, var22, var23, var15, var17, aef.su());
         RenderUtil.c(var21, var22, var24, var15, var17, this.sj().sn());
      }
   }

   private void a(Color var1) {
      String var2 = this.aps.my().xq().getName();
      byte var4 = -1;
      label26:
      switch (var2.hashCode()) {
         case -469838457:
            if (!var2.equals("Traditional")) {
               return;
            }

            var4 = 1;
         default:
            switch (var4) {
               case 0:
                  break label26;
               case 1:
                  RenderUtil.e(Color.WHITE);
                  aHu.Cc().a(aqZ);
                  GlStateManager.uf();
                  aHu.bky.drawTexturedModalRect((float)(this.aqY.atb.x + 1.0), (int)(this.aqY.atb.y + 18.0), 0, 0, 182, 22);
                  return;
               default:
                  return;
            }
         case 2547433:
            if (!var2.equals("Rise")) {
               return;
            }

            boolean var7 = false;
      }

      double var5 = this.aps != null ? this.aps.mp() : 9.0;
      RenderUtil.c(this.aqY.atb.x + 1.0, this.aqY.atb.y + 18.0, this.aqY.aKs.x - 0.0, this.aqY.aKs.y - 18.0, var5, var1);
   }

   private void mg() {
      double var1 = this.aps != null ? this.aps.mp() + 1.0 : 10.0;
      RenderUtil.c(this.aqY.atb.x + 1.0, this.aqY.atb.y + 18.0, this.aqY.aKs.x - 0.0, this.aqY.aKs.y - 18.0, var1, this.sj().so());
   }

   private void a(int var1, int var2, int var3, float var4, EntityPlayer var5) {
      if (this.gj == null) {
         this.gj = this.e(KillAuraModule.class);
      }

      if (this.gj == null || !this.gj.p(var1)) {
         ItemStack var6 = var5.cLn.cMS[var1];
         if (var6 != null) {
            RenderItem var7 = aHu.Cs();
            float var8 = (float)var6.das - var4;
            if (var8 > 0.0F) {
               GlStateManager.KH();
               float var9 = 1.0F + var8 / 5.0F;
               GlStateManager.j((float)(var2 + 8), (float)(var3 + 12), 0.0F);
               GlStateManager.i(1.0F / var9, (var9 + 1.0F) / 2.0F, 1.0F);
               GlStateManager.j((float)(-(var2 + 8)), (float)(-(var3 + 12)), 0.0F);
            }

            var7.b(var6, (double)var2, (double)var3);
            if (var8 > 0.0F) {
               GlStateManager.KI();
            }

            var7.a(aHu.fontRendererObj, var6, var2, var3);
         }
      }
   }
}
