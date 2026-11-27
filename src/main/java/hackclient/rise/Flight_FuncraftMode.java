package hackclient.rise;

public final class Flight_FuncraftMode extends aks<FlightModule> {
   private final NumberValue FX = new NumberValue("Speed", this, 1.2, 0.8, 2, 0.05);
   private final BooleanValue FY = new BooleanValue("Vanilla Kick Bypass", this, true);
   private double xw;
   private int FZ;
   private int hV;
   @EventLink
   private final dk<ej> Ga = var0 -> var0.setOnGround(true);
   @EventLink(
      cH = 4
   )
   private final dk<Event_fa> Gb = var1x -> {
      if (!ait.isMoving() || aHu.bki.cvm) {
         this.FZ = -1;
      }

      if (this.FY.xq() && this.hV > 125) {
         this.FZ = -1;
         this.hV = 0;
         ahu.n(new net.minecraft.network.play.client.f(aHu.bki.gW + 5.0, aHu.bki.gX + 1.0, aHu.bki.gY + 5.0, true));
      } else {
         switch (this.FZ) {
            case -1:
               aHu.bki.ug = 0.0;
               var1x.setPosY(-1.0E-5);
               return;
            case 0:
               this.xw = 0.3;
               break;
            case 1:
               if (aHu.bki.aO) {
                  var1x.setPosY(aHu.bki.ug = 0.3999);
                  this.xw *= 2.14;
               }
               break;
            case 2:
               this.xw = this.FX.xq().doubleValue();
               break;
            default:
               this.xw = this.xw - this.xw / 109.0;
               aHu.bki.ug = 0.0;
               var1x.setPosY(-1.0E-5);
         }

         aHu.bki.cyb = 0.0F;
         ait.c(var1x, Math.max(this.xw, ait.getAllowedHorizontalDistance()));
         this.FZ++;
      }
   };

   public Flight_FuncraftMode(String var1, FlightModule var2) {
      super(var1, var2);
   }

   @Override
   public void onEnable() {
      this.xw = 0.0;
      this.FZ = aHu.bki.aO ? 0 : -1;
      this.hV = 0;
   }
}
