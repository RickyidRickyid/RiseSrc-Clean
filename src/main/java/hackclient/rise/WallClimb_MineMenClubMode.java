package hackclient.rise;

public class WallClimb_MineMenClubMode extends aks<mp> {
   private boolean VH;
   @EventLink
   public final dk<ej> VI = var1x -> {
      if (aHu.bki.cvm && !this.VH && aHu.bki.aUE % 3 == 0) {
         aHu.bki.ug = ait.jumpMotion();
      }

      if (aHu.bki.cvr) {
         this.VH = !aHu.bki.aO;
      }
   };

   public WallClimb_MineMenClubMode(String var1, mp var2) {
      super(var1, var2);
   }
}
