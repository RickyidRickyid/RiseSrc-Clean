package hackclient.rise;

public class AutoClicker_DragClickSimulationsMode extends aks<AutoClickerModule> {
   private final BoundsNumberValue Ch = new BoundsNumberValue("Drag Click Length", this, 17, 18, 1, 50, 1);
   private final BoundsNumberValue Ci = new BoundsNumberValue("Delay Between Dragging", this, 6, 6, 1, 20, 1);
   private int Cj;
   private int Ck;
   @EventLink
   public final dk<Event_ff> Cl = var1x -> {
      if (aHu.aLB.ckU.RQ()) {
         if (this.Cj < 0) {
            this.Ck--;
            if (this.Ck < 0) {
               this.Ck = this.Ci.xx().intValue();
               this.Cj = this.Ch.xx().intValue();
            }
         } else if (Math.random() < 0.95) {
            this.Cj--;
            aiv.h(0, true);
         }
      }
   };

   public AutoClicker_DragClickSimulationsMode(String var1, AutoClickerModule var2) {
      super(var1, var2);
   }
}
