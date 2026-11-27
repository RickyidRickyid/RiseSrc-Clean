package hackclient.rise;

public class Speed_BlocksMCMode extends aks<SpeedModule> {
   private boolean NU;
   private double NV;
   @EventLink
   public final dk<Event_ep> RC = var1x -> {
      double var2x = ait.getAllowedHorizontalDistance();
      boolean var4 = aHu.bki.a(net.minecraft.potion.a.djM);
      if (ait.isMoving()) {
         switch (aHu.bki.tT) {
            case 0:
               aHu.bki.ug = ait.jumpBoostMotion(0.42F);
               this.NV = var2x * (var4 ? 1.4 : 2.15);
               break;
            case 1:
               this.NV = this.NV - 0.8 * (this.NV - var2x);
               break;
            default:
               this.NV = this.NV - this.NV / 159.9F;
         }

         this.NU = false;
      } else if (!this.NU) {
         this.NV = 0.0;
         this.NU = true;
         this.NV = ait.getAllowedHorizontalDistance();
      }

      if (aHu.bki.cvm) {
         this.NV = ait.getAllowedHorizontalDistance();
      }

      var1x.setSpeed(Math.max(this.NV, var2x), Math.random() / 2000.0);
   };
   @EventLink
   public final dk<Event_fe> RD = var1x -> this.NV = 0.0;
   @EventLink
   public final dk<ej> RE = var0 -> {
      if (!ait.isMoving()) {
         var0.setPosX(var0.getPosX() + (Math.random() - 0.5) / 3.0);
         var0.setPosZ(var0.getPosZ() + (Math.random() - 0.5) / 3.0);
      }
   };
   @EventLink
   public final dk<Event_fj> RF = var0 -> {
      if (var0.ds() instanceof net.minecraft.network.play.client.n) {
      }
   };

   public Speed_BlocksMCMode(String var1, SpeedModule var2) {
      super(var1, var2);
   }

   @Override
   public void onDisable() {
      this.NV = 0.0;
   }
}
