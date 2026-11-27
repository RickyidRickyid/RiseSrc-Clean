package net.minecraft.world.gen.structure;

import com.google.common.base.Objects;
import net.minecraft.util.Vec3i;

public class w {
   public int dTR;
   public int dTS;
   public int dTT;
   public int dTU;
   public int dTV;
   public int dTW;

   public w() {
   }

   public w(int[] var1) {
      if (var1.length == 6) {
         this.dTR = var1[0];
         this.dTS = var1[1];
         this.dTT = var1[2];
         this.dTU = var1[3];
         this.dTV = var1[4];
         this.dTW = var1[5];
      }
   }

   public static w azv() {
      return new w(Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static w a(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, net.minecraft.util.ao var9) {
      switch (var9) {
         case dzI:
            return new w(var0 + var3, var1 + var4, var2 - var8 + 1 + var5, var0 + var6 - 1 + var3, var1 + var7 - 1 + var4, var2 + var5);
         case dzJ:
            return new w(var0 + var3, var1 + var4, var2 + var5, var0 + var6 - 1 + var3, var1 + var7 - 1 + var4, var2 + var8 - 1 + var5);
         case dzK:
            return new w(var0 - var8 + 1 + var5, var1 + var4, var2 + var3, var0 + var5, var1 + var7 - 1 + var4, var2 + var6 - 1 + var3);
         case dzL:
            return new w(var0 + var5, var1 + var4, var2 + var3, var0 + var8 - 1 + var5, var1 + var7 - 1 + var4, var2 + var6 - 1 + var3);
         default:
            return new w(var0 + var3, var1 + var4, var2 + var5, var0 + var6 - 1 + var3, var1 + var7 - 1 + var4, var2 + var8 - 1 + var5);
      }
   }

   public static w i(int var0, int var1, int var2, int var3, int var4, int var5) {
      return new w(Math.min(var0, var3), Math.min(var1, var4), Math.min(var2, var5), Math.max(var0, var3), Math.max(var1, var4), Math.max(var2, var5));
   }

   public w(w var1) {
      this.dTR = var1.dTR;
      this.dTS = var1.dTS;
      this.dTT = var1.dTT;
      this.dTU = var1.dTU;
      this.dTV = var1.dTV;
      this.dTW = var1.dTW;
   }

   public w(int var1, int var2, int var3, int var4, int var5, int var6) {
      this.dTR = var1;
      this.dTS = var2;
      this.dTT = var3;
      this.dTU = var4;
      this.dTV = var5;
      this.dTW = var6;
   }

   public w(Vec3i var1, Vec3i var2) {
      this.dTR = Math.min(var1.xf(), var2.xf());
      this.dTS = Math.min(var1.xg(), var2.xg());
      this.dTT = Math.min(var1.xj(), var2.xj());
      this.dTU = Math.max(var1.xf(), var2.xf());
      this.dTV = Math.max(var1.xg(), var2.xg());
      this.dTW = Math.max(var1.xj(), var2.xj());
   }

   public w(int var1, int var2, int var3, int var4) {
      this.dTR = var1;
      this.dTT = var2;
      this.dTU = var3;
      this.dTW = var4;
      this.dTS = 1;
      this.dTV = 512;
   }

   public boolean b(w var1) {
      return this.dTU >= var1.dTR && this.dTR <= var1.dTU && this.dTW >= var1.dTT && this.dTT <= var1.dTW && this.dTV >= var1.dTS && this.dTS <= var1.dTV;
   }

   public boolean G(int var1, int var2, int var3, int var4) {
      return this.dTU >= var1 && this.dTR <= var3 && this.dTW >= var2 && this.dTT <= var4;
   }

   public void c(w var1) {
      this.dTR = Math.min(this.dTR, var1.dTR);
      this.dTS = Math.min(this.dTS, var1.dTS);
      this.dTT = Math.min(this.dTT, var1.dTT);
      this.dTU = Math.max(this.dTU, var1.dTU);
      this.dTV = Math.max(this.dTV, var1.dTV);
      this.dTW = Math.max(this.dTW, var1.dTW);
   }

   public void ad(int var1, int var2, int var3) {
      this.dTR += var1;
      this.dTS += var2;
      this.dTT += var3;
      this.dTU += var1;
      this.dTV += var2;
      this.dTW += var3;
   }

   public boolean k(Vec3i var1) {
      return var1.xf() >= this.dTR && var1.xf() <= this.dTU && var1.xj() >= this.dTT && var1.xj() <= this.dTW && var1.xg() >= this.dTS && var1.xg() <= this.dTV;
   }

   public Vec3i azw() {
      return new Vec3i(this.dTU - this.dTR, this.dTV - this.dTS, this.dTW - this.dTT);
   }

   public int azx() {
      return this.dTU - this.dTR + 1;
   }

   public int azy() {
      return this.dTV - this.dTS + 1;
   }

   public int azz() {
      return this.dTW - this.dTT + 1;
   }

   public Vec3i azA() {
      return new net.minecraft.util.b(
         this.dTR + (this.dTU - this.dTR + 1) / 2, this.dTS + (this.dTV - this.dTS + 1) / 2, this.dTT + (this.dTW - this.dTT + 1) / 2
      );
   }

   @Override
   public String toString() {
      return Objects.toStringHelper(this)
         .add("x0", this.dTR)
         .add("y0", this.dTS)
         .add("z0", this.dTT)
         .add("x1", this.dTU)
         .add("y1", this.dTV)
         .add("z1", this.dTW)
         .toString();
   }

   public net.minecraft.nbt.u azB() {
      return new net.minecraft.nbt.u(new int[]{this.dTR, this.dTS, this.dTT, this.dTU, this.dTV, this.dTW});
   }
}
