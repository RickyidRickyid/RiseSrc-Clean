package hackclient.rise;

import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import net.minecraft.util.Vec3;

public class NoFall_WatchdogPredictionMode extends aks<NoFallModule> {
   private boolean VM;
   @EventLink(
      cH = 0
   )
   public final dk<Event_ek> akt = var1x -> {
      boolean var2x = false;
      if (!this.e(FlightModule.class).isEnabled()) {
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

         if (aHu.bki.cvA > 3.0F && !var2x) {
            aHu.bka.dDF = 0.5F;
            Vec3 var7 = aHu.bki.aQ(1.0F);
            Vec3 var8 = new Vec3(var7.dDW, 0.0, var7.dDY);
            net.minecraft.util.ce var9 = aHu.bkd.a(var7, var8, false, false, false);
            if (var9 != null && var9.dCK == net.minecraft.util.cf.dCO && var9.dei != null) {
               ahu.m(new net.minecraft.network.play.client.f(aHu.bki.gW, var9.dei.dDX, aHu.bki.gY, true));
               aHu.bki.cvA = 0.0F;
            }
         }
      }
   };

   public NoFall_WatchdogPredictionMode(String var1, NoFallModule var2) {
      super(var1, var2);
   }
}
