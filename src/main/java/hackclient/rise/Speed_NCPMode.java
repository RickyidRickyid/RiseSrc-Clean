package hackclient.rise;

import net.minecraft.network.play.server.t;

public class Speed_NCPMode extends aks<SpeedModule> {
   private boolean NU;
   private double NV;
   private final NumberValue SM = new NumberValue("Jump Motion", this, 0.4, 0.4, 0.42, 0.01);
   private final NumberValue SN = new NumberValue("Ground Speed", this, 1.75, 0.1, 2.5, 0.05);
   private final NumberValue SO = new NumberValue("Bunny Slope", this, 0.66, 0, 1, 0.01);
   private final NumberValue SP = new NumberValue("Timer", this, 1, 0.1, 10, 0.05);
   private final BooleanValue SQ = new BooleanValue("Damage Boost", this, true);
   private final BooleanValue SR = new BooleanValue("Custom Boost", this, false);
   private final NumberValue SS = new NumberValue("Boost Speed", this, 0.8, 0.1, 9.5, 0.1);
   private final BooleanValue ST = new BooleanValue("Low Hop", this, false);
   private final BooleanValue SU = new BooleanValue("Y-port Hop", this, false);
   private final NumberValue SV = new NumberValue("Hurt Time", this, 6, 1, 10, 1);
   @EventLink
   public final dk<Event_fi> SW = var1x -> {
      if (this.SQ.xq()) {
         if (var1x.ds() instanceof t var3 && var3.getEntityID() == aHu.bki.getEntityId()) {
            this.NV = Math.hypot((double)var3.dgh / 8000.0, (double)var3.dgj / 8000.0);
         }
      }
   };
   @EventLink
   public final dk<Event_ep> SX = var1x -> {
      ScaffoldModule var2x = this.e(ScaffoldModule.class);
      boolean var3 = var2x != null && var2x.kP();
      if (!var3 && this.ST.xq() && aHu.bki.tT == 4) {
         aHu.bki.ug = -0.09800000190734864;
      }

      if (!var3 && this.SU.xq() && aHu.bki.tT == 5 && Math.abs(aHu.bki.ug - 0.09800000190734864) < 0.12) {
         aHu.bki.ug = -0.09800000190734864;
      }

      if (this.SR.xq() && aHu.bki.cvN <= this.SV.xq().intValue()) {
         this.NV = this.SS.xq().doubleValue();
      }

      double var4 = ait.getAllowedHorizontalDistance();
      if (ait.isMoving()) {
         switch (aHu.bki.tT) {
            case 0:
               float var6 = this.SM.xq().floatValue();
               float var7 = aHu.bki.cvm ? 0.42F : (var6 == 0.4F ? var6 : 0.42F);
               if (!var3) {
                  aHu.bki.ug = ait.jumpBoostMotion((double)var7);
               }

               this.NV = var4 * this.SN.xq().doubleValue();
               break;
            case 1:
               this.NV = this.NV - this.SO.xq().doubleValue() * (this.NV - var4);
               break;
            default:
               this.NV = this.NV - this.NV / 159.9F;
         }

         aHu.bka.dDF = this.SP.xq().floatValue();
         this.NU = false;
      } else if (!this.NU) {
         this.NV = ait.getAllowedHorizontalDistance();
         aHu.bka.dDF = 1.0F;
         this.NU = true;
      }

      if (aHu.bki.cvm) {
         this.NV = ait.getAllowedHorizontalDistance();
      }

      var1x.setSpeed(Math.max(this.NV, var4), Math.random() / 2000.0);
   };
   @EventLink
   public final dk<Event_fe> SY = var1x -> this.NV = 0.0;

   public Speed_NCPMode(String var1, SpeedModule var2) {
      super(var1, var2);
   }

   @Override
   public void onDisable() {
      this.NV = 0.0;
   }
}
