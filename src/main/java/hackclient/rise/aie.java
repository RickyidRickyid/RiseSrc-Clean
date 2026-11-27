package hackclient.rise;

import net.minecraft.util.Vec3i;

public class aie {
   private final int aRq;
   private final int aRr;
   private boolean[][][] aRs;
   public final Vec3i aRt;

   public aie(int var1, Vec3i var2) {
      this.aRq = var1;
      this.aRt = var2;
      this.aRr = this.aRq * 2 + 2;
      this.aX();
   }

   public void a(aig var1) {
      this.h(var1.xf(), var1.xg(), var1.xj());
   }

   public void aX() {
      this.aRs = new boolean[this.aRr][this.aRr][this.aRr];
   }

   public void h(int var1, int var2, int var3) {
      var1 -= this.aRt.xf();
      var2 -= this.aRt.xg();
      var3 -= this.aRt.xj();
      this.k(var1, var2, var3);
      this.aRs[var1 + this.aRq][var2 + this.aRq][var3 + this.aRq] = true;
   }

   public void i(int var1, int var2, int var3) {
      var1 -= this.aRt.xf();
      var2 -= this.aRt.xg();
      var3 -= this.aRt.xj();
      this.k(var1, var2, var3);
      this.aRs[var1 + this.aRq][var2 + this.aRq][var3 + this.aRq] = false;
   }

   public boolean b(aig var1) {
      return this.j(var1.xf(), var1.xg(), var1.xj());
   }

   public boolean j(int var1, int var2, int var3) {
      var1 -= this.aRt.xf();
      var2 -= this.aRt.xg();
      var3 -= this.aRt.xj();
      this.k(var1, var2, var3);
      return this.aRs[var1 + this.aRq][var2 + this.aRq][var3 + this.aRq];
   }

   public void k(int var1, int var2, int var3) {
      if (Math.abs(var1) > this.aRq || Math.abs(var2) > this.aRq || Math.abs(var3) > this.aRq) {
         System.out.println("Outside of size, " + var1 + " " + var2 + " " + var3);
      }
   }
}
