package hackclient.rise;

import net.minecraft.block.BlockBarrier;
import net.minecraft.block.BlockGlass;

public class Phase_WatchdogBlinkMode extends aks<PhaseModule> {
   private boolean QT;
   private final rip.vantage.commons.util.time.a QU = new rip.vantage.commons.util.time.a();
   private final NoFall_WatchdogBlinkMode QV = null;
   @EventLink
   public final dk<Event_ek> QW = var1x -> {
      if (this.QT && !this.QU.T(4000L)) {
         bm.blink();
      }
   };
   @EventLink
   public final dk<Event_et> QX = var1x -> {
      if (this.QT && bm.enabled && var1x.dg() instanceof BlockGlass) {
         var1x.cF();
      }

      if (this.QT && bm.enabled && var1x.dg() instanceof BlockBarrier) {
         var1x.cF();
      }
   };
   @EventLink
   public final dk<Event_fi> QY = var1x -> {
      if (var1x.ds() instanceof net.minecraft.network.play.server.c var3) {
         label61: {
            String var4 = var3.Ey().asc();
            byte var6 = -1;
            switch (var4.hashCode()) {
               case -1374273025:
                  if (!var4.equals("§r§e§r§eThe game starts in §r§a§r§c3§r§e seconds!§r§e§r")) {
                     return;
                  }

                  var6 = 4;
                  break;
               case -1013464198:
                  if (!var4.equals("The game starts in 3 seconds!")) {
                     return;
                  }

                  var6 = 3;
                  break;
               case -815930779:
                  if (!var4.equals("§r§r§r                               §r§f§lSkyWars Duel§r")) {
                     return;
                  }

                  boolean var10 = true;
                  break label61;
               case 445216674:
                  if (!var4.equals("Cages opened! FIGHT!")) {
                     return;
                  }

                  boolean var9 = false;
                  break label61;
               case 1119124025:
                  if (!var4.equals("§r§eCages open in: §r§c3 §r§eseconds!§r")) {
                     return;
                  }

                  var6 = 5;
                  break;
               case 1865777181:
                  if (!var4.equals("§r§eCages opened! §r§cFIGHT!§r")) {
                     return;
                  }

                  var6 = 2;
                  break label61;
               case 1915313797:
                  if (!var4.equals("The games begin in 3 seconds!")) {
                     return;
                  }

                  var6 = 6;
               default:
                  switch (var6) {
                     case 0:
                     case 1:
                     case 2:
                        break label61;
                     case 3:
                     case 4:
                     case 5:
                        break;
                     case 6:
                        this.QT = true;
                        this.QU.aX();
                        return;
                     default:
                        return;
                  }
            }

            this.QT = true;
            this.QU.aX();
            return;
         }

         this.QT = false;
      }
   };
   @EventLink
   public final dk<Event_el> QZ = Event_dh::cF;

   public Phase_WatchdogBlinkMode(String var1, PhaseModule var2) {
      super(var1, var2);
   }
}
