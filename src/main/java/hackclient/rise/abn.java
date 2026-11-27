package hackclient.rise;

import java.awt.Color;
import java.util.ArrayList;
import lombok.Generated;

public class abn implements aeh {
   public gj cg;
   public Vector2f aoq = this.v().pZ();
   public boolean aAJ;
   public ArrayList<abw> cj = new ArrayList<>();
   public Vector2d atb;
   public double aBh;
   public rip.vantage.commons.util.time.a rI = new rip.vantage.commons.util.time.a();
   public afq aAL = new afq(afr.aJz, 50L);
   public afq aBs = new afq(afr.aJz, 200L);
   public afq aBt = new afq(afr.aJz, 5000L);
   public boolean aBu;

   public abn(gj var1) {
      this.cg = var1;
      this.aBs.V((double)this.aoq.y);
      this.aBt.V(0.0);
      var1.getAllValues().forEach(var1x -> {
         abw var2 = var1x.xn();
         if (var2 != null) {
            this.cj.add(var2);
         }
      });
   }

   public void a(Vector2d var1, int var2, int var3, float var4) {
      this.atb = var1;
      float var5 = 38.0F;
      float var6 = var5;
      boolean var7 = var1 != null && !(var1.y + (double)this.aoq.y < (double)this.v().aAW.y) && !(var1.y > (double)(this.v().aAW.y + this.v().aoq.y));
      if (var7) {
         ClickGUI var8 = this.v();
         RenderUtil.c(var1.x, var1.y, (double)this.aoq.x, (double)this.aoq.y, 6.0, acg.aCI.qG());
         Color var9 = acg.aCF.Y(this.cg.isEnabled() ? 255 : 200);
         boolean var10 = agt.c(var1.x, var1.y, (double)this.aoq.x, (double)this.aoq.y, (double)var2, (double)var3);
         this.aAL.S(var10 ? (this.aBu ? 35.0 : 20.0) : 0.0);
         RenderUtil.c(var1.x, var1.y, (double)this.aoq.x, (double)this.aoq.y, 6.0, ajd.d(Color.BLACK, (int)this.aAL.tp()));
         if (var8.pL() instanceof acp) {
            gc.ku
               .a(15, ge.kI)
               .a(
                  "(" + aho.cf(this.cg.getModuleInfo().category().getName()) + ")",
                  (double)((float)(var1.getX() + (double)gc.ku.a(20, ge.kI).bQ(this.cg.getName()) + 10.0)),
                  (double)((float)var1.getY() + 10.0F),
                  ajd.d(var9, 64).hashCode()
               );
         }

         gc.ku
            .a(20, ge.kI)
            .a(
               this.cg.getName(),
               (double)((float)var1.x + 6.0F),
               (double)((float)var1.y + 8.0F),
               this.cg.isEnabled() ? this.sj().k(new Vector2d(0.0, var1.y / 5.0)).getRGB() : var9.getRGB()
            );
         gc.ku
            .a(15, ge.kI)
            .a(aho.cf(this.cg.getModuleInfo().description()), (double)((float)var1.x + 6.0F), (double)((float)var1.y + 25.0F), ajd.d(var9, 70).hashCode());
         this.aoq = new Vector2f(this.v().aBm.x, var5);
      }

      if (!this.aBs.le() || this.aAJ) {
         for (abw var12 : this.ql()) {
            if ((var12.qD() == null || var12.qD().xo() == null || !var12.qD().xo().getAsBoolean())
               && (var12.qD().xp() == null || !var12.qD().xp().getAsBoolean())) {
               var12.U(var12.atb == null ? 0 : (var12.atb.y < var1.y + this.aBs.tp() + 15.0 ? (int)this.aBt.tp() : 0));
               var12.U(var12.qD().xo() == null ? var12.qE() : Math.max(var12.qE() - 40, 0));
               if (var7) {
                  var12.a(
                     new Vector2d(
                        var1.x + 6.0 + (double)(var12.qD().xo() == null ? 0 : 10) + (double)(var12.qD().xp() == null ? 0 : 10),
                        (double)((float)(var1.y + (double)var6 + 1.0))
                     ),
                     var2,
                     var3,
                     var4
                  );
               }

               var6 = (float)((double)var6 + var12.db());
            }
         }

         var6--;
      }

      this.aBs.h(Math.min((long)var6 * 3L, 450L));
      this.aBs.a(afr.aJQ);
      this.aBs.S(this.aAJ ? (double)var6 : (double)var5);
      this.aoq.y = (float)this.aBs.tp();
      this.aBt.h(this.aAJ ? this.aBs.tk() / 2L : this.aBs.tk() / 3L);
      this.aBt.S(this.aAJ ? 255.0 : 0.0);
   }

   public void b(char var1, int var2) {
      if (this.atb != null && !(this.atb.y + (double)this.aoq.y < (double)this.v().aAW.y) && !(this.atb.y > (double)(this.v().aAW.y + this.v().aoq.y))) {
         if (this.pu()) {
            for (abw var4 : this.ql()) {
               var4.b(var1, var2);
            }
         }
      }
   }

   public void d(int var1, int var2, int var3) {
      if (this.atb != null && !(this.atb.y + (double)this.aoq.y < (double)this.v().aAW.y) && !(this.atb.y > (double)(this.v().aAW.y + this.v().aoq.y))) {
         Vector2f var4 = this.v().aAW;
         Vector2f var5 = this.v().aoq;
         boolean var6 = var3 == 0;
         boolean var7 = var3 == 1;
         boolean var8 = agt.c((double)var4.x, (double)var4.y, (double)var5.x, (double)var5.y, (double)var1, (double)var2);
         boolean var9 = agt.c(this.atb.x, this.atb.y, (double)this.aoq.x, (double)(this.v().aBm.getY() - 3.0F), (double)var1, (double)var2);
         if (var9 && this.v().aBl == null) {
            this.aBu = true;
            double var10 = 0.0;

            for (abw var13 : this.cj) {
               var10 += var13.db();
            }

            if (var6) {
               if (var8) {
                  this.cg.toggle();
               }
            } else if (var7 && this.cg.getValues().size() != 0 && var10 != 0.0) {
               this.aAJ = !this.aAJ;

               for (abw var17 : this.ql()) {
                  if (var17 instanceof aby var14) {
                     var14.aBW = var14.aBX = false;
                  } else if (var17 instanceof acd) {
                     ((acd)var17).aCw = false;
                  }
               }
            }
         }

         if (this.pu()) {
            for (abw var11 : this.ql()) {
               if ((var11.qD() == null || var11.qD().xo() == null || !var11.qD().xo().getAsBoolean())
                  && (var11.qD().xp() == null || !var11.qD().xp().getAsBoolean())
                  && var11.e(var1, var2, var3)) {
                  break;
               }
            }
         }
      }
   }

   public void ci() {
      if (this.atb != null) {
         if (!(this.atb.y + (double)this.aoq.y < (double)this.v().aAW.y) && !(this.atb.y > (double)(this.v().aAW.y + this.v().aoq.y))) {
            if (!this.aBs.le() || this.aAJ) {
               for (abw var2 : this.ql()) {
                  if (var2.qD() != null
                     && (var2.qD().xo() == null || !var2.qD().xo().getAsBoolean())
                     && (var2.qD().xp() == null || !var2.qD().xp().getAsBoolean())) {
                     var2.ci();
                  }
               }
            }
         }
      }
   }

   public void qk() {
      this.aBu = false;
      if (this.pu()) {
         for (abw var2 : this.ql()) {
            var2.qk();
         }
      }
   }

   @Generated
   public gj dm() {
      return this.cg;
   }

   @Generated
   public Vector2f pI() {
      return this.aoq;
   }

   @Generated
   public boolean pu() {
      return this.aAJ;
   }

   @Generated
   public ArrayList<abw> ql() {
      return this.cj;
   }

   @Generated
   public Vector2d oc() {
      return this.atb;
   }

   @Generated
   public double pU() {
      return this.aBh;
   }

   @Generated
   public rip.vantage.commons.util.time.a mz() {
      return this.rI;
   }

   @Generated
   public afq pw() {
      return this.aAL;
   }

   @Generated
   public afq qm() {
      return this.aBs;
   }

   @Generated
   public afq qn() {
      return this.aBt;
   }

   @Generated
   public boolean qo() {
      return this.aBu;
   }
}
