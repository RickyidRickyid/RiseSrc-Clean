package net.minecraft.village;

import net.minecraft.util.ao;

public class f {
   private final net.minecraft.util.b dEJ;
   private final net.minecraft.util.b dEK;
   private final ao dEL;
   private int dEM;
   private boolean dEN;
   private int dEO;

   public f(net.minecraft.util.b var1, int var2, int var3, int var4) {
      this(var1, aL(var2, var3), var4);
   }

   private static ao aL(int var0, int var1) {
      return var0 < 0 ? ao.dzK : (var0 > 0 ? ao.dzL : (var1 < 0 ? ao.dzI : ao.dzJ));
   }

   public f(net.minecraft.util.b var1, ao var2, int var3) {
      this.dEJ = var1;
      this.dEL = var2;
      this.dEK = var1.d(var2, 2);
      this.dEM = var3;
   }

   public int I(int var1, int var2, int var3) {
      return (int)this.dEJ.ao((double)var1, (double)var2, (double)var3);
   }

   public int aB(net.minecraft.util.b var1) {
      return (int)var1.i(this.avr());
   }

   public int aC(net.minecraft.util.b var1) {
      return (int)this.dEK.i(var1);
   }

   public boolean aD(net.minecraft.util.b var1) {
      int var2 = var1.xf() - this.dEJ.xf();
      int var3 = var1.xj() - this.dEJ.xg();
      return var2 * this.dEL.att() + var3 * this.dEL.atv() >= 0;
   }

   public void avo() {
      this.dEO = 0;
   }

   public void avp() {
      this.dEO++;
   }

   public int avq() {
      return this.dEO;
   }

   public net.minecraft.util.b avr() {
      return this.dEJ;
   }

   public net.minecraft.util.b avs() {
      return this.dEK;
   }

   public int avt() {
      return this.dEL.att() * 2;
   }

   public int avu() {
      return this.dEL.atv() * 2;
   }

   public int avv() {
      return this.dEM;
   }

   public void hZ(int var1) {
      this.dEM = var1;
   }

   public boolean avw() {
      return this.dEN;
   }

   public void cs(boolean var1) {
      this.dEN = var1;
   }
}
