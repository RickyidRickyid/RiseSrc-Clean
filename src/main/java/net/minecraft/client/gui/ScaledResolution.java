package net.minecraft.client.gui;

public class ScaledResolution {
   private final double bxC;
   private final double bxD;
   private int bxE;
   private int bxF;
   private int bxG;

   public ScaledResolution(net.minecraft.client.d var1) {
      this.bxE = var1.bjX;
      this.bxF = var1.bjY;
      this.bxG = 1;
      boolean var2 = var1.Bk();
      int var3 = var1.aLB == null ? 2 : var1.aLB.clw;
      if (var3 == 0) {
         var3 = 1000;
      }

      while (this.bxG < var3 && this.bxE / (this.bxG + 1) >= 320 && this.bxF / (this.bxG + 1) >= 240) {
         this.bxG++;
      }

      if (var2 && this.bxG % 2 != 0 && this.bxG != 1) {
         this.bxG--;
      }

      this.bxC = (double)this.bxE / (double)this.bxG;
      this.bxD = (double)this.bxF / (double)this.bxG;
      this.bxE = net.minecraft.util.bt.aL(this.bxC);
      this.bxF = net.minecraft.util.bt.aL(this.bxD);
   }

   public int getScaledWidth() {
      return this.bxE;
   }

   public int getScaledHeight() {
      return this.bxF;
   }

   public double Hc() {
      return this.bxC;
   }

   public double Hd() {
      return this.bxD;
   }

   public int getScaleFactor() {
      return this.bxG;
   }
}
