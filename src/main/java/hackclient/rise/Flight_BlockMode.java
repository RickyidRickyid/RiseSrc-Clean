package hackclient.rise;

import net.minecraft.block.BlockAir;
import net.minecraft.item.af;
import net.minecraft.util.Vec3;

public class Flight_BlockMode extends aks<FlightModule> {
   @EventLink
   public final dk<Event_ek> FE = var1x -> {
      bu var10000 = this.d(bu.class);
      bu.setSlot(aiy.wr());
   };
   @EventLink
   public final dk<ej> FF = var1x -> {
      if (aHu.aLB.ckO.RQ() && aiv.ay(3) && aHu.bki.ae > 15) {
         if (Math.abs(ait.predictedMotion(0.42F) - aHu.bki.ug) < 1.0E-4) {
            var1x.setOnGround(true);
         } else {
            ChatUtil.b("Not Set");
            aHu.bki.ug = 0.42F;
         }

         aHu.bki.ug = 0.42F;
      }

      bu var10000 = this.d(bu.class);
      if (bu.bO() != null) {
         var10000 = this.d(bu.class);
         if (bu.bO().bP() instanceof af && aiv.q(0.0, -1.0, 0.0) instanceof BlockAir) {
            ahu.m(new net.minecraft.network.play.client.m());
            aHu.bjS
               .a(
                  aHu.bki,
                  aHu.bkd,
                  aHu.bki.acA(),
                  new net.minecraft.util.b(aHu.bki.gW, Math.floor(aHu.bki.gX) - 1.0, aHu.bki.gY),
                  net.minecraft.util.ao.dzH,
                  new Vec3(aHu.bki.gW, Math.floor(aHu.bki.gX) - 1.0, aHu.bki.gY)
               );
         }
      }
   };

   public Flight_BlockMode(String var1, FlightModule var2) {
      super(var1, var2);
   }
}
