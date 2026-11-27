package net.optifine;

public enum c {
   dYq(net.minecraft.util.ao.dzG),
   dYr(net.minecraft.util.ao.dzH),
   dYs(net.minecraft.util.ao.dzI),
   dYt(net.minecraft.util.ao.dzJ),
   dYu(net.minecraft.util.ao.dzK),
   dYv(net.minecraft.util.ao.dzL),
   dYw(net.minecraft.util.ao.dzI, net.minecraft.util.ao.dzK),
   dYx(net.minecraft.util.ao.dzI, net.minecraft.util.ao.dzL),
   dYy(net.minecraft.util.ao.dzJ, net.minecraft.util.ao.dzK),
   dYz(net.minecraft.util.ao.dzJ, net.minecraft.util.ao.dzL),
   dYA(net.minecraft.util.ao.dzG, net.minecraft.util.ao.dzI),
   dYB(net.minecraft.util.ao.dzG, net.minecraft.util.ao.dzJ),
   dYC(net.minecraft.util.ao.dzH, net.minecraft.util.ao.dzI),
   dYD(net.minecraft.util.ao.dzH, net.minecraft.util.ao.dzJ),
   dYE(net.minecraft.util.ao.dzG, net.minecraft.util.ao.dzK),
   dYF(net.minecraft.util.ao.dzG, net.minecraft.util.ao.dzL),
   dYG(net.minecraft.util.ao.dzH, net.minecraft.util.ao.dzK),
   dYH(net.minecraft.util.ao.dzH, net.minecraft.util.ao.dzL);

   private final net.minecraft.util.ao dYI;
   private net.minecraft.util.ao dYJ;

   private c(net.minecraft.util.ao var3) {
      this.dYI = var3;
   }

   private c(net.minecraft.util.ao var3, net.minecraft.util.ao var4) {
      this.dYI = var3;
      this.dYJ = var4;
   }

   public net.minecraft.util.ao aAO() {
      return this.dYI;
   }

   public net.minecraft.util.ao aAP() {
      return this.dYJ;
   }

   net.minecraft.util.b by(net.minecraft.util.b var1) {
      var1 = var1.d(this.dYI, 1);
      if (this.dYJ != null) {
         var1 = var1.d(this.dYJ, 1);
      }

      return var1;
   }

   public int aAQ() {
      int var1 = this.dYI.att();
      if (this.dYJ != null) {
         var1 += this.dYJ.att();
      }

      return var1;
   }

   public int aAR() {
      int var1 = this.dYI.atu();
      if (this.dYJ != null) {
         var1 += this.dYJ.atu();
      }

      return var1;
   }

   public int aAS() {
      int var1 = this.dYI.atv();
      if (this.dYJ != null) {
         var1 += this.dYJ.atv();
      }

      return var1;
   }

   public boolean yX() {
      return this.dYJ != null;
   }
}
