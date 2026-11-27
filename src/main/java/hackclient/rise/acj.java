package hackclient.rise;

import java.util.ArrayList;
import java.util.stream.Collectors;
import lombok.Generated;

public final class acj implements ach, aeh {
   private final rip.vantage.commons.util.time.a aCO = new rip.vantage.commons.util.time.a();
   public agu scrollUtil = new agu();
   public ArrayList<abn> aCP;
   public Category aAH;
   private double aCQ;
   private double aCR;

   @Override
   public void b(int var1, int var2, float var3) {
      if (this.aAH != null) {
         ClickGUI var4 = this.v();
         this.scrollUtil.ri();
         double var5 = (double)(var4.aAW.y + 7.0F) + this.scrollUtil.un();
         this.aCR = var5;
         double var7 = 0.0;

         for (abn var10 : this.aCP) {
            var10.a(new Vector2d((double)var4.aAW.x + var4.aAX.aBA + 8.0, var5), var1, var2, var3);
            var5 += (double)(var10.aoq.y + 7.0F);
            var7 += (double)(var10.aoq.y + 7.0F);
         }

         this.aCQ = var5;
         double var15 = 7.0;
         double var11 = (double)(var4.pH().getX() + var4.pI().getX() - 4.0F);
         double var13 = (double)var4.pH().getY() + var15;
         this.scrollUtil.a(new Vector2d(var11, var13), (double)this.v().aoq.y - var15 * 2.0);
         this.scrollUtil.X(-var7 + (double)var4.aoq.y - 7.0);
         this.aCO.aX();
      }
   }

   @Override
   public void a(char var1, int var2) {
      for (abn var4 : this.qQ()) {
         var4.b(var1, var2);
      }
   }

   @Override
   public void f(int var1, int var2, int var3) {
      if (this.aCP != null) {
         for (abn var5 : this.aCP) {
            var5.d(var1, var2, var3);
         }
      }
   }

   @Override
   public void pr() {
      if (this.aAH != null) {
         for (abn var2 : this.qQ()) {
            var2.qk();
         }
      }
   }

   @Override
   public void qJ() {
      if (this.aAH != null) {
         for (abn var2 : this.qQ()) {
            var2.ci();
         }
      }
   }

   @Override
   public void aT() {
      this.aAH = this.ps();
      if (this.aAH != null) {
         this.aCP = a.a.v().pR().stream().filter(var1 -> var1.dm().getModuleInfo().category() == this.aAH).collect(Collectors.toCollection(ArrayList::new));
      }
   }

   private Category ps() {
      for (Category var4 : Category.values()) {
         if (var4.ee() == this.v().pK()) {
            return var4;
         }
      }

      return null;
   }

   @Generated
   public rip.vantage.commons.util.time.a mz() {
      return this.aCO;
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
   public double qR() {
      return this.aCQ;
   }

   @Generated
   public double qS() {
      return this.aCR;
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
   public void b(Category var1) {
      this.aAH = var1;
   }

   @Generated
   public void J(double var1) {
      this.aCQ = var1;
   }

   @Generated
   public void K(double var1) {
      this.aCR = var1;
   }
}
