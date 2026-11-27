package net.minecraft.world.border;

import com.google.common.collect.Lists;
import java.util.List;
import net.minecraft.entity.Entity;
import net.minecraft.util.AxisAlignedBB;

public class c {
   private final List<b> dLL = Lists.newArrayList();
   private double diE = 0.0;
   private double diF = 0.0;
   private double dLM = 6.0E7;
   private double dLN = this.dLM;
   private long dLO;
   private long fa;
   private int dLP = 29999984;
   private double dLQ = 0.2;
   private double dLR = 5.0;
   private int diJ = 15;
   private int diK = 5;

   public boolean bm(net.minecraft.util.b var1) {
      return (double)(var1.xf() + 1) > this.axY() && (double)var1.xf() < this.aya() && (double)(var1.xj() + 1) > this.axZ() && (double)var1.xj() < this.ayb();
   }

   public boolean a(net.minecraft.world.b var1) {
      return (double)var1.avE() > this.axY() && (double)var1.avC() < this.aya() && (double)var1.avF() > this.axZ() && (double)var1.avD() < this.ayb();
   }

   public boolean w(AxisAlignedBB var1) {
      return var1.dxa > this.axY() && var1.dwX < this.aya() && var1.dxc > this.axZ() && var1.dwZ < this.ayb();
   }

   public double aE(Entity var1) {
      return this.C(var1.gW, var1.gY);
   }

   public double C(double var1, double var3) {
      double var5 = var3 - this.axZ();
      double var7 = this.ayb() - var3;
      double var9 = var1 - this.axY();
      double var11 = this.aya() - var1;
      double var13 = Math.min(var9, var11);
      var13 = Math.min(var13, var5);
      return Math.min(var13, var7);
   }

   public a axX() {
      return this.dLN < this.dLM ? a.dLH : (this.dLN > this.dLM ? a.dLG : a.dLI);
   }

   public double axY() {
      double var1 = this.getCenterX() - this.ayc() / 2.0;
      if (var1 < (double)(-this.dLP)) {
         var1 = (double)(-this.dLP);
      }

      return var1;
   }

   public double axZ() {
      double var1 = this.getCenterZ() - this.ayc() / 2.0;
      if (var1 < (double)(-this.dLP)) {
         var1 = (double)(-this.dLP);
      }

      return var1;
   }

   public double aya() {
      double var1 = this.getCenterX() + this.ayc() / 2.0;
      if (var1 > (double)this.dLP) {
         var1 = (double)this.dLP;
      }

      return var1;
   }

   public double ayb() {
      double var1 = this.getCenterZ() + this.ayc() / 2.0;
      if (var1 > (double)this.dLP) {
         var1 = (double)this.dLP;
      }

      return var1;
   }

   public double getCenterX() {
      return this.diE;
   }

   public double getCenterZ() {
      return this.diF;
   }

   public void D(double var1, double var3) {
      this.diE = var1;
      this.diF = var3;

      for (b var6 : this.ayd()) {
         var6.a(this, var1, var3);
      }
   }

   public double ayc() {
      if (this.axX() != a.dLI) {
         double var1 = (double)((float)(System.currentTimeMillis() - this.fa) / (float)(this.dLO - this.fa));
         if (var1 < 1.0) {
            return this.dLM + (this.dLN - this.dLM) * var1;
         }

         this.aQ(this.dLN);
      }

      return this.dLM;
   }

   public long getTimeUntilTarget() {
      return this.axX() != a.dLI ? this.dLO - System.currentTimeMillis() : 0L;
   }

   public double getTargetSize() {
      return this.dLN;
   }

   public void aQ(double var1) {
      this.dLM = var1;
      this.dLN = var1;
      this.dLO = System.currentTimeMillis();
      this.fa = this.dLO;

      for (b var4 : this.ayd()) {
         var4.a(this, var1);
      }
   }

   public void a(double var1, double var3, long var5) {
      this.dLM = var1;
      this.dLN = var3;
      this.fa = System.currentTimeMillis();
      this.dLO = this.fa + var5;

      for (b var8 : this.ayd()) {
         var8.a(this, var1, var3, var5);
      }
   }

   protected List<b> ayd() {
      return Lists.newArrayList(this.dLL);
   }

   public void a(b var1) {
      this.dLL.add(var1);
   }

   public void ip(int var1) {
      this.dLP = var1;
   }

   public int getSize() {
      return this.dLP;
   }

   public double aye() {
      return this.dLR;
   }

   public void aR(double var1) {
      this.dLR = var1;

      for (b var4 : this.ayd()) {
         var4.c(this, var1);
      }
   }

   public double ayf() {
      return this.dLQ;
   }

   public void aS(double var1) {
      this.dLQ = var1;

      for (b var4 : this.ayd()) {
         var4.b(this, var1);
      }
   }

   public double ayg() {
      return this.dLO == this.fa ? 0.0 : Math.abs(this.dLM - this.dLN) / (double)(this.dLO - this.fa);
   }

   public int getWarningTime() {
      return this.diJ;
   }

   public void iq(int var1) {
      this.diJ = var1;

      for (b var3 : this.ayd()) {
         var3.a(this, var1);
      }
   }

   public int getWarningDistance() {
      return this.diK;
   }

   public void ir(int var1) {
      this.diK = var1;

      for (b var3 : this.ayd()) {
         var3.b(this, var1);
      }
   }
}
