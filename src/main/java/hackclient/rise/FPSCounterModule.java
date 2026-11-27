package hackclient.rise;

import java.awt.Color;

@gm(
   aliases = {"module.render.fpscounter.name"},
   description = "module.render.fpscounter.description",
   category = Category.RENDER
)
public final class FPSCounterModule extends gj {
   private final BooleanValue aqA = new BooleanValue("Title", this, false);
   private final DragValue aqB = new DragValue("Position", this, new Vector2d(200.0, 200.0));
   private final Vector2f aqC = new Vector2f(22.0F, 22.0F);
   private int aqD;
   @EventLink
   public final dk<ft> aqE = var1 -> {
      Vector2d var2 = this.aqB.atb;
      String var3 = this.aqA.xq() ? "FPS " : "";
      String var4 = net.minecraft.client.d.Cu() + "";
      float var5 = (float)gc.ku.a(20, ge.kJ).bQ(var3);
      if (net.minecraft.client.d.Cu() != this.aqD) {
         this.aqC.x = var5 + (float)gc.ku.a(20, ge.kI).bQ(var4);
      }

      this.aqD = net.minecraft.client.d.Cu();
      this.b(gh.kX, 1).c(() -> {
         double var10000 = var2.x;
         double var10001 = var2.y;
         double var10002 = (double)(this.aqC.x + 6.0F);
         double var10003 = (double)(this.aqC.y - 1.0F);
         double var10004 = (double)this.sj().pW();
         this.sj();
         RenderUtil.c(var10000, var10001, var10002, var10003, var10004, aef.su());
         this.aqB.o(new Vector2d((double)(this.aqC.x + 6.0F), (double)(this.aqC.y - 1.0F)));
         double var5x = var2.x + 3.0;
         double var7 = var2.y + (double)(this.aqC.y / 2.05F) - (double)(gc.ku.a(20, ge.kI).tZ() / 4.0F);
         gc.ku.a(20, ge.kJ).b(var3, var5x, var7, this.sj().sk().getRGB());
         gc.ku.a(20, ge.kI).b(var4, var5x + (double)var5, var7, Color.WHITE.getRGB());
      });
      this.b(gh.kW).c(() -> RenderUtil.c(var2.x, var2.y, (double)(this.aqC.x + 6.0F), (double)(this.aqC.y - 1.0F), (double)(this.sj().pW() + 1), Color.BLACK));
      this.b(gh.kV)
         .c(
            () -> RenderUtil.c(
                  var2.x + 0.5, var2.y + 0.5, (double)(this.aqC.x + 6.0F - 1.0F), (double)(this.aqC.y - 2.0F), (double)(this.sj().pW() + 1), this.sj().so()
               )
         );
   };
}
