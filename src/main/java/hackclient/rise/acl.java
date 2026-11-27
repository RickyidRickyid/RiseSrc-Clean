package hackclient.rise;

import java.awt.Color;
import java.util.ArrayList;
import lombok.Generated;

public final class acl implements ach, aeh {
   public final agw aDa = new agw(new Vector2d(200.0, 200.0), gc.ku.a(20, ge.kI), Color.WHITE, agv.aMw, "Start typing to search...", 150.0F);
   private final rip.vantage.commons.util.time.a aDb = new rip.vantage.commons.util.time.a();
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
         this.aBh = this.aBh - (double)(this.aDb.aLy() * 4L);
      } else {
         this.aBh = this.aBh + (double)(this.aDb.aLy() * 4L);
      }

      this.aBh = Math.min(Math.max(0.0, this.aBh), 255.0);
      this.aDa.b(acg.aCF.Y((int)this.aBh));
      Vector2d var5 = new Vector2d(
         (double)var4.aAW.x + var4.aAX.aBA + ((double)var4.aoq.x - var4.aAX.aBA) / 2.0, (double)((float)((double)(var4.aAW.y + 17.0F) + this.scrollUtil.un()))
      );
      this.aDa.i(var5);
      this.aDa.qu();
      this.scrollUtil.ri();
      double var6 = (double)(var4.aAW.y + 35.0F) + this.scrollUtil.un();
      this.aCR = var6;
      double var8 = 0.0;

      for (abn var11 : this.aCP) {
         var11.a(new Vector2d((double)var4.aAW.x + var4.aAX.aBA + 4.0, var6), var1, var2, var3);
         var6 += (double)(var11.aoq.y + 5.0F);
         var8 += (double)(var11.aoq.y + 5.0F);
      }

      this.aCQ = var6;
      this.scrollUtil.X(-var8 + (double)var4.aoq.y - 37.0);
      this.aDb.aX();
   }

   @Override
   public void a(char var1, int var2) {
      if (!this.aDc && var1 != 0 && !Character.isISOControl(var1)) {
         this.aDc = true;
         this.aH(" ");
      }

      if (!this.pG()) {
         this.aDa.J(true);
      }

      this.aDa.b(var1, var2);
      this.scrollUtil.W(0.0);
      this.aCP = this.aG(this.aDa.getText());

      for (abn var4 : this.qQ()) {
         var4.b(var1, var2);
      }
   }

   @Override
   public void f(int var1, int var2, int var3) {
      for (abn var5 : this.aCP) {
         var5.d(var1, var2, var3);
      }

      this.aDa.d(var1, var2, var3);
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
      this.aCP = this.aG(this.aDa.getText());
      this.aDc = false;
   }

   public ArrayList<abn> aG(String var1) {
      ArrayList var2 = new ArrayList();

      for (abn var4 : a.a.v().pR()) {
         for (String var8 : var4.dm().getAliases()) {
            if (var8.toLowerCase().replaceAll(" ", "").contains(var1.toLowerCase().replaceAll(" ", ""))) {
               var2.add(var4);
               break;
            }
         }
      }

      return var2;
   }

   public void aH(String var1) {
      this.aDa.bX(var1);
      this.aCP = this.aG(this.aDa.getText());
   }

   public boolean pG() {
      for (abn var2 : this.aCP) {
         for (abw var4 : var2.ql()) {
            if (var4 instanceof acf && ((acf)var4).aCC.aCi) {
               return true;
            }
         }
      }

      return false;
   }

   @Generated
   public agw rc() {
      return this.aDa;
   }

   @Generated
   public rip.vantage.commons.util.time.a mz() {
      return this.aDb;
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
