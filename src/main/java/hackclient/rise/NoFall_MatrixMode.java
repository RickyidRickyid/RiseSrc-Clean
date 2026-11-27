package hackclient.rise;

public class NoFall_MatrixMode extends aks<NoFallModule> {
   private int alR = 0;
   private boolean alS = false;
   private boolean alT = false;
   @EventLink
   public final dk<Event_ek> alU = var1x -> {
      if ((double)Math.round(aHu.bki.cvA) - aHu.bki.ug > 3.0) {
         aHu.bki.ug = 0.0;
         aHu.bki.cvA = 0.0F;
         aHu.bki.uf *= 0.1;
         aHu.bki.uh *= 0.1;
         this.alT = true;
      }

      if (aHu.bki.cvA / 3.0F > (float)this.alR) {
         this.alR = Math.round(aHu.bki.cvA) / 3;
         this.alS = true;
      }

      if (aHu.bki.aO) {
         this.alR = 0;
      }
   };
   @EventLink
   public final dk<Event_fj> alV = var1x -> {
      if (var1x.ds() instanceof net.minecraft.network.play.client.e var2x && this.alT) {
         aHu.bka.dDF = 0.5F;
         var2x.aO = false;
         ahu.n(new net.minecraft.network.play.client.e(true));
         this.alT = false;
      }
   };

   public NoFall_MatrixMode(String var1, NoFallModule var2) {
      super(var1, var2);
   }

   @Override
   public void onEnable() {
      this.alT = false;
      this.alS = false;
      this.alR = 0;
   }
}
