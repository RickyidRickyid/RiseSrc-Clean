package net.optifine.shaders;

import java.util.Iterator;
import java.util.NoSuchElementException;

public class p implements Iterator<net.minecraft.util.b> {
   private final double eyw;
   private final double eyx;
   private final int eyy;
   private final int eyz;
   private double eyA;
   private double eyB;
   private double eyC;
   private double eyD;
   private int eyE;
   private double eyF;
   private double eyG;
   private final net.optifine.d eyH = new net.optifine.d(0, 0, 0);
   private boolean eyI = false;

   public p(net.minecraft.util.b var1, net.minecraft.util.b var2, double var3, double var5) {
      this.eyw = var3;
      this.eyx = var5;
      this.eyy = var1.xf();
      this.eyz = var2.xf();
      this.eyA = (double)var1.xg();
      this.eyB = (double)var2.xg() - 0.5;
      this.eyC = (double)var1.xj();
      this.eyD = (double)var2.xj() - 0.5;
      this.eyE = this.eyy;
      this.eyF = this.eyA;
      this.eyG = this.eyC;
      this.eyI = this.eyE < this.eyz && this.eyF < this.eyB && this.eyG < this.eyD;
   }

   @Override
   public boolean hasNext() {
      return this.eyI;
   }

   public net.minecraft.util.b aFg() {
      if (!this.eyI) {
         throw new NoSuchElementException();
      } else {
         this.eyH.as((double)this.eyE, this.eyF, this.eyG);
         this.aFh();
         this.eyI = this.eyE < this.eyz && this.eyF < this.eyB && this.eyG < this.eyD;
         return this.eyH;
      }
   }

   private void aFh() {
      this.eyG++;
      if (this.eyG >= this.eyD) {
         this.eyG = this.eyC;
         this.eyF++;
         if (this.eyF >= this.eyB) {
            this.eyF = this.eyA;
            this.eyA = this.eyA + this.eyw;
            this.eyB = this.eyB + this.eyw;
            this.eyF = this.eyA;
            this.eyC = this.eyC + this.eyx;
            this.eyD = this.eyD + this.eyx;
            this.eyG = this.eyC;
            this.eyE++;
            if (this.eyE >= this.eyz) {
            }
         }
      }
   }

   @Override
   public void remove() {
      throw new RuntimeException("Not implemented");
   }

   public static void main(String[] var0) {
      net.minecraft.util.b var1 = new net.minecraft.util.b(-2, 10, 20);
      net.minecraft.util.b var2 = new net.minecraft.util.b(2, 12, 22);
      double var3 = -0.5;
      double var5 = 0.5;
      p var7 = new p(var1, var2, -0.5, 0.5);
      System.out.println("Start: " + var1 + ", end: " + var2 + ", yDelta: -0.5, zDelta: 0.5");

      while (var7.hasNext()) {
         net.minecraft.util.b var8 = var7.aFg();
         System.out.println(var8 + "");
      }
   }
}
