package hackclient.rise;

public class Scaffold_VerusMode_2 extends aks<ScaffoldModule> {
   @EventLink
   public final dk<ej> amu = var0 -> {
      if (aHu.bki.aO) {
         aHu.bki.ug = 0.0;
         ait.strafe(0.5);
         if (aHu.bki.a(net.minecraft.potion.a.djM)) {
            ait.strafe(0.06 * (double)(1 + aHu.bki.b(net.minecraft.potion.a.djM).ajR()) + 0.1);
         }
      }
   };
   @EventLink
   public final dk<Event_ep> amv = var0 -> {
      if (aHu.bki.aO) {
         var0.setSpeed(0.61);
         if (aHu.bki.a(net.minecraft.potion.a.djM)) {
            ait.strafe(0.06 * (double)(1 + aHu.bki.b(net.minecraft.potion.a.djM).ajR()) + 0.1);
         }
      } else if (aHu.bki.ug < 0.77) {
         var0.setSpeed(0.4);
         if (aHu.bki.a(net.minecraft.potion.a.djM)) {
            ait.strafe(0.01 * (double)(1 + aHu.bki.b(net.minecraft.potion.a.djM).ajR()) + 0.1);
         }
      }
   };

   public Scaffold_VerusMode_2(String var1, ScaffoldModule var2) {
      super(var1, var2);
   }
}
