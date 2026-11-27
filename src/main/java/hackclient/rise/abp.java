package hackclient.rise;

import java.awt.Color;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import lombok.Generated;
import org.lwjgl.input.Mouse;

public final class abp implements aeh {
   private final List<abo> aBz;
   public double aBA = 100.0;
   private double aBh;
   private double aBB;
   private boolean aBC;
   private long aBx = 0L;
   private afq animation = new afq(afr.aJQ, 300L);
   private afq aBD = new afq(afr.aJz, 300L);

   public abp() {
      this.aBz = Arrays.stream(Category.values()).map(abo::new).collect(Collectors.toList());
   }

   public void qq() {
      ClickGUI var1 = a.a.v();
      Color var2 = acg.aCE.Y((int)this.aBh);
      this.animation.h(this.aBC ? 700L : 2000L);
      this.animation.S(this.aBC ? 0.0 : -this.aBA / 1.5);
      RenderUtil.a(
         (double)var1.aAW.x, (double)var1.aAW.y, this.aBA + this.animation.tp(), (double)var1.aoq.y, (double)this.v().pW(), var2, true, false, false, true
      );
      this.aBD.h(1000L);
      this.aBD.S(var1.pK().qL() ? 255.0 : 0.0);
      RenderUtil.c(
         (double)var1.aAW.x + this.aBA + this.animation.tp(),
         (double)var1.aAW.y,
         30.0,
         (double)var1.aoq.y,
         ajd.d(Color.BLACK, (int)Math.min(this.aBD.tp(), this.aBh / 7.0)),
         new Color(0, 0, 0, 0)
      );
   }

   public void d(float var1, float var2) {
      ClickGUI var3 = a.a.v();
      long var4 = System.currentTimeMillis();
      if (this.aBx == 0L) {
         this.aBx = var4;
      }

      boolean var6 = var3.aAY.qL();
      if (this.aBC = (!Mouse.isButtonDown(0) || this.aBC)
            && agt.c((double)(var3.aAW.x - 200.0F), (double)var3.aAW.y, this.aBC ? 310.0 : 210.0, (double)var3.aoq.y, (double)var1, (double)var2)
         || !var6) {
         this.aBh = Math.min(this.aBh + (double)((var4 - this.aBx) * 2L), 255.0);
      } else {
         this.aBh = Math.max(this.aBh - (double)((float)(var4 - this.aBx) * 1.5F), 0.0);
      }

      if (agt.c((double)var3.aAW.x, (double)var3.aAW.y, this.aBB > 0.0 ? 70.0 : 10.0, (double)var3.aoq.y, (double)var1, (double)var2) && var6) {
         this.aBB = Math.min(this.aBB + (double)((var4 - this.aBx) * 2L), 255.0);
      } else {
         this.aBB = Math.max(this.aBB - (double)(var4 - this.aBx), 0.0);
      }

      this.aBx = var4;
      double var7 = 10.0;

      for (abo var10 : this.aBz) {
         var10.a(var7 += 19.5, this.aBA + this.animation.tp(), (double)((int)this.aBh), var3.aAY);
      }

      float var11 = (float)((double)(var3.aAW.getX() + 9.0F) + this.animation.tp());
      float var12 = var3.aAW.getY() + (24.75F - gc.ku.a(42, ge.kI).tZ() / 2.0F);
      gc.ku.a(32, ge.kI).a(a.b, (double)(var11 + 5.0F), (double)(var12 + 2.0F), ajd.d(Color.WHITE, (int)this.aBh).hashCode());
      gc.ku
         .a(16, ge.kI)
         .a("6.9.95", (double)(var11 + 5.0F + (float)gc.ku.a(32, ge.kI).bQ(a.b)), (double)var12, ajd.d(this.sj().sk(), (int)Math.min(this.aBh, 200.0)).getRGB());
   }

   public void ci() {
      for (abo var2 : this.aBz) {
         var2.H(this.aBh);
      }
   }

   public void b(float var1, float var2, int var3) {
      if (this.aBh > 0.0) {
         for (abo var5 : this.aBz) {
            var5.a(var1, var2, var3);
         }
      }
   }

   public void qp() {
      if (this.aBh > 0.0) {
         for (abo var2 : this.aBz) {
            var2.qp();
         }
      }
   }

   @Generated
   public boolean qr() {
      return this.aBC;
   }
}
