package hackclient.rise;

import lombok.Generated;
import org.apache.commons.lang3.StringUtils;

public class acs implements aeh {
   private String aDm;
   private String aDn;
   private Runnable aDo;
   private Vector2f aoq = new Vector2f(86.450005F, 86.450005F);
   private afq aDp = new afq(afr.aJz, 200L);
   private afq aDq = new afq(afr.aJQ, 500L);
   private Vector2f aAW;
   private rip.vantage.commons.util.time.a awk;
   private agm aDr = gc.ku.a(20, ge.kI);

   public acs(String var1, String var2) {
      this.aDm = net.minecraft.util.ct.b(this.aDr, var2, (double)(86.450005F - (float)(ack.axw * 2)));
      this.aDn = var1;
      this.aDo = null;
   }

   public acs(String var1, String var2, Runnable var3) {
      var2 = StringUtils.capitalize(var2);
      this.aDm = net.minecraft.util.ct.b(this.aDr, var2, (double)(86.450005F - (float)(ack.axw * 2)));
      this.aDo = var3;
      this.aDn = var1;
   }

   public void j(Vector2f var1) {
      this.aAW = new Vector2f(var1.x, var1.y);
      if (!((double)(this.aAW.x + this.aoq.x) < (double)this.v().aAW.x + this.v().aAX.aBA)
         && !((double)this.aAW.x > (double)this.v().aAW.x + this.v().aAX.aBA + (double)this.v().aoq.x)) {
         this.aDp.S(this.rk() ? 75.0 : 0.0);
         this.aDq.S(this.rk() ? 5.0 : 0.0);
         RenderUtil.c((double)this.aAW.x, (double)this.aAW.y, (double)this.aoq.x, (double)this.aoq.y, 8.0, acg.aCI.qG());
         RenderUtil.c((double)var1.x, (double)var1.y, (double)this.aoq.x, (double)this.aoq.y, 8.0, acg.aCI.Y((int)this.aDp.tp()));
         this.aAW.y = this.aAW.y + (this.aoq.y / 2.0F - this.aDr.tZ() / 2.0F + 1.0F - (float)ack.axw / 4.0F);
         this.aDr.c(this.aDm, (double)(this.aAW.x + this.aoq.x / 2.0F), (double)this.aAW.y, acg.aCG.qH());
         this.aAW.y = this.aAW.y + this.aDr.tZ() + (float)ack.axw / 2.0F;
         this.k(this.aAW);
         this.aAW = new Vector2f(var1.x, var1.y);
      }
   }

   public void f(int var1, int var2, int var3) {
      if (this.aAW != null) {
         if (agt.a(this.aAW, this.aoq, (double)var1, (double)var2) && this.aDo != null) {
            this.aDo.run();
         }
      }
   }

   public boolean rk() {
      return agt.a(this.aAW, this.aoq, afv.tF().getX(), afv.tF().getY());
   }

   public void k(Vector2f var1) {
      gc.ku.a(16, ge.kI).c(this.aDn, (double)(var1.x + this.aoq.x / 2.0F), (double)var1.y, acg.aCH.qH());
   }

   @Generated
   public String getTitle() {
      return this.aDm;
   }

   @Generated
   public String getAction() {
      return this.aDn;
   }

   @Generated
   public Runnable rl() {
      return this.aDo;
   }

   @Generated
   public Vector2f pI() {
      return this.aoq;
   }

   @Generated
   public afq rm() {
      return this.aDp;
   }

   @Generated
   public afq rn() {
      return this.aDq;
   }

   @Generated
   public Vector2f pH() {
      return this.aAW;
   }

   @Generated
   public rip.vantage.commons.util.time.a ro() {
      return this.awk;
   }

   @Generated
   public agm rp() {
      return this.aDr;
   }

   @Generated
   public void aI(String var1) {
      this.aDm = var1;
   }

   @Generated
   public void aJ(String var1) {
      this.aDn = var1;
   }

   @Generated
   public void e(Runnable var1) {
      this.aDo = var1;
   }

   @Generated
   public void l(Vector2f var1) {
      this.aoq = var1;
   }

   @Generated
   public void b(afq var1) {
      this.aDp = var1;
   }

   @Generated
   public void c(afq var1) {
      this.aDq = var1;
   }

   @Generated
   public void i(Vector2f var1) {
      this.aAW = var1;
   }

   @Generated
   public void b(rip.vantage.commons.util.time.a var1) {
      this.awk = var1;
   }

   @Generated
   public void b(agm var1) {
      this.aDr = var1;
   }
}
