package net.optifine.expr;

import java.util.ArrayList;
import java.util.Arrays;

public class t implements r {
   private final f[] emw;
   private final f[] emx;
   private final f[] emy;
   private int emz = Integer.MAX_VALUE;
   private static final f[] emA = new f[0];

   public t() {
      this(null, null, null);
   }

   public t(f[] var1, f[] var2, f[] var3) {
      this(var1, var2, var3, Integer.MAX_VALUE);
   }

   public t(f[] var1, f[] var2, f[] var3, int var4) {
      this.emw = a(var1);
      this.emx = a(var2);
      this.emy = a(var3);
      this.emz = var4;
   }

   private static f[] a(f[] var0) {
      return var0 == null ? emA : var0;
   }

   public f[] aDn() {
      return this.emw;
   }

   public f[] aDo() {
      return this.emx;
   }

   public f[] aDp() {
      return this.emy;
   }

   public int aDq() {
      return this.emw == null ? 0 : this.emw.length;
   }

   @Override
   public f[] b(l[] var1) {
      int var2 = this.emw.length + this.emy.length;
      int var3 = var1.length - var2;
      int var4 = 0;

      for (int var5 = 0; var5 + this.emx.length <= var3 && var2 + var5 + this.emx.length <= this.emz; var5 += this.emx.length) {
         var4++;
      }

      ArrayList var7 = new ArrayList<>(Arrays.asList(this.emw));

      for (int var6 = 0; var6 < var4; var6++) {
         var7.addAll(Arrays.asList(this.emx));
      }

      var7.addAll(Arrays.asList(this.emy));
      return var7.toArray(new f[var7.size()]);
   }

   public t b(f... var1) {
      return new t(var1, this.emx, this.emy);
   }

   public t c(f... var1) {
      return new t(this.emw, var1, this.emy);
   }

   public t d(f... var1) {
      return new t(this.emw, this.emx, var1);
   }

   public t jx(int var1) {
      return new t(this.emw, this.emx, this.emy, var1);
   }
}
