package hackclient.rise;

import java.awt.Color;
import java.util.ArrayList;
import net.minecraft.client.renderer.GlStateManager;

public class au implements aeh {
   public gj cg;
   public DragValue ch;
   public afq animation = new afq(afr.aJW, 300L);
   public boolean ci;
   public ArrayList<abw> cj = new ArrayList<>();

   public au(gj var1, DragValue var2) {
      this.cg = var1;
      this.ch = var2;

      for (Value var4 : var1.getAllValues()) {
         if (var4 instanceof BooleanModeValue) {
            this.cj.add(new acc(var4));
         } else if (var4 instanceof BooleanValue) {
            this.cj.add(new abx(var4));
         } else if (var4 instanceof StringValue) {
            this.cj.add(new acf(var4));
         } else if (var4 instanceof NumberValue) {
            this.cj.add(new acd(var4));
         } else if (var4 instanceof BoundsNumberValue) {
            this.cj.add(new aby(var4));
         } else if (var4 instanceof DragValue) {
            this.cj.add(new ace(var4));
         } else if (var4 instanceof ModeValue) {
            this.cj.add(new acb(var4));
         } else if (var4 instanceof ColorValue) {
            this.cj.add(new abz(var4));
         }
      }
   }

   public void render(int var1, int var2, float var3) {
      double var4 = 100.0;
      double var6 = 100.0;
      this.animation.h(300L);
      this.animation.a(this.ci ? afr.aJP : afr.aJQ);
      this.animation.S(this.ci ? 0.0 : 1.0);
      double var8 = this.animation.tp();
      if (!(var8 <= 1.0E-4)) {
         this.b(gh.kX).c(() -> {
            GlStateManager.KH();
            GlStateManager.E(this.ch.atb.x * (1.0 - var8), (this.ch.atb.y + this.ch.aKs.y / 2.0) * (1.0 - var8), 0.0);
            GlStateManager.D(var8, var8, 1.0);
            double var10000 = this.ch.atb.x - var4 - 10.0;
            double var10001 = this.ch.atb.y + this.ch.aKs.y / 2.0 - var6 / 2.0;
            double var10004 = (double)this.sj().pW();
            this.sj();
            Color var10005 = aef.su();
            double var10006 = this.animation.tp();
            this.sj();
            RenderUtil.c(var10000, var10001, var4, var6, var10004, ajd.d(var10005, (int)(var10006 * (double)aef.su().getAlpha())));

            for (abw var8x : this.cj) {
               if (var8x.qD() != null && var8x.qD().xo() != null && var8x.qD().xo().getAsBoolean()) {
               }
            }

            GlStateManager.KI();
         });
         this.b(gh.kW).c(() -> {
            GlStateManager.KH();
            GlStateManager.E(this.ch.atb.x * (1.0 - var8), (this.ch.atb.y + this.ch.aKs.y / 2.0) * (1.0 - var8), 0.0);
            GlStateManager.D(var8, var8, 1.0);
            RenderUtil.c(this.ch.atb.x - var4 - 10.0, this.ch.atb.y + this.ch.aKs.y / 2.0 - var6 / 2.0, var4, var6, (double)this.sj().pW(), Color.BLACK);
            GlStateManager.KI();
         });
      }
   }

   public void close() {
      this.ci = true;
   }
}
