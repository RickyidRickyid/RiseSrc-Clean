package net.optifine.shaders;

import java.nio.IntBuffer;
import java.util.Arrays;

public class j {
   private final IntBuffer eyf;
   private final int eyg;
   private final boolean[] eyh;
   private final boolean[] eyi;

   public j(IntBuffer var1, int var2) {
      this.eyf = var1;
      this.eyg = var2;
      this.eyh = new boolean[var1.capacity()];
      this.eyi = new boolean[var1.capacity()];
   }

   public int jI(int var1) {
      return this.t(var1, this.eyh[var1]);
   }

   public int jJ(int var1) {
      return this.t(var1, !this.eyh[var1]);
   }

   private int t(int var1, boolean var2) {
      int var3 = var2 ? this.eyg : 0;
      return this.eyf.get(var3 + var1);
   }

   public void jK(int var1) {
      this.eyh[var1] = !this.eyh[var1];
      this.eyi[var1] = true;
   }

   public boolean jL(int var1) {
      return this.eyi[var1];
   }

   public void aX() {
      Arrays.fill(this.eyh, false);
      Arrays.fill(this.eyi, false);
   }
}
