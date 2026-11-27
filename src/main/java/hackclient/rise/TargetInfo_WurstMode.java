package hackclient.rise;

import java.awt.Color;
import net.minecraft.entity.Entity;

public class TargetInfo_WurstMode extends aks<TargetInfoModule> {
   private TargetInfoModule axu;
   @EventLink
   public final dk<ft> ayz = var1x -> {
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
         RenderUtil.d(var6, var8, 185.0, 34.0, ajd.d(Color.WHITE, 100));
         aHu.fontRendererObj.a("Name: " + var5, var6 + 4.0, var8 + 4.0, Color.BLACK.getRGB());
         this.axu.asZ.aKs = new Vector2d(185.0, 50.0);
         net.minecraft.client.entity.a var10 = (net.minecraft.client.entity.a)var2x;
         HealthBypassModule var11 = this.e(HealthBypassModule.class);
         float var12 = var11 != null && var11.isEnabled() ? HealthBypassModule.B(var10) : var10.getHealth();
         double var13 = Math.min(!this.axu.atc ? 0.0 : ahr.a((double)var12, 1), (double)var10.getMaxHealth());
         RenderUtil.d(var6 + 4.0, var8 + 16.0, 177.0 * (var13 / (double)var10.getMaxHealth()), 10.0, Color.ORANGE);
      }
   };

   public TargetInfo_WurstMode(String var1, TargetInfoModule var2) {
      super(var1, var2);
   }
}
