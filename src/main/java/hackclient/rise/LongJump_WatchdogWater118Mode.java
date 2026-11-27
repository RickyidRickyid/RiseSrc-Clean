package hackclient.rise;

import java.util.ArrayList;
import java.util.Objects;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.t;

public class LongJump_WatchdogWater118Mode extends aks<LongJumpModule> {
   private boolean MT;
   private boolean HL;
   private int MU;
   private int MV;
   @EventLink(
      cH = 3
   )
   public final dk<ej> Nj = var1x -> {
      if (!aHu.bki.cvU) {
         this.MU++;
      } else {
         ait.strafe();
         this.MU = 0;
      }

      if (aHu.bki.ae == 0 && this.MT) {
         aHu.bki.uf *= 4.1;
         aHu.bki.uh *= 4.1;
         ait.strafe();
      } else if (aHu.bki.ae == 0) {
         ait.strafe();
      }

      var1x.setSprinting(true);
      if (!aHu.bki.cvU) {
         aHu.bki.ug += 0.0281;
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
         case 9:
         case 10:
         case 12:
         case 13:
         case 14:
         case 15:
         case 16:
         case 17:
         case 18:
         case 19:
         case 20:
         default:
            break;
         case 7:
            aHu.bki.ug = 0.03;
            break;
         case 8:
            aHu.bki.ug = 0.03;
            break;
         case 11:
            aHu.bki.ug += 0.01;
      }
   };
   private final ArrayList<Packet<?>> Nk = new ArrayList<>();
   private boolean dj;
   private boolean tv;
   private boolean vs;
   int Lr = -1;
   double jz;
   double Lt = -1.0;
   private int dE;
   private int hV;
   @EventLink
   public final dk<Event_ep> Nl = var0 -> {
      if (aHu.bki.cvU) {
         ait.stop();
         aHu.bka.dDF = 0.33F;
         ahu.m(new net.minecraft.network.play.client.e(true));
         ahu.m(new net.minecraft.network.play.client.f(aHu.bki.gW, aHu.bki.gX + 0.068, aHu.bki.gY, true));
      }

      if (ait.speed() < 0.205) {
      }
   };
   @EventLink(
      cH = 2
   )
   public final dk<Event_fi> Nm = var1x -> {
      if (!this.tv) {
         Packet var10000 = var1x.ds();
         Objects.requireNonNull(var10000);
         Object var2x = var10000;
         switch (var2x) {
            case t var4:
               if (!var1x.isCancelled() && var4.getEntityID() == aHu.bki.getEntityId()) {
                  new Vector2d(aHu.bki.uf, aHu.bki.uh);
                  this.Lt = (double)var4.ahB() / 8000.0;
                  this.Lt = (double)var4.ahA() / 8000.0;
                  var1x.cF();
                  this.dj = true;
                  this.Nk.add(var4);
               }
               break;
            case net.minecraft.network.play.server.bc var5:
               if (this.dj) {
                  this.Nk.add(var5);
                  var1x.cF();
               }
               break;
         
            default:
               break;
         }
      }
   };
   @EventLink
   public final dk<Event_ea> Nn = var0 -> {
      if (aHu.bki.cvU) {
         var0.setJump(true);
      }
   };
   @EventLink
   public final dk<Event_ee> No = var0 -> {
   };
   @EventLink
   public final dk<Event_dx> Np = var1x -> {
      if (var1x.cO() == this.xk().getKey() && !this.HL) {
         var1x.cF();
         this.HL = true;
      }
   };
   @EventLink(
      cH = 4
   )
   public final dk<Event_ek> Nq = var1x -> {
      if (this.dj && !aHu.bki.cvU) {
         aHu.bki.ae = 0;
         this.vs = true;
         this.dj = false;
         this.tv = true;
         new Vector2d(aHu.bki.uf, aHu.bki.uh);
         this.Nk.forEach(ahu::q);
         if (this.Lt > 0.41) {
            this.MV++;
         }

         if (this.MV == 2) {
            this.MT = true;
         }

         this.Nk.clear();
         if (!this.MT) {
            aHu.bki.uf *= 1.3;
            aHu.bki.uh *= 1.3;
         } else {
            aHu.bki.uf *= 1.1;
            aHu.bki.uh *= 1.1;
         }

         this.tv = false;
      }
   };

   public LongJump_WatchdogWater118Mode(String var1, LongJumpModule var2) {
      super(var1, var2);
   }

   @Override
   public void onEnable() {
      this.Nk.forEach(ahu::q);
      this.Nk.clear();
      if (aHu.bki.aO) {
         ait.stop();
      }

      bd.cY = 0.0F;
   }

   @Override
   public void onDisable() {
      this.Nk.forEach(ahu::q);
      this.Nk.clear();
      this.MT = false;
      this.MV = 0;
      ait.stop();
   }
}
