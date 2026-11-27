package hackclient.rise;

import net.minecraft.block.Block;
import net.minecraft.init.Blocks;

public class NoFall_WatchdogPacketMode extends aks<NoFallModule> {
   public final BooleanValue amb = new BooleanValue("Prediction", this, false);
   @EventLink
   public final dk<ej> amc = var1x -> {
      boolean var2x = false;

      for (int var3 = 0; var3 <= 200; var3++) {
         net.minecraft.client.multiplayer.j var4 = aiv.aHu.bkd;
         net.minecraft.util.b var5 = new net.minecraft.util.b(aHu.bki.gW, aHu.bki.gX - (double)var3, aHu.bki.gY);
         Block var6 = var4.L(var5).dg();
         if (var6 != Blocks.cOs || aHu.bki.aO) {
            var2x = false;
            break;
         }

         var2x = true;
      }

      if ((double)bd.cY > 3.1 + aHu.bki.ug
         && !var2x
         && !this.e(ScaffoldModule.class).isEnabled()
         && !this.e(LongJumpModule.class).isEnabled()
         && (!this.e(FlightModule.class).isEnabled() || !this.amb.xq())
         && (!this.e(SpeedModule.class).isEnabled() || !this.amb.xq())) {
         if (!this.e(DisablerModule.class).wv.xq() || !this.e(DisablerModule.class).isEnabled()) {
            var1x.setPosY(var1x.getPosY() + 1.0E-13);
         }

         ahu.m(new net.minecraft.network.play.client.e(true));
         aHu.bka.dDF = 0.5F;
         bd.cY = 0.0F;
      } else if ((double)bd.cY > 3.1 + aHu.bki.ug
         && !this.e(ScaffoldModule.class).isEnabled()
         && (!this.e(FlightModule.class).isEnabled() || !this.amb.xq())
         && (!this.e(LongJumpModule.class).isEnabled() || !a.a.g().c(LongJumpModule.class).DF.xq().getName().equals("Watchdog 2"))) {
         if (!var2x || this.e(LongJumpModule.class).isEnabled() && a.a.g().c(LongJumpModule.class).DF.xq().getName().equals("Watchdog Fire Ball 2")) {
            if (!this.e(DisablerModule.class).wv.xq() || !this.e(DisablerModule.class).isEnabled()) {
               var1x.setPosY(var1x.getPosY() + 1.0E-13);
            }

            ahu.m(new net.minecraft.network.play.client.e(true));
            aHu.bka.dDF = 0.5F;
            bd.cY = 0.0F;
         }
      } else if (a.a.g().c(LongJumpModule.class).DF.xq().getName().equals("Watchdog 2")
         && this.e(LongJumpModule.class).isEnabled()
         && (double)bd.cY > 4.0 + aHu.bki.ug) {
         var1x.setPosY(var1x.getPosY() + 1.0E-13);
         ahu.m(new net.minecraft.network.play.client.e(true));
         aHu.bka.dDF = 0.5F;
         bd.cY = 0.0F;
      }

      if ((double)bd.cY > 3.1 + aHu.bki.ug
         && !var2x
         && this.e(SpeedModule.class).isEnabled()
         && this.amb.xq()
         && (!this.e(DisablerModule.class).wv.xq() || !this.e(DisablerModule.class).isEnabled())) {
         var1x.setPosY(var1x.getPosY() + 1.0E-13);
         ahu.m(new net.minecraft.network.play.client.e(true));
         aHu.bka.dDF = 0.5F;
         bd.cY = 0.0F;
      }
   };

   public NoFall_WatchdogPacketMode(String var1, NoFallModule var2) {
      super(var1, var2);
   }
}
