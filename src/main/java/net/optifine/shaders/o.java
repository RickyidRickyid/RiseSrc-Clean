package net.optifine.shaders;

import java.util.Iterator;
import net.minecraft.util.Vec3;

public class o implements Iterator<net.minecraft.util.b> {
   private final p eyn;
   private final net.optifine.d eyo = new net.optifine.d(0, 0, 0);
   private int eyp = 0;
   private final int eyq;
   private final int eyr;
   private final int eys;
   private static final int eyt = 0;
   private static final int eyu = 1;
   private static final int eyv = 2;

   public o(net.minecraft.util.b var1, net.minecraft.util.b var2, int var3, int var4) {
      boolean var5 = var1.xf() > var2.xf();
      boolean var6 = var1.xg() > var2.xg();
      boolean var7 = var1.xj() > var2.xj();
      var1 = this.a(var1, var5, var6, var7);
      var2 = this.a(var2, var5, var6, var7);
      this.eyq = var5 ? -1 : 1;
      this.eyr = var6 ? -1 : 1;
      this.eys = var7 ? -1 : 1;
      Vec3 var8 = new Vec3((double)(var2.xf() - var1.xf()), (double)(var2.xg() - var1.xg()), (double)(var2.xj() - var1.xj()));
      Vec3 var9 = var8.auD();
      Vec3 var10 = new Vec3(1.0, 0.0, 0.0);
      double var11 = var9.t(var10);
      double var13 = Math.abs(var11);
      Vec3 var15 = new Vec3(0.0, 1.0, 0.0);
      double var16 = var9.t(var15);
      double var18 = Math.abs(var16);
      Vec3 var20 = new Vec3(0.0, 0.0, 1.0);
      double var21 = var9.t(var20);
      double var23 = Math.abs(var21);
      if (var23 >= var18 && var23 >= var13) {
         this.eyp = 2;
         net.minecraft.util.b var35 = new net.minecraft.util.b(var1.xj(), var1.xg() - var3, var1.xf() - var4);
         net.minecraft.util.b var37 = new net.minecraft.util.b(var2.xj(), var1.xg() + var3 + 1, var1.xf() + var4 + 1);
         int var39 = var2.xj() - var1.xj();
         double var41 = (double)(var2.xg() - var1.xg()) / (1.0 * (double)var39);
         double var43 = (double)(var2.xf() - var1.xf()) / (1.0 * (double)var39);
         this.eyn = new p(var35, var37, var41, var43);
      } else if (var18 >= var13 && var18 >= var23) {
         this.eyp = 1;
         net.minecraft.util.b var34 = new net.minecraft.util.b(var1.xg(), var1.xf() - var3, var1.xj() - var4);
         net.minecraft.util.b var36 = new net.minecraft.util.b(var2.xg(), var1.xf() + var3 + 1, var1.xj() + var4 + 1);
         int var38 = var2.xg() - var1.xg();
         double var40 = (double)(var2.xf() - var1.xf()) / (1.0 * (double)var38);
         double var42 = (double)(var2.xj() - var1.xj()) / (1.0 * (double)var38);
         this.eyn = new p(var34, var36, var40, var42);
      } else {
         this.eyp = 0;
         net.minecraft.util.b var25 = new net.minecraft.util.b(var1.xf(), var1.xg() - var3, var1.xj() - var4);
         net.minecraft.util.b var26 = new net.minecraft.util.b(var2.xf(), var1.xg() + var3 + 1, var1.xj() + var4 + 1);
         int var27 = var2.xf() - var1.xf();
         double var28 = (double)(var2.xg() - var1.xg()) / (1.0 * (double)var27);
         double var30 = (double)(var2.xj() - var1.xj()) / (1.0 * (double)var27);
         this.eyn = new p(var25, var26, var28, var30);
      }
   }

   private net.minecraft.util.b a(net.minecraft.util.b var1, boolean var2, boolean var3, boolean var4) {
      if (var2) {
         var1 = new net.minecraft.util.b(-var1.xf(), var1.xg(), var1.xj());
      }

      if (var3) {
         var1 = new net.minecraft.util.b(var1.xf(), -var1.xg(), var1.xj());
      }

      if (var4) {
         var1 = new net.minecraft.util.b(var1.xf(), var1.xg(), -var1.xj());
      }

      return var1;
   }

   @Override
   public boolean hasNext() {
      return this.eyn.hasNext();
   }

   public net.minecraft.util.b aFg() {
      net.minecraft.util.b var1 = this.eyn.aFg();
      switch (this.eyp) {
         case 0:
            this.eyo.ah(var1.xf() * this.eyq, var1.xg() * this.eyr, var1.xj() * this.eys);
            return this.eyo;
         case 1:
            this.eyo.ah(var1.xg() * this.eyq, var1.xf() * this.eyr, var1.xj() * this.eys);
            return this.eyo;
         case 2:
            this.eyo.ah(var1.xj() * this.eyq, var1.xg() * this.eyr, var1.xf() * this.eys);
            return this.eyo;
         default:
            this.eyo.ah(var1.xf() * this.eyq, var1.xg() * this.eyr, var1.xj() * this.eys);
            return this.eyo;
      }
   }

   @Override
   public void remove() {
      throw new RuntimeException("Not supported");
   }

   public static void main(String[] var0) {
      net.minecraft.util.b var1 = new net.minecraft.util.b(10, 20, 30);
      net.minecraft.util.b var2 = new net.minecraft.util.b(30, 40, 20);
      o var3 = new o(var1, var2, 1, 1);

      while (var3.hasNext()) {
         net.minecraft.util.b var4 = var3.aFg();
         System.out.println(var4 + "");
      }
   }
}
