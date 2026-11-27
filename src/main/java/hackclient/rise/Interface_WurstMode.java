package hackclient.rise;

import java.awt.Color;
import net.minecraft.util.ResourceLocation;

public class Interface_WurstMode extends aks<InterfaceModule> {
   private agm kA;
   private final ResourceLocation awo = new ResourceLocation("rise/logo/wurst.png");
   @EventLink
   public final dk<ft> awp = var1x -> {
      if (aHu != null && !aHu.aLB.bNq && aHu.bkd != null && aHu.bki != null) {
         this.xk().n(this.kA.tZ() + 1.0F);
         this.xk().a(this.kA);
         this.xk().o(4.0F);

         for (zx var3 : this.xk().mx()) {
            if (var3.awt != 0.0F) {
               double var4 = var3.oc().getX();
               double var6 = var3.oc().getY();
               Color var8 = Color.WHITE;
               this.kA.b(var3.oi(), var4, var6, var8.getRGB());
            }
         }

         RenderUtil.d(0.0, 10.0, 185.0, 12.0, ajd.d(Color.WHITE, 100));
         RenderUtil.a(this.awo, 2.0, 5.5, 89.17647F, 22.588236F);
         this.kA.a("v6 MC 1.8.9", 95.0, 14.0, Color.BLACK.getRGB());
      }
   };
   @EventLink
   public final dk<Event_ff> awq = var1x -> aQf.execute(() -> {
         for (zx var2x : this.xk().mx()) {
            if (var2x.awt != 0.0F) {
               String var3 = var2x.oi();
               var2x.t((float)this.kA.bQ(var3));
               var2x.u(0.0F);
               var2x.an("");
            }
         }
      });

   public Interface_WurstMode(String var1, InterfaceModule var2) {
      super(var1, var2);
      this.kA = (agm)(a.a.d() == ahn.aQm ? gc.ku.a(18, ge.kI) : aHu.fontRendererObj);
   }
}
