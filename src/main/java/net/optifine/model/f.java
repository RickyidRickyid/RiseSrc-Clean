package net.optifine.model;

import net.minecraft.util.ao;

public class f {
   private float eoN = Float.MAX_VALUE;
   private float eoO = Float.MAX_VALUE;
   private float eoP = Float.MAX_VALUE;
   private float eoQ = -Float.MAX_VALUE;
   private float eoR = -Float.MAX_VALUE;
   private float eoS = -Float.MAX_VALUE;

   public f(int[] var1) {
      int var2 = var1.length / 4;

      for (int var3 = 0; var3 < 4; var3++) {
         int var4 = var3 * var2;
         float var5 = Float.intBitsToFloat(var1[var4 + 0]);
         float var6 = Float.intBitsToFloat(var1[var4 + 1]);
         float var7 = Float.intBitsToFloat(var1[var4 + 2]);
         if (this.eoN > var5) {
            this.eoN = var5;
         }

         if (this.eoO > var6) {
            this.eoO = var6;
         }

         if (this.eoP > var7) {
            this.eoP = var7;
         }

         if (this.eoQ < var5) {
            this.eoQ = var5;
         }

         if (this.eoR < var6) {
            this.eoR = var6;
         }

         if (this.eoS < var7) {
            this.eoS = var7;
         }
      }
   }

   public float aDT() {
      return this.eoN;
   }

   public float aDU() {
      return this.eoO;
   }

   public float aDV() {
      return this.eoP;
   }

   public float aDW() {
      return this.eoQ;
   }

   public float aDX() {
      return this.eoR;
   }

   public float aDY() {
      return this.eoS;
   }

   public boolean C(ao var1) {
      float var2;
      float var3;
      float var4;
      switch (var1) {
         case dzG:
            var2 = this.aDU();
            var3 = this.aDX();
            var4 = 0.0F;
            break;
         case dzH:
            var2 = this.aDU();
            var3 = this.aDX();
            var4 = 1.0F;
            break;
         case dzI:
            var2 = this.aDV();
            var3 = this.aDY();
            var4 = 0.0F;
            break;
         case dzJ:
            var2 = this.aDV();
            var3 = this.aDY();
            var4 = 1.0F;
            break;
         case dzK:
            var2 = this.aDT();
            var3 = this.aDW();
            var4 = 0.0F;
            break;
         case dzL:
            var2 = this.aDT();
            var3 = this.aDW();
            var4 = 1.0F;
            break;
         default:
            return false;
      }

      return var2 == var4 && var3 == var4;
   }

   public boolean D(ao var1) {
      float var2;
      float var3;
      float var4;
      float var5;
      switch (var1) {
         case dzG:
         case dzH:
            var2 = this.aDT();
            var3 = this.aDW();
            var4 = this.aDV();
            var5 = this.aDY();
            break;
         case dzI:
         case dzJ:
            var2 = this.aDT();
            var3 = this.aDW();
            var4 = this.aDU();
            var5 = this.aDX();
            break;
         case dzK:
         case dzL:
            var2 = this.aDU();
            var3 = this.aDX();
            var4 = this.aDV();
            var5 = this.aDY();
            break;
         default:
            return false;
      }

      return var2 == 0.0F && var3 == 1.0F && var4 == 0.0F && var5 == 1.0F;
   }
}
