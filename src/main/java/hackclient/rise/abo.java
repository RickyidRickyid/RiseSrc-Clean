package hackclient.rise;

import java.awt.Color;
import net.minecraft.client.renderer.GlStateManager;

public final class abo implements aeh {
   private final afq aBv = new afq(afr.aJz, 500L);
   public final Category aBw;
   private long aBx = 0L;
   private double aBy;
   private float x;
   private float y;
   private boolean ji;

   public abo(Category var1) {
      this.aBw = var1;
   }

   public void a(double var1, double var3, double var5, ach var7) {
      ClickGUI var8 = a.a.v();
      if (System.currentTimeMillis() - this.aBx > 300L) {
         this.aBx = System.currentTimeMillis();
      }

      long var9 = System.currentTimeMillis();
      this.x = (float)((double)var8.aAW.x - (69.0 - var3) - 21.0);
      this.y = (float)((double)var8.aAW.y + var1) + 16.0F;
      this.aBv.h(200L);
      this.aBv.S(var7.equals(this.aBw.ee()) ? 255.0 : 0.0);
      double var13 = (double)gc.ku.a(16, ge.kI).bQ(aho.cf(this.aBw.getName())) + 8.0 + (double)this.aBw.ed().bQ(this.aBw.ec());
      GlStateManager.KH();
      RenderUtil.c(
         (double)this.x,
         (double)this.y - 5.5,
         var13 + 8.0,
         15.0,
         5.0,
         ajd.d(this.sj().k(new Vector2d(0.0, (double)this.y / 5.0)), (int)Math.min(this.aBv.tp(), var5)).darker()
      );
      int var17 = new Color(255, 255, 255, Math.min(var7.equals(this.aBw.ee()) ? 255 : 200, (int)var5)).hashCode();
      this.aBw.ed().a(this.aBw.ec(), (double)((float)((double)this.x + this.aBv.tp() / 80.0 + 3.0)), (double)this.y, var17);
      gc.ku
         .a(16, ge.kI)
         .a(
            aho.cf(this.aBw.getName()),
            (double)((float)((double)this.x + this.aBv.tp() / 80.0 + 3.0 + 4.0) + (float)gc.kw.o(17).bQ(this.aBw.ec())),
            (double)this.y,
            var17
         );
      GlStateManager.KI();
      this.aBx = var9;
   }

   public void a(float var1, float var2, int var3) {
      boolean var4 = var3 == 0;
      if (agt.c((double)(this.x - 11.0F), (double)(this.y - 5.0F), 70.0, 22.0, (double)var1, (double)var2) && var4) {
         this.v().a(this.aBw);
         this.ji = true;
      }
   }

   public void H(double var1) {
      double var5 = (double)gc.ku.a(16, ge.kI).bQ(aho.cf(this.aBw.getName())) + 8.0 + (double)this.aBw.ed().bQ(this.aBw.ec());
      RenderUtil.c(
         (double)this.x,
         (double)(this.y - 5.0F),
         var5 + 8.0,
         14.0,
         5.0,
         ajd.d(this.sj().k(new Vector2d(0.0, (double)this.y / 5.0)), (int)Math.min(this.aBv.tp(), var1)).darker()
      );
   }

   public void qp() {
      this.ji = false;
   }
}
