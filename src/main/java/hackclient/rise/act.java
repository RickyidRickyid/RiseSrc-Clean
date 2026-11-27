package hackclient.rise;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import lombok.Generated;
import org.jetbrains.annotations.NotNull;

public class act extends ArrayList<acs> implements aeh {
   private String gK;
   private static float aDs = 10.0F;
   private Vector2f aAW;
   private agu scrollUtil = new agu();

   public act(int var1, String var2) {
      super(var1);
      this.gK = var2;
   }

   public act(String var1) {
      this.gK = var1;
   }

   public act(@NotNull Collection<? extends acs> var1, String var2) {
      super(var1);
      this.gK = var2;
   }

   public void j(Vector2f var1) {
      try {
         ClickGUI var2 = this.v();
         this.aAW = new Vector2f(var1.x, var1.y);
         gc.ku.a(18, ge.kI).a(this.gK, (double)this.aAW.x, (double)this.aAW.y, Color.WHITE.getRGB());
         String var3 = this.size() + "";
         gc.ku
            .a(18, ge.kI)
            .a(var3, (double)(this.aAW.x + (float)gc.ku.a(18, ge.kI).bQ(this.gK) + (float)ack.axw / 2.0F), (double)this.aAW.y, this.sj().sk().getRGB());
         if (!this.isEmpty()) {
            this.scrollUtil.F(this.rk());
            this.scrollUtil.X((double)((float)(-this.size()) * ((float)ack.axw + this.get(0).pI().x) + this.v().aoq.x) - this.v().aAX.aBA - (double)ack.axw);
            if (!this.scrollUtil.bd()) {
               this.scrollUtil.aMq = (double)(
                  (float)Math.round(this.scrollUtil.aMq / (double)((float)ack.axw + this.get(0).pI().x)) * ((float)ack.axw + this.get(0).pI().x)
               );
            }

            this.aAW.y = this.aAW.y + (float)ack.axw + gc.ku.a(18, ge.kI).tZ();
            this.aAW.x = (float)((double)this.aAW.x + this.scrollUtil.un());

            for (acs var5 : this) {
               if (!(this.aAW.x > var2.pH().x + var2.pI().x) && !((double)(this.aAW.x + var5.pI().x) < (double)var2.aAW.x + var2.aAX.aBA)) {
                  var5.j(this.aAW);
               }

               this.aAW.x = this.aAW.x + (float)ack.axw + var5.pI().x;
            }
         }

         this.aAW = new Vector2f(var1.x, var1.y);
      } catch (ConcurrentModificationException var6) {
         var6.printStackTrace();
      }
   }

   public int getHeight() {
      return (int)((this.isEmpty() ? 0.0F : this.get(0).pI().getY()) + (float)ack.axw + gc.ku.a(18, ge.kI).tZ());
   }

   public void f(int var1, int var2, int var3) {
      for (acs var5 : this) {
         var5.f(var1, var2, var3);
      }
   }

   public void rq() {
      if (this.aAW != null) {
         if (this.rk()) {
            ack.aCS = false;
         }
      }
   }

   public boolean rk() {
      return this.isEmpty()
         ? false
         : agt.a(this.v().aAW, this.v().aoq, afv.tF())
            && agt.a(
               new Vector2f((float)((double)this.v().aAW.x + this.v().aAX.aBA), this.aAW.y),
               new Vector2f((float)((double)this.v().aoq.x - this.v().aAX.aBA), this.get(0).pI().y + (float)(ack.axw * 2) + 10.0F),
               afv.tF()
            );
   }

   public void init() {
      this.qP().setScroll(0.0);
      this.qP().W(0.0);
   }

   @Generated
   public String getName() {
      return this.gK;
   }

   @Generated
   public Vector2f pH() {
      return this.aAW;
   }

   @Generated
   public agu qP() {
      return this.scrollUtil;
   }

   @Generated
   public void setName(String var1) {
      this.gK = var1;
   }

   @Generated
   public void i(Vector2f var1) {
      this.aAW = var1;
   }

   @Generated
   public void a(agu var1) {
      this.scrollUtil = var1;
   }
}
