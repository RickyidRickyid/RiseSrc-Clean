package hackclient.rise;

import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.network.play.client.s;

public class AntiVoid_WatchdogMode extends aks<AntiVoidModule> {
   private Vector3d Fv;
   private Vector3d EE;
   private boolean ala;
   private boolean alb;
   private int alc;
   private boolean bh;
   private final NumberValue ald = new NumberValue("Distance", this, 3, 0, 10, 0.1);
   @EventLink(
      cH = 1
   )
   public final dk<Event_fa> ale = var1x -> {
      if (aHu.bki.aUE > 75) {
         if (!this.e(FlightModule.class).isEnabled()) {
            boolean var2x = false;
            if (ait.enoughMovementForSprinting()) {
               this.bh = true;
            } else {
               this.bh = false;
            }

            for (int var3 = 0; (double)var3 <= this.ald.xq().doubleValue() * 40.0; var3++) {
               net.minecraft.client.multiplayer.j var4 = aiv.aHu.bkd;
               Vector3d var5 = ait.a(aHu.bki, new Vector2f(aHu.bki.cyo, aHu.bki.cyp), var3, true);
               net.minecraft.util.b var6 = new net.minecraft.util.b(var5.x, var5.y - (double)var3, var5.z);
               Block var7 = var4.L(var6).dg();
               if (var7 != Blocks.cOs || aHu.bki.aO) {
                  var2x = false;
                  break;
               }

               var2x = true;
            }

            if (var2x) {
               this.alc++;
            } else if (aHu.bki.aO) {
               this.alc = 0;
            }

            if (!var2x
               || this.Fv == null
               || this.EE == null
               || !((double)this.alc < 30.0 + this.ald.xq().doubleValue() * 30.0)
               || this.e(LongJumpModule.class).isEnabled()
                  && (
                     a.a.g().c(LongJumpModule.class).DF.xq().getName().equals("Watchdog Fire Ball")
                        || a.a.g().c(LongJumpModule.class).DF.xq().getName().equals("Watchdog Fire Ball 2")
                  )
               || this.e(LongJumpModule.class).isEnabled() && LongJump_Watchdog2Mode.Ou
               || this.e(FlightModule.class).isEnabled()
               || aHu.bki.cLn.fi(0) != null && aHu.bki.cLn.fi(0).bP() == Items.cUk
               || this.e(ScaffoldModule.class).isEnabled()) {
               this.alb = false;
               if (this.ala) {
                  bm.dispatch();
                  this.ala = false;
               }

               this.EE = new Vector3d(aHu.bki.uf, aHu.bki.ug, aHu.bki.uh);
               this.Fv = new Vector3d(aHu.bki.gW, aHu.bki.gX, aHu.bki.gY);
            } else if (!this.alb) {
               this.ala = true;
               bm.blink();
               bc.a(s.class, net.minecraft.network.play.client.a.class, net.minecraft.network.play.client.b.class);
               if ((double)bd.cY > this.ald.xq().doubleValue() || this.alb) {
                  ahu.n(new net.minecraft.network.play.client.f(this.Fv.x, this.Fv.y - -0.09800000190735147, this.Fv.z, false));
                  bc.cQ.clear();
                  bd.cY = 0.0F;
                  this.alb = true;
               }
            } else {
               bm.dispatch();
            }
         }
      }
   };

   public AntiVoid_WatchdogMode(String var1, AntiVoidModule var2) {
      super(var1, var2);
   }
}
