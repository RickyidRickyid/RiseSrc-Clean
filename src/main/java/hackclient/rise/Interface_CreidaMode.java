package hackclient.rise;

import java.awt.Color;
import java.text.SimpleDateFormat;
import java.util.Date;
import net.minecraft.client.renderer.GlStateManager;

public final class Interface_CreidaMode extends aks<InterfaceModule> {
   private final BooleanValue avy = new BooleanValue("Font", this, true);
   private static final agm avz = gc.kv.dO();
   private static final double avA = (double)(avz.tZ() + 2.0F);
   private static final int avB = 1;
   @EventLink
   public final dk<ft> avC = var1x -> {
      for (zx var4 : this.xk().mx()) {
         float var5 = this.avy.xq() ? 11.0F : 10.0F;
         this.xk().n(aHu.fontRendererObj.tZ() + 3.0F);
         if (this.xk().arD != var5) {
         }

         this.xk().o(3.0F);
         double var6 = var4.oc().getX() - 1.0 - 2.0;
         double var8 = var4.oc().getY() + 1.0;
         double var10 = (double)(var4.awv + var4.aww + 2.0F + 3.0F);
         this.b(gh.kW).c(() -> RenderUtil.d(var6 - 1.0, var8 - 2.0, var10, avA + 1.0, new Color(0, 0, 0, 255)));
         this.b(gh.kV).c(() -> RenderUtil.d(var6 - 1.0, var8 - 2.0, var10, avA + 1.0, new Color(0, 0, 0, 255)));
         this.b(gh.kX, 1)
            .c(
               () -> {
                  RenderUtil.d(var6 - 1.0, var8 - 2.0, var10, avA + 1.0, new Color(0, 0, 0, 110));
                  RenderUtil.d(
                     var6 + (double)var4.awv + (double)var4.aww + 4.0,
                     var8 - 2.0,
                     1.0,
                     avA + 1.0,
                     this.sj().k(new Vector2d(var4.oc().getX(), var4.oc().getY() / 1.5))
                  );
                  this.a(var4, var6 + 1.0, var8, this.sj().k(new Vector2d(var4.oc().getX(), var4.oc().getY() / 1.5)).getRGB());
               }
            );
      }

      this.b(gh.kX).c(() -> {
         Date var1xx = new Date();
         SimpleDateFormat var2x = new SimpleDateFormat("HH:mm:ss");
         String var3 = var2x.format(var1xx);
         String var4x = a.b + " Client | 6.9.95 | " + aHu.bki.yH() + " | " + var3;
         RenderUtil.c(2.0, 3.0, (double)((this.avy.xq() ? 0 : 8) + this.nX().bQ(var4x)), 15.0, 4.0, new Color(0, 0, 0, 100));
         GlStateManager.KJ();
         int var5x = 0;

         for (int var6x = 0; var6x < var4x.length(); var6x++) {
            char var7 = var4x.charAt(var6x);
            this.nX().b(String.valueOf(var7), (double)(6 + var5x), 8.0, this.sj().k(new Vector2d((double)var6x, (double)var6x)).getRGB());
            var5x += this.nX().bQ(String.valueOf(var7));
         }
      });
      this.b(gh.kW).c(() -> {
         Date var1xx = new Date();
         SimpleDateFormat var2x = new SimpleDateFormat("HH:mm:ss");
         String var3 = var2x.format(var1xx);
         String var4x = a.b + " Client | 6.9.95 | " + aHu.bki.yH() + " | " + var3;
         RenderUtil.c(2.0, 3.0, (double)((this.avy.xq() ? 0 : 8) + this.nX().bQ(var4x)), 15.0, 4.0, new Color(0, 0, 0, 255));
      });
      this.b(gh.kV).c(() -> {
         Date var1xx = new Date();
         SimpleDateFormat var2x = new SimpleDateFormat("HH:mm:ss");
         String var3 = var2x.format(var1xx);
         String var4x = a.b + " Client | 6.9.95 | " + aHu.bki.yH() + " | " + var3;
         RenderUtil.c(2.0, 3.0, (double)((this.avy.xq() ? 0 : 8) + this.nX().bQ(var4x) - 1), 15.0, 5.0, new Color(0, 0, 0, 255));
      });
   };
   @EventLink
   public final dk<Event_ff> avD = var1x -> {
      for (zx var3 : this.xk().mx()) {
         if (var3.awt != 0.0F) {
            var3.z(!var3.getTag().isEmpty() && this.xk().arm.xq());
            String var4 = (this.xk().arn.xq() ? var3.oi().toLowerCase() : var3.oi()).replace(this.xk().mt().xq() ? " " : "", "");
            String var5 = (this.xk().arn.xq() ? var3.getTag().toLowerCase() : var3.getTag()).replace(this.xk().mt().xq() ? " " : "", "");
            var3.t((float)this.nX().bQ(var4));
            var3.u(var3.ol() ? (float)(this.nX().bQ(var5) + 1 + 3) : 1.0F);
            var3.ap(var4);
            var3.aq(var5);
         }
      }
   };

   public Interface_CreidaMode(String var1, InterfaceModule var2) {
      super(var1, var2);
   }

   private agm nX() {
      return this.avy.xq() ? gc.ku.a(24, ge.kI) : gc.kv.dO();
   }

   private void a(zx var1, double var2, double var4, int var6) {
      GlStateManager.uk();
      GlStateManager.R(770, 771);
      this.nX().b(var1.getDisplayName(), var2, var4, var6);
      if (var1.ol()) {
         this.nX().b(var1.ok(), var2 + (double)var1.of() + 1.0 + 3.0, var4, -3355444);
      }

      GlStateManager.ul();
   }
}
