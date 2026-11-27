package hackclient.rise;

public class Jesus_VulcanDolphinMode extends aks<JesusModule> {
   private int MK = 0;
   @EventLink
   public final dk<ej> MR = var1x -> {
      if (aHu.bki.isInWater()) {
         this.MK = 0;
         ait.strafe(0.335 - Math.random() / 1000.0);
         if (aHu.bki.a(net.minecraft.potion.a.djM)) {
            ait.strafe(0.033 * (double)(1 + aHu.bki.b(net.minecraft.potion.a.djM).ajR()) + 0.34 - Math.random() / 1000.0);
         }

         this.MK++;
      }

      this.MK++;
   };
   @EventLink
   public final dk<Event_ep> MS = var1x -> {
      if (aHu.bki.isInWater() && this.MK < 10) {
         aHu.bki.ug = 0.01 - Math.random() / 1000.0;
         this.MK++;
      }
   };

   public Jesus_VulcanDolphinMode(String var1, JesusModule var2) {
      super(var1, var2);
   }
}
