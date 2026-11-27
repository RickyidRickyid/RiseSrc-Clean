package hackclient.rise;

import java.util.ArrayList;
import java.util.Objects;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.t;

public class Jesus_WatchdogDolphin118Mode extends aks<JesusModule> {
   public static int MK = 0;
   private boolean MT;
   private boolean HL;
   private int MU;
   private int MV;
   @EventLink(
      cH = 3
   )
   public final dk<ej> MW = var1x -> {
      if (!this.e(LongJumpModule.class).isEnabled() && !this.e(FlightModule.class).isEnabled() && MK <= 30) {
         if (aHu.bki.aO) {
         }

         if (!aHu.bki.cvU) {
            this.MU++;
         } else {
            ait.strafe();
            this.MU = 0;
         }

         if (!aHu.bki.cvU && aHu.bki.aO) {
            MK = 31;
         }

         if (aHu.bki.ae == 0 && this.MT) {
            ait.strafe();
         } else if (aHu.bki.ae == 0) {
            ait.strafe();
         }

         var1x.setSprinting(true);
         if (aHu.bki.cvU) {
            MK = 0;
         } else {
            MK++;
            if (aHu.bki.ae > 1 && MK < 30) {
               aHu.bki.ug += 0.0281;
            }
         }

         if (aHu.bki.cvU) {
         }

         int var2x = aHu.bki.ae;
         switch (var2x) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
         }
      }
   };
   private final ArrayList<Packet<?>> MX = new ArrayList<>();
   private boolean dj;
   private boolean tv;
   private boolean vs;
   int Lr = -1;
   double jz;
   double Lt = -1.0;
   private int dE;
   private int hV;
   @EventLink
   public final dk<Event_ep> MY = var0 -> {
      if (aHu.bki.cvU) {
         aHu.bka.dDF = 0.5F;
         ahu.m(new net.minecraft.network.play.client.e(true));
      }

      if (aHu.bki.cvU) {
         bm.a(100, true, true, false, false, false);
         var0.setSpeed(0.2);
      }

      if (ait.speed() < 0.205) {
      }
   };
   @EventLink(
      cH = 2
   )
   public final dk<Event_fi> MZ = var1x -> {
      if (!this.tv) {
         Packet var10000 = var1x.ds();
         Objects.requireNonNull(var10000);
         Object var2x = var10000;
         switch (var2x) {
            case t var4:
               if (!var1x.isCancelled()
                  && var4.getEntityID() == aHu.bki.getEntityId()
                  && (MK < 30 || aHu.bki.cvU)
                  && ((double)var4.ahA() / 8000.0 > 0.4 || (double)var4.ahA() / 8000.0 < 0.1)) {
                  new Vector2d(aHu.bki.uf, aHu.bki.uh);
                  this.Lt = (double)var4.ahB() / 8000.0;
                  this.Lt = (double)var4.ahA() / 8000.0;
                  var1x.cF();
                  this.dj = true;
                  this.MX.add(var4);
                  if (this.Lt > 0.2) {
                     this.MV++;
                  }

                  if (this.MV == 2) {
                     this.MT = true;
                  }
               } else {
                  var1x.cF();
               }
               break;
            case net.minecraft.network.play.server.bc var5:
               if (this.dj) {
                  this.MX.add(var5);
                  var1x.cF();
               }
               break;
         
            default:
               break;
         }
      }
   };
   @EventLink
   public final dk<Event_ea> Na = var0 -> {
      if (aHu.bki.cvU) {
         var0.setJump(true);
      }
   };
   @EventLink
   public final dk<Event_ee> Nb = var0 -> {
   };
   @EventLink
   public final dk<Event_dx> Nc = var1x -> {
      if (var1x.cO() == this.xk().getKey() && !this.HL) {
         var1x.cF();
         this.HL = true;
      }
   };
   @EventLink(
      cH = 4
   )
   public final dk<Event_ek> Nd = var1x -> {
      if (this.dj && (!aHu.bki.cvU || this.MT) && MK < 30) {
         aHu.bki.ae = 1;
         this.vs = true;
         this.dj = false;
         this.tv = true;
         new Vector2d(aHu.bki.uf, aHu.bki.uh);
         this.MX.forEach(ahu::q);
         this.MT = false;
         if (aHu.bki.abP > 20 && this.Lt > 0.4) {
            aHu.bki.uf *= 1.23;
            aHu.bki.uh *= 1.23;
         }

         this.MX.clear();
         if (!this.MT) {
         }

         this.tv = false;
      }
   };

   public Jesus_WatchdogDolphin118Mode(String var1, JesusModule var2) {
      super(var1, var2);
   }

   @Override
   public void onEnable() {
      this.MX.forEach(ahu::q);
      this.MX.clear();
      bd.cY = 0.0F;
   }

   @Override
   public void onDisable() {
      this.MX.forEach(ahu::q);
      this.MX.clear();
      this.MT = false;
      this.MV = 0;
   }
}
