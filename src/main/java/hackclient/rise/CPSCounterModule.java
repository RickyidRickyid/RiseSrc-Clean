package hackclient.rise;

import java.awt.Color;

@gm(
   aliases = {"module.render.cpscounter.name"},
   description = "module.render.cpscounter.description",
   category = Category.RENDER
)
public final class CPSCounterModule extends gj {
   private final BooleanValue aqg = new BooleanValue("Title", this, false);
   private final DragValue aqh = new DragValue("Position", this, new Vector2d(200.0, 200.0));
   private final Vector2f aqi = new Vector2f(22.0F, 22.0F);
   private final aej<Boolean> aqj = new aej<>(20);
   private boolean aqk;
   private int aql;
   @EventLink
   public final dk<ft> aqm = var1 -> {
      Vector2d var2 = this.aqh.atb;
      String var3 = this.aqg.xq() ? "CPS " : "";
      String var4 = this.aql + "";
      float var5 = (float)gc.ku.a(20, ge.kJ).bQ(var3);
      this.aqi.x = var5 + (float)gc.ku.a(20, ge.kI).bQ(var4);
      this.b(gh.kX, 1).c(() -> {
         double var10000 = var2.x;
         double var10001 = var2.y;
         double var10002 = (double)(this.aqi.x + 6.0F);
         double var10003 = (double)(this.aqi.y - 1.0F);
         double var10004 = (double)this.sj().pW();
         this.sj();
         RenderUtil.c(var10000, var10001, var10002, var10003, var10004, aef.su());
         this.aqh.o(new Vector2d((double)(this.aqi.x + 6.0F), (double)(this.aqi.y - 1.0F)));
         double var5x = var2.x + 3.0;
         double var7 = var2.y + (double)(this.aqi.y / 2.0F) - (double)(gc.ku.a(20, ge.kI).tZ() / 4.0F);
         gc.ku.a(20, ge.kJ).b(var3, var5x, var7, this.sj().sk().getRGB());
         gc.ku.a(20, ge.kI).b(var4, var5x + (double)var5, var7, Color.WHITE.getRGB());
      });
      this.b(gh.kW).c(() -> RenderUtil.c(var2.x, var2.y, (double)(this.aqi.x + 6.0F), (double)(this.aqi.y - 1.0F), (double)this.sj().pW(), Color.BLACK));
      this.b(gh.kV)
         .c(
            () -> RenderUtil.c(
                  var2.x + 0.5, var2.y + 0.5, (double)(this.aqi.x + 6.0F - 1.0F), (double)(this.aqi.y - 2.0F), (double)(this.sj().pW() + 1), this.sj().so()
               )
         );
   };
   @EventLink
   public final dk<Event_dr> aqn = var1 -> this.aqk = true;
   @EventLink
   public final dk<ej> aqo = var1 -> {
      this.aql = 0;
      this.aqj.add(this.aqk);
      this.aqj.forEach(var1x -> {
         if (var1x) {
            this.aql++;
         }
      });
      this.aqk = false;
   };
}
