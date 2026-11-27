package net.minecraft.util;

import com.google.common.base.Objects;
import lombok.Generated;

public class Vec3i implements Comparable<Vec3i> {
   public static final Vec3i dDZ = new Vec3i(0, 0, 0);
   private int aom;
   private int aon;
   private int aUP;

   public Vec3i(int var1, int var2, int var3) {
      this.aom = var1;
      this.aon = var2;
      this.aUP = var3;
   }

   public Vec3i(double var1, double var3, double var5) {
      this(bt.aI(var1), bt.aI(var3), bt.aI(var5));
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else {
         return !(var1 instanceof Vec3i var2) ? false : this.xf() == var2.xf() && this.xg() == var2.xg() && this.xj() == var2.xj();
      }
   }

   @Override
   public int hashCode() {
      return (this.xg() + this.xj() * 31) * 31 + this.xf();
   }

   public int h(Vec3i var1) {
      return this.xg() == var1.xg() ? (this.xj() == var1.xj() ? this.xf() - var1.xf() : this.xj() - var1.xj()) : this.xg() - var1.xg();
   }

   public int xf() {
      return this.aom;
   }

   public int xg() {
      return this.aon;
   }

   public int xj() {
      return this.aUP;
   }

   public Vec3i f(Vec3i var1) {
      return new Vec3i(
         this.xg() * var1.xj() - this.xj() * var1.xg(), this.xj() * var1.xf() - this.xf() * var1.xj(), this.xf() * var1.xg() - this.xg() * var1.xf()
      );
   }

   public Vec3i D(int var1, int var2, int var3) {
      return new Vec3i(this.aom + var1, this.aon + var2, this.aUP + var3);
   }

   public Vec3i e(Vec3i var1) {
      return this.D(var1.aom, var1.aon, var1.aUP);
   }

   public double ao(double var1, double var3, double var5) {
      double var7 = (double)this.xf() - var1;
      double var9 = (double)this.xg() - var3;
      double var11 = (double)this.xj() - var5;
      return var7 * var7 + var9 * var9 + var11 * var11;
   }

   public double ap(double var1, double var3, double var5) {
      double var7 = (double)this.xf() - var1;
      double var9 = (double)this.xg() - var3;
      double var11 = (double)this.xj() - var5;
      return Math.sqrt(var7 * var7 + var9 * var9 + var11 * var11);
   }

   public double aq(double var1, double var3, double var5) {
      double var7 = (double)this.xf() + 0.5 - var1;
      double var9 = (double)this.xg() + 0.5 - var3;
      double var11 = (double)this.xj() + 0.5 - var5;
      return var7 * var7 + var9 * var9 + var11 * var11;
   }

   public double i(Vec3i var1) {
      return this.ao((double)var1.xf(), (double)var1.xg(), (double)var1.xj());
   }

   public double j(Vec3i var1) {
      return this.ap((double)var1.xf(), (double)var1.xg(), (double)var1.xj());
   }

   @Override
   public String toString() {
      return Objects.toStringHelper(this).add("x", this.xf()).add("y", this.xg()).add("z", this.xj()).toString();
   }

   @Generated
   public void aG(int var1) {
      this.aom = var1;
   }

   @Generated
   public void aH(int var1) {
      this.aon = var1;
   }

   @Generated
   public void aI(int var1) {
      this.aUP = var1;
   }
}
