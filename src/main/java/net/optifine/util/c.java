package net.optifine.util;

public class c {
   private int dTU = 18;
   private int dTV = 128;
   private int dTW = 18;
   private int cGX = 0;
   private int cGY = 0;
   private int ePL = 0;
   private int[][][] ePM = null;
   private int[] ePN = null;
   private int ePO = 0;

   public c(int var1, int var2, int var3) {
      this.dTU = var1;
      this.dTV = var2;
      this.dTW = var3;
      this.ePM = new int[var1][var2][var3];
      this.aJq();
   }

   public void aJq() {
      for (int var1 = 0; var1 < this.dTU; var1++) {
         int[][] var2 = this.ePM[var1];

         for (int var3 = 0; var3 < this.dTV; var3++) {
            int[] var4 = var2[var3];

            for (int var5 = 0; var5 < this.dTW; var5++) {
               var4[var5] = -1;
            }
         }
      }
   }

   public void aa(int var1, int var2, int var3) {
      this.cGX = var1;
      this.cGY = var2;
      this.ePL = var3;
      this.aJq();
   }

   public int T(int var1, int var2, int var3) {
      try {
         this.ePN = this.ePM[var1 - this.cGX][var2 - this.cGY];
         this.ePO = var3 - this.ePL;
         return this.ePN[this.ePO];
      } catch (ArrayIndexOutOfBoundsException var5) {
         var5.printStackTrace();
         return -1;
      }
   }

   public void ks(int var1) {
      try {
         this.ePN[this.ePO] = var1;
      } catch (Exception var3) {
         var3.printStackTrace();
      }
   }
}
