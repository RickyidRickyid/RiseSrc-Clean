package hackclient.rise;

import java.awt.Color;

public class acf extends abw {
   public final agw aCC = new agw(new Vector2d(200.0, 200.0), gc.ku.a(16, ge.kI), Color.WHITE, agv.aMv, "", 20.0F);

   public acf(Value<?> var1) {
      super(var1);
      StringValue var2 = (StringValue)var1;
      this.aCC.bX(var2.xq());
      this.aCC.ar(var2.xq().length());
   }

   @Override
   public void a(Vector2d var1, int var2, int var3, float var4) {
      this.atb = var1;
      StringValue var5 = (StringValue)this.aBQ;
      this.jz = 28.0;
      String var6 = aho.cf(this.aBQ.getName());
      gc.ku.a(16, ge.kI).a(var6, this.atb.x, this.atb.y, acg.aCG.Z(this.aBR));
      this.aCC.b(ajd.d(this.aCC.oh(), this.aBR));
      this.atb = new Vector2d(this.atb.x, this.atb.y + 14.0);
      this.aCC.i(this.atb);
      this.aCC.z(230.5F);
      this.aCC.qu();
      var5.n(this.aCC.getText());
   }

   @Override
   public boolean e(int var1, int var2, int var3) {
      if (this.atb == null) {
         return false;
      } else {
         this.aCC.d(var1, var2, var3);
         return false;
      }
   }

   @Override
   public void qk() {
   }

   @Override
   public void ci() {
   }

   @Override
   public void b(char var1, int var2) {
      if (this.atb != null) {
         this.aCC.b(var1, var2);
      }
   }
}
