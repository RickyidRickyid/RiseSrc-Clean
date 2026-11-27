package hackclient.rise;

import net.minecraft.block.BlockAir;
import net.minecraft.util.AxisAlignedBB;

public class Flight_VerusMode extends aks<FlightModule> {
   private final BooleanModeValue KN = new BooleanModeValue("Sub-Mode", this).add(new SubMode("Fast")).cr("Fast");
   private int hV = 0;
   @EventLink
   public final dk<ej> KO = var1x -> {
      if (this.KN.xq().getName().equals("Fast") && aHu.aLB.ckO.RQ() && aHu.bki.aUE % 2 == 0) {
         aHu.bki.ug = 0.42F;
      }

      this.hV++;
   };
   @EventLink
   public final dk<Event_fa> KP = var1x -> {
      if (this.KN.xq().getName().equals("Fast")) {
         if (aHu.bki.aO && this.hV % 14 == 0) {
            var1x.setPosY(0.42F);
            ait.strafe(0.69);
            aHu.bki.ug = -(aHu.bki.gX - Math.floor(aHu.bki.gX));
         } else if (aHu.bki.aO) {
            ait.strafe(1.01 + ait.speedPotionAmp(0.15));
         } else {
            ait.strafe(0.41 + ait.speedPotionAmp(0.05));
         }

         aHu.bki.setSprinting(true);
         aHu.bki.bob = true;
      }

      this.hV++;
   };
   @EventLink
   public final dk<Event_et> KQ = var1x -> {
      if (this.KN.xq().getName().equals("Fast") && (var1x.dg() instanceof BlockAir && !aHu.aLB.ckP.RQ() || aHu.aLB.ckO.RQ())) {
         double var2x = (double)var1x.dh().xf();
         double var4 = (double)var1x.dh().xg();
         double var6 = (double)var1x.dh().xj();
         if (var4 < aHu.bki.gX) {
            var1x.a(AxisAlignedBB.h(-15.0, -1.0, -15.0, 15.0, 1.0, 15.0).ag(var2x, var4, var6));
         }
      }
   };
   @EventLink
   public final dk<Event_ea> KR = var0 -> var0.setSneak(false);

   public Flight_VerusMode(String var1, FlightModule var2) {
      super(var1, var2);
   }

   @Override
   public void onDisable() {
      ait.stop();
   }
}
