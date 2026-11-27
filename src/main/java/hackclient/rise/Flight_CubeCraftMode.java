package hackclient.rise;

public class Flight_CubeCraftMode extends aks<FlightModule> {
   private final NumberValue FR = new NumberValue("Speed", this, 1, 0.1, 9.5, 0.1);
   private final BooleanValue FS = new BooleanValue("Send Flying", this, false);
   @EventLink
   public final dk<Event_ep> FT = var1x -> {
      float var2x = this.FR.xq().floatValue();
      var1x.setSpeed((double)var2x);
   };
   @EventLink
   public final dk<ej> FU = var1x -> {
      float var2x = this.FR.xq().floatValue();
      aHu.bki.ug = -1.0E-10 + (aHu.aLB.ckO.RQ() ? (double)var2x : 0.0) - (aHu.aLB.ckP.RQ() ? (double)var2x : 0.0);
      if (aHu.bki.getDistance(aHu.bki.bnE, aHu.bki.bnF, aHu.bki.bnG) <= (double)(10.0F - var2x) - 0.15) {
         var1x.cF();
      }
   };
   @EventLink
   public final dk<Event_ea> FV = var0 -> var0.setSneak(false);
   @EventLink
   public final dk<Event_fj> FW = var1x -> {
      if (!this.FS.xq() && var1x.ds() instanceof net.minecraft.network.play.client.e var3 && !var3.isMoving() && !bb.aW()) {
         var1x.cF();
      }
   };

   public Flight_CubeCraftMode(String var1, FlightModule var2) {
      super(var1, var2);
   }

   @Override
   public void onEnable() {
      ain.a(aio.aRL, 3.42F, 1, false, false);
   }
}
