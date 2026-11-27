package hackclient.rise;

import java.awt.Color;
import net.minecraft.entity.Entity;

@gm(
   aliases = {"module.render.bpscounter.name"},
   description = "module.render.bpscounter.description",
   category = Category.RENDER
)
public final class BPSCounterModule extends gj {
   private final BooleanValue aoo = new BooleanValue("Title", this, false);
   private final DragValue aop = new DragValue("Position", this, new Vector2d(200.0, 200.0));
   private final Vector2f aoq = new Vector2f(22.0F, 22.0F);
   private double at;
   private double av;
   private Entity aor;
   private boolean aos;
   private long aot;
   private String aou = "0.0";
   @EventLink
   public final dk<fh> aov = var1 -> this.ly();
   @EventLink(
      cH = -1
   )
   public final dk<Event_eh> aow = var1 -> {
      boolean var2 = aje.hI();
      long var3 = aje.wD();
      double var5 = var2 ? aje.wE() : aHu.bki.gW;
      double var7 = var2 ? aje.wF() : aHu.bki.gY;
      if (this.aor == aHu.bki && this.aos == var2 && (!var2 || this.aot == var3)) {
         double var9 = Math.hypot(var5 - this.at, var7 - this.av);
         this.aou = String.valueOf(ahr.a(var9 * 20.0 * (double)aHu.bka.dDF, 2));
      } else {
         this.aou = "0.0";
      }

      this.at = var5;
      this.av = var7;
      this.aor = aHu.bki;
      this.aos = var2;
      this.aot = var3;
   };
   @EventLink
   public final dk<ft> aox = var1 -> {
      Vector2d var2 = this.aop.atb;
      String var3 = this.aoo.xq() ? "BPS " : "";
      String var4 = this.aou;
      float var5 = (float)gc.ku.a(20, ge.kJ).bQ(var3);
      this.aoq.x = var5 + (float)gc.ku.a(20, ge.kI).bQ(var4);
      this.b(gh.kX, 1).c(() -> {
         double var10000 = var2.x;
         double var10001 = var2.y;
         double var10002 = (double)(this.aoq.x + 6.0F);
         double var10003 = (double)(this.aoq.y - 1.0F);
         double var10004 = (double)this.sj().pW();
         this.sj();
         RenderUtil.c(var10000, var10001, var10002, var10003, var10004, aef.su());
         this.aop.o(new Vector2d((double)(this.aoq.x + 6.0F), (double)(this.aoq.y - 1.0F)));
         double var5x = var2.x + 3.0;
         double var7 = var2.y + (double)(this.aoq.y / 2.05F) - (double)(gc.ku.a(20, ge.kI).tZ() / 4.0F);
         gc.ku.a(20, ge.kJ).b(var3, var5x, var7, this.sj().sk().getRGB());
         gc.ku.a(20, ge.kI).b(var4, var5x + (double)var5, var7, Color.WHITE.getRGB());
      });
      this.b(gh.kW).c(() -> RenderUtil.c(var2.x, var2.y, (double)(this.aoq.x + 6.0F), (double)(this.aoq.y - 1.0F), (double)this.sj().pW(), Color.BLACK));
      this.b(gh.kV)
         .c(
            () -> RenderUtil.c(
                  var2.x + 0.5, var2.y + 0.5, (double)(this.aoq.x + 6.0F - 1.0F), (double)(this.aoq.y - 2.0F), (double)(this.sj().pW() + 1), this.sj().so()
               )
         );
   };

   @Override
   public void onEnable() {
      this.ly();
   }

   private void ly() {
      this.aor = null;
      this.aou = "0.0";
   }
}
