package net.minecraft.util;

import hackclient.rise.Vector3d;
import net.minecraft.entity.Entity;

public class b extends Vec3i {
   public static final b dxd = new b(0, 0, 0);
   private static final int dxe = 1 + bt.hR(bt.hO(30000000));
   private static final int dxf = dxe;
   private static final int dxg = 64 - dxe - dxf;
   private static final int dxh = 0 + dxf;
   private static final int dxi = dxh + dxg;
   private static final long dxj = (1L << dxe) - 1L;
   private static final long dxk = (1L << dxg) - 1L;
   private static final long dxl = (1L << dxf) - 1L;

   public b(int var1, int var2, int var3) {
      super(var1, var2, var3);
   }

   public b(double var1, double var3, double var5) {
      super(var1, var3, var5);
   }

   public b(Entity var1) {
      this(var1.gW, var1.gX, var1.gY);
   }

   public b(Vec3 var1) {
      this(var1.dDW, var1.dDX, var1.dDY);
   }

   public b(Vec3i var1) {
      this(var1.xf(), var1.xg(), var1.xj());
   }

   public b ai(double var1, double var3, double var5) {
      return var1 == 0.0 && var3 == 0.0 && var5 == 0.0 ? this : new b((double)this.xf() + var1, (double)this.xg() + var3, (double)this.xj() + var5);
   }

   public b C(int var1, int var2, int var3) {
      return var1 == 0 && var2 == 0 && var3 == 0 ? this : new b(this.xf() + var1, this.xg() + var2, this.xj() + var3);
   }

   public b b(Vec3i var1) {
      return var1.xf() == 0 && var1.xg() == 0 && var1.xj() == 0 ? this : new b(this.xf() + var1.xf(), this.xg() + var1.xg(), this.xj() + var1.xj());
   }

   public b c(Vec3i var1) {
      return var1.xf() == 0 && var1.xg() == 0 && var1.xj() == 0 ? this : new b(this.xf() - var1.xf(), this.xg() - var1.xg(), this.xj() - var1.xj());
   }

   public b arJ() {
      return this.hq(1);
   }

   public b hq(int var1) {
      return this.d(ao.dzH, var1);
   }

   public b arK() {
      return this.hr(1);
   }

   public b hr(int var1) {
      return this.d(ao.dzG, var1);
   }

   public b arL() {
      return this.hs(1);
   }

   public b hs(int var1) {
      return this.d(ao.dzI, var1);
   }

   public b arM() {
      return this.ht(1);
   }

   public b ht(int var1) {
      return this.d(ao.dzJ, var1);
   }

   public b arN() {
      return this.hu(1);
   }

   public b hu(int var1) {
      return this.d(ao.dzK, var1);
   }

   public b arO() {
      return this.hv(1);
   }

   public b hv(int var1) {
      return this.d(ao.dzL, var1);
   }

   public b x(ao var1) {
      return this.d(var1, 1);
   }

   public b d(ao var1, int var2) {
      return var2 == 0 ? this : new b(this.xf() + var1.att() * var2, this.xg() + var1.atu() * var2, this.xj() + var1.atv() * var2);
   }

   public b d(Vec3i var1) {
      return new b(this.xg() * var1.xj() - this.xj() * var1.xg(), this.xj() * var1.xf() - this.xf() * var1.xj(), this.xf() * var1.xg() - this.xg() * var1.xf());
   }

   public long arP() {
      return ((long)this.xf() & dxj) << dxi | ((long)this.xg() & dxk) << dxh | ((long)this.xj() & dxl) << 0;
   }

   public static b x(long var0) {
      int var2 = (int)(var0 << 64 - dxi - dxe >> 64 - dxe);
      int var3 = (int)(var0 << 64 - dxh - dxg >> 64 - dxg);
      int var4 = (int)(var0 << 64 - dxf >> 64 - dxf);
      return new b(var2, var3, var4);
   }

   public boolean h(Vector3d var1) {
      return Math.floor(var1.getX()) == (double)this.xf() && Math.floor(var1.getY()) == (double)this.xg() && Math.floor(var1.getZ()) == (double)this.xj();
   }

   public static Iterable<b> b(b var0, b var1) {
      b var2 = new b(Math.min(var0.xf(), var1.xf()), Math.min(var0.xg(), var1.xg()), Math.min(var0.xj(), var1.xj()));
      b var3 = new b(Math.max(var0.xf(), var1.xf()), Math.max(var0.xg(), var1.xg()), Math.max(var0.xj(), var1.xj()));
      return new c(var2, var3);
   }

   public static Iterable<g> c(b var0, b var1) {
      b var2 = new b(Math.min(var0.xf(), var1.xf()), Math.min(var0.xg(), var1.xg()), Math.min(var0.xj(), var1.xj()));
      b var3 = new b(Math.max(var0.xf(), var1.xf()), Math.max(var0.xg(), var1.xg()), Math.max(var0.xj(), var1.xj()));
      return new e(var2, var3);
   }
}
