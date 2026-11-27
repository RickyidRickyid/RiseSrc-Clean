package net.optifine.shaders.uniform;

import java.util.Arrays;
import net.optifine.shaders.ah;
import org.lwjgl.opengl.ARBShaderObjects;

public abstract class n {
   private final String eNQ;
   private int cqA = 0;
   private int[] eNR = new int[]{-1};
   private static final int eNS = -1;
   private static final int eNT = Integer.MIN_VALUE;

   public n(String var1) {
      this.eNQ = var1;
   }

   public void kp(int var1) {
      if (this.cqA != var1) {
         this.cqA = var1;
         this.aJz();
         this.kq(var1);
      }
   }

   private void aJz() {
      if (this.cqA >= this.eNR.length) {
         int[] var1 = new int[this.cqA * 2];
         Arrays.fill(var1, Integer.MIN_VALUE);
         System.arraycopy(this.eNR, 0, var1, 0, this.eNR.length);
         this.eNR = var1;
      }
   }

   protected abstract void kq(int var1);

   public String getName() {
      return this.eNQ;
   }

   public int Sw() {
      return this.cqA;
   }

   public int aJA() {
      if (this.cqA <= 0) {
         return -1;
      } else {
         int var1 = this.eNR[this.cqA];
         if (var1 == Integer.MIN_VALUE) {
            var1 = ARBShaderObjects.glGetUniformLocationARB(this.cqA, this.eNQ);
            this.eNR[this.cqA] = var1;
         }

         return var1;
      }
   }

   public boolean aJB() {
      return this.aJA() >= 0;
   }

   public void disable() {
      this.eNR[this.cqA] = -1;
   }

   public void aX() {
      this.cqA = 0;
      this.eNR = new int[]{-1};
      this.aIk();
   }

   protected abstract void aIk();

   protected void aJC() {
      if (ah.iS(this.eNQ) != 0) {
         this.disable();
      }
   }

   @Override
   public String toString() {
      return this.eNQ;
   }
}
