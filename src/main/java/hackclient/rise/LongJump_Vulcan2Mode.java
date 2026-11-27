package hackclient.rise;

public final class LongJump_Vulcan2Mode extends aks<LongJumpModule> {
   private int hV;
   @EventLink
   public final dk<ej> Oe = var1x -> {
      this.hV++;
      if (this.hV == 1) {
         aHu.bki.ug = 0.0;
         aHu.bki.aO = true;
         aHu.bki.setPosition(aHu.bki.gW, aHu.bki.gX + 9.9, aHu.bki.gY);
      }

      if (this.hV > 0 && this.hV <= 3) {
         aHu.bki.ug = 0.0;
         aHu.bki.aO = true;
      }

      if (this.hV > 3 && this.hV % 2 == 0 & !aHu.bki.aO) {
         aHu.bki.ug = -0.155;
      } else if (this.hV % 2 != 0 || aHu.bki.aO) {
         aHu.bki.ug = -0.098;
      }
   };

   public LongJump_Vulcan2Mode(String var1, LongJumpModule var2) {
      super(var1, var2);
   }

   @Override
   public void onEnable() {
      this.hV = 0;
   }
}
