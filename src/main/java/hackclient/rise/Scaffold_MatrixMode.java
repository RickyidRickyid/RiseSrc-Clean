package hackclient.rise;

public class Scaffold_MatrixMode extends aks<ScaffoldModule> {
   private int dm;
   private boolean Of;
   @EventLink
   public final dk<Event_ep> amt = var1x -> {
      float var2x = aHu.bki.pn;
      float var3 = net.minecraft.util.bt.bN(var2x);
      bs.d(false);
      this.e(SpeedModule.class).setEnabled(false);
      boolean var4 = Math.abs(var3 % 80.0F) <= 15.0F || Math.abs(var3 % 90.0F) >= 75.0F;
      if (!var4) {
         aHu.bki.uf *= 0.95;
         aHu.bki.uh *= 0.95;
      }
   };

   public Scaffold_MatrixMode(String var1, ScaffoldModule var2) {
      super(var1, var2);
   }
}
