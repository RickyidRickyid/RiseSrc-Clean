package net.optifine.util;

public class d {
   private int dTU = 18;
   private int dTV = 128;
   private int dTW = 18;
   private int cGX = 0;
   private int cGY = 0;
   private int ePL = 0;
   private byte[][][] ePP = null;
   private byte[] ePQ = null;
   private int ePO = 0;

   public d(int var1, int var2, int var3) {
      this.dTU = var1;
      this.dTV = var2;
      this.dTW = var3;
      this.ePP = new byte[var1][var2][var3];
      this.aJq();
   }

   public void aJq() {
      for (int var1 = 0; var1 < this.dTU; var1++) {
         byte[][] var2 = this.ePP[var1];

         for (int var3 = 0; var3 < this.dTV; var3++) {
            byte[] var4 = var2[var3];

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

   public byte ao(int var1, int var2, int var3) {
      try {
         this.ePQ = this.ePP[var1 - this.cGX][var2 - this.cGY];
         this.ePO = var3 - this.ePL;
         return this.ePQ[this.ePO];
      } catch (ArrayIndexOutOfBoundsException var5) {
         var5.printStackTrace();
         return -1;
      }
   }

   public void d(byte var1) {
      try {
         this.ePQ[this.ePO] = var1;
      } catch (Exception var3) {
         var3.printStackTrace();
      }
   }
}
