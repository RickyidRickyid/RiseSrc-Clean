package hackclient.rise;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Objects;

public class acq implements ach, aeh {
   private final ArrayList<abu> aDh = new ArrayList<>();
   private ArrayList<abu> aDi = new ArrayList<>();
   private final ArrayList<abv> aDj = new ArrayList<>();
   private final agu aDk = new agu();
   private abv aDl = null;

   public acq() {
      for (aef var4 : aef.values()) {
         this.aDh.add(new abu(var4));
      }

      for (aeg var8 : aeg.values()) {
         this.aDj.add(new abv(var8));
      }
   }

   @Override
   public void b(int var1, int var2, float var3) {
      this.aDk.ri();
      double var4 = Math.ceil((double)this.aDi.size() / 3.0);
      this.aDk.X(-57.0 * Math.max(0.0, var4 - 3.0));
      double var6 = 7.0;
      double var8 = (double)(this.v().pH().getX() + this.v().pI().getX() - 4.0F);
      double var10 = (double)this.v().pH().getY() + var6;
      this.aDk.a(new Vector2d(var8, var10), (double)this.v().aoq.y - var6 * 2.0);
      Vector2f var12 = this.v().pH();
      Vector2f var13 = this.v().pI();
      double var14 = this.v().pJ().aBA;
      double var16 = (double)(var12.getY() + 44.0F) + this.aDk.un();
      double var18 = ((double)var13.getX() - var14 - 29.0) / 3.0;
      double var20 = ((double)var13.getX() - var14 - 43.0) / 5.0;
      gc.ku
         .a(16, ge.kI)
         .d(
            aho.cf("ui.themes.text"),
            (double)(var12.getX() + var13.getX() - 20.0F),
            (double)(var12.getY() + 20.0F) + this.aDk.un(),
            new Color(255, 255, 255, 128).getRGB()
         );

      for (int var22 = 0; var22 < this.aDj.size(); var22++) {
         abv var23 = this.aDj.get(var22);
         var23.a(
            (double)var12.getX() + var14 + 7.0 + (7.0 + var20) * (double)(var22 % 5),
            var16 + Math.floor((double)var22 / 5.0) * 24.0,
            var20,
            this.aDl != null && this.aDl.equals(var23)
         );
         var23.qB().S(this.aDl != null && !this.aDl.equals(var23) ? 0.0 : 1.0);
         var23.qC().S(Objects.equals(this.aDl, var23) ? 1.0 : 0.0);
      }

      for (int var24 = 0; var24 < this.aDi.size(); var24++) {
         abu var26 = this.aDi.get(var24);
         var26.qx().S((double)var12.getX() + var14 + 7.0 + (7.0 + var18) * (double)(var24 % 3));
         var26.qy().S((double)(var12.getY() + 44.0F) + Math.floor((double)var24 / 3.0) * 57.0 + 60.0);
      }

      for (abu var27 : this.aDh) {
         if (var27.qa().tp() > 0.0) {
            var27.k(this.aDk.un(), var18);
         }

         var27.qa().S(this.aDi.contains(var27) ? 255.0 : 0.0);
      }
   }

   @Override
   public void f(int var1, int var2, int var3) {
      if (var3 <= 0) {
         for (abu var5 : this.aDi) {
            if (agt.c(var5.qw().getX(), var5.qw().getY(), var5.qw().getZ(), 50.0, (double)var1, (double)var2)) {
               a.a.k().a(var5.qv());
            }
         }

         for (abv var7 : this.aDj) {
            if (agt.c(var7.qw().getX(), var7.qw().getY(), var7.qw().getZ(), 17.0, (double)var1, (double)var2)) {
               if (this.aDl == var7) {
                  this.aDl = null;
               } else {
                  this.aDl = var7;
               }

               this.rg();
            }
         }
      }
   }

   private void rg() {
      this.aDi.clear();
      if (this.aDl == null) {
         this.aDi = new ArrayList<>(this.aDh);
         this.aDi.forEach(var0 -> var0.qa().S(255.0));
      } else {
         for (abu var2 : this.aDh) {
            if (var2.qv().ss().contains(this.aDl.qA())) {
               this.aDi.add(var2);
               var2.qa().S(255.0);
            }
         }
      }
   }

   @Override
   public void aT() {
      this.aDh.forEach(var0 -> var0.qa().V(255.0));
      this.aDi = new ArrayList<>(this.aDh);
      this.aDl = null;
      this.aDk.aX();
      this.rh();
   }

   public void rh() {
      Vector2f var1 = this.v().pH();
      Vector2f var2 = this.v().pI();
      double var3 = this.v().pJ().aBA;
      double var5 = ((double)var2.getX() - var3 - 29.0) / 3.0;

      for (int var7 = 0; var7 < this.aDi.size(); var7++) {
         abu var8 = this.aDi.get(var7);
         var8.qx().V((double)var1.getX() + var3 + 7.0 + (7.0 + var5) * (double)(var7 % 3));
         var8.qy().V((double)(var1.getY() + 44.0F) + Math.floor((double)var7 / 3.0) * 57.0 + 60.0);
      }
   }
}
