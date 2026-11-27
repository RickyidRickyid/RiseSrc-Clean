package net.minecraft.pathfinding;

public class a {
   private h[] djj = new h[1024];
   private int anw;

   public h a(h var1) {
      if (var1.Hq >= 0) {
         throw new IllegalStateException("OW KNOWS!");
      } else {
         if (this.anw == this.djj.length) {
            h[] var2 = new h[this.anw << 1];
            System.arraycopy(this.djj, 0, var2, 0, this.anw);
            this.djj = var2;
         }

         this.djj[this.anw] = var1;
         var1.Hq = this.anw;
         this.gE(this.anw++);
         return var1;
      }
   }

   public void ajk() {
      this.anw = 0;
   }

   public h ajl() {
      h var1 = this.djj[0];
      this.djj[0] = this.djj[--this.anw];
      this.djj[this.anw] = null;
      if (this.anw > 0) {
         this.gF(0);
      }

      var1.Hq = -1;
      return var1;
   }

   public void a(h var1, float var2) {
      float var3 = var1.djG;
      var1.djG = var2;
      if (var2 < var3) {
         this.gE(var1.Hq);
      } else {
         this.gF(var1.Hq);
      }
   }

   private void gE(int var1) {
      h var2 = this.djj[var1];
      float var4 = var2.djG;

      while (var1 > 0) {
         int var3 = var1 - 1 >> 1;
         h var5 = this.djj[var3];
         if (var4 >= var5.djG) {
            break;
         }

         this.djj[var1] = var5;
         var5.Hq = var1;
         var1 = var3;
      }

      this.djj[var1] = var2;
      var2.Hq = var1;
   }

   private void gF(int var1) {
      h var2 = this.djj[var1];
      float var3 = var2.djG;

      while (true) {
         int var4 = 1 + (var1 << 1);
         int var5 = var4 + 1;
         if (var4 >= this.anw) {
            break;
         }

         h var6 = this.djj[var4];
         float var7 = var6.djG;
         h var8;
         float var9;
         if (var5 >= this.anw) {
            var8 = null;
            var9 = Float.POSITIVE_INFINITY;
         } else {
            var8 = this.djj[var5];
            var9 = var8.djG;
         }

         if (var7 < var9) {
            if (var7 >= var3) {
               break;
            }

            this.djj[var1] = var6;
            var6.Hq = var1;
            var1 = var4;
         } else {
            if (var9 >= var3) {
               break;
            }

            this.djj[var1] = var8;
            var8.Hq = var1;
            var1 = var5;
         }
      }

      this.djj[var1] = var2;
      var2.Hq = var1;
   }

   public boolean ajm() {
      return this.anw == 0;
   }
}
