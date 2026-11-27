package hackclient.rise;

public class AntiVoid_BlinkMode extends aks<AntiVoidModule> {
   private Vector3d Fv;
   private Vector3d EE;
   private Vector2f kc;
   @EventLink
   public final dk<Event_eh> akD = var1x -> {
      if (aHu.bki.aUE > 60) {
         if (this.Fv == null || this.EE == null || this.kc == null || aiv.a(50.0, true)) {
            this.Fv = new Vector3d(aHu.bki.gW, aHu.bki.gX, aHu.bki.gY);
            this.EE = new Vector3d(aHu.bki.uf, aHu.bki.ug, aHu.bki.uh);
            this.kc = new Vector2f(aHu.bki.pn, aHu.bki.po);
         } else if (bd.cY > 4.0F) {
            aHu.bki.setPosition(this.Fv.x, this.Fv.y, this.Fv.z);
            aHu.bki.uf = 0.0;
            aHu.bki.ug = ait.predictedMotion(this.EE.y);
            aHu.bki.uh = 0.0;
            aHu.bki.pn = this.kc.x;
            aHu.bki.po = this.kc.y;
            bd.cY = 0.0F;
            bm.disable();
            bm.dispatch();
         }
      }
   };

   public AntiVoid_BlinkMode(String var1, AntiVoidModule var2) {
      super(var1, var2);
   }
}
