package hackclient.rise;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Arrays;
import lombok.Generated;

public final class acp implements ach, aeh {
   public final agw aDf = new agw(new Vector2d(200.0, 200.0), gc.ku.a(20, ge.kI), Color.WHITE, agv.aMw, aho.cf("ui.search.text"), 150.0F);
   private final rip.vantage.commons.util.time.a aDg = new rip.vantage.commons.util.time.a();
   public agu scrollUtil = new agu();
   public ArrayList<abn> aCP = new ArrayList<>();
   private double aBh = 255.0;
   private double aCQ;
   private double aCR;
   private boolean aDc;

   @Override
   public void b(int var1, int var2, float var3) {
      ClickGUI var4 = this.v();
      if (this.scrollUtil.um() < 0.0) {
         this.aBh = this.aBh - (double)(this.aDg.aLy() * 4L);
      } else {
         this.aBh = this.aBh + (double)(this.aDg.aLy() * 4L);
      }

      this.aBh = Math.min(Math.max(0.0, this.aBh), 255.0);
      this.aDf.b(ajd.d(acg.aCF.qG(), (int)this.aBh));
      Vector2d var5 = new Vector2d(
         (double)var4.aAW.x + var4.aAX.aBA + ((double)var4.aoq.x - var4.aAX.aBA) / 2.0, (double)((float)((double)(var4.aAW.y + 17.0F) + this.scrollUtil.un()))
      );
      this.aDf.i(var5);
      String var6 = this.aDf.aMA;
      if (var4.a(this.aDf)) {
         this.aDf.aMA = "";
      }

      this.aDf.qu();
      this.aDf.aMA = var6;
      this.scrollUtil.ri();
      double var7 = (double)(var4.aAW.y + 35.0F) + this.scrollUtil.un();
      this.aCR = var7;
      double var9 = 0.0;

      for (abn var12 : this.aCP) {
         var12.a(new Vector2d((double)var4.aAW.x + var4.aAX.aBA + 8.0, var7), var1, var2, var3);
         var7 += (double)(var12.aoq.y + 7.0F);
         var9 += (double)(var12.aoq.y + 7.0F);
      }

      this.aCQ = var7;
      this.scrollUtil.X(-var9 + (double)var4.aoq.y - 37.0);
      double var17 = 7.0;
      double var13 = (double)(var4.pH().getX() + var4.pI().getX() - 4.0F);
      double var15 = (double)var4.pH().getY() + var17;
      this.scrollUtil.a(new Vector2d(var13, var15 + 28.0), (double)this.v().aoq.y - var17 * 2.0 - 28.0);
      this.aDg.aX();
   }

   @Override
   public void a(char var1, int var2) {
      if (var2 != 208 && var2 != 200) {
         if (!this.aDc && !this.v().pG() && var1 != 0 && !Character.isISOControl(var1)) {
            this.aDc = true;
            this.aH("");
         }

         if (!this.v().pG()) {
            this.aDf.J(true);
            this.aDf.b(var1, var2);
            this.scrollUtil.W(0.0);
         }

         this.aCP = this.aG(this.aDf.getText());

         for (abn var4 : this.qQ()) {
            var4.b(var1, var2);
         }
      }
   }

   @Override
   public void f(int var1, int var2, int var3) {
      for (abn var5 : this.aCP) {
         var5.d(var1, var2, var3);
      }

      this.aDf.d(var1, var2, var3);
   }

   @Override
   public void pr() {
      for (abn var2 : this.qQ()) {
         var2.qk();
      }
   }

   @Override
   public void qJ() {
      for (abn var2 : this.qQ()) {
         var2.ci();
      }
   }

   @Override
   public void aT() {
      this.aCP = this.aG(this.aDf.getText());
      this.aDc = false;
   }

   public ArrayList<abn> aG(String var1) {
      var var2 = new ArrayList();
      var var3 = new ArrayList<>(Arrays.asList(var1.toLowerCase().split(" ")));
      var3.add(var1.toLowerCase().replaceAll(" ", ""));

      for (String var5 : var3) {
         for (abn var7 : a.a.v().pR()) {
            for (String var11 : var7.dm().getAliases()) {
               if (var11.toLowerCase().replaceAll(" ", "").contains(var5) && !var2.contains(var7)) {
                  var2.add(var7);
               }
            }
         }
      }

      return var2;
   }

   public void aH(String var1) {
      this.aDf.bX(var1);
      this.aCP = this.aG(this.aDf.getText());
   }

   @Generated
   public agw rc() {
      return this.aDf;
   }

   @Generated
   public rip.vantage.commons.util.time.a mz() {
      return this.aDg;
   }

   @Generated
   public agu qP() {
      return this.scrollUtil;
   }

   @Generated
   public ArrayList<abn> qQ() {
      return this.aCP;
   }

   @Generated
   public double pU() {
      return this.aBh;
   }

   @Generated
   public double qR() {
      return this.aCQ;
   }

   @Generated
   public double qS() {
      return this.aCR;
   }

   @Generated
   public boolean rd() {
      return this.aDc;
   }

   @Generated
   public void a(agu var1) {
      this.scrollUtil = var1;
   }

   @Generated
   public void b(ArrayList<abn> var1) {
      this.aCP = var1;
   }

   @Generated
   public void L(double var1) {
      this.aBh = var1;
   }

   @Generated
   public void J(double var1) {
      this.aCQ = var1;
   }

   @Generated
   public void K(double var1) {
      this.aCR = var1;
   }

   @Generated
   public void B(boolean var1) {
      this.aDc = var1;
   }
}
