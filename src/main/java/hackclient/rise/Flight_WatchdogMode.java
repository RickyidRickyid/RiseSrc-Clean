package hackclient.rise;

import java.util.ArrayList;
import java.util.Objects;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.t;

public class Flight_WatchdogMode extends aks<FlightModule> {
   private int qK = -1;
   private int hV = -1;
   private boolean Lk;
   public static boolean Ll;
   private boolean Lm;
   private int Ln;
   private boolean Lo;
   private AntiFireBallModule Lp;
   private final ArrayList<Packet<?>> Lq = new ArrayList<>();
   rip.vantage.commons.util.time.a bN = new rip.vantage.commons.util.time.a();
   private boolean dj;
   private boolean tv;
   private boolean vs;
   int Lr = -1;
   double Ls = 0.0;
   double Lt = -1.0;
   private int dE;
   @EventLink(
      cH = 1
   )
   public final dk<Event_fi> Lu = var1x -> {
      if (!this.tv) {
         if (aHu.bki != null && aHu.bkd != null) {
            Packet var2x = var1x.ds();
            if (var2x instanceof t) {
               if (((t)var1x.ds()).getEntityID() != aHu.bki.getEntityId()) {
                  return;
               }

               if (this.Lo) {
                  this.hV = 0;
                  this.Lk = true;
                  this.Lo = false;
                  Ll = true;
               }
            }

            Packet var10000 = var1x.ds();
            Objects.requireNonNull(var10000);
            Object var3 = var10000;
            switch (var3) {
               case t var5:
                  if (!var1x.isCancelled() && var5.getEntityID() == aHu.bki.getEntityId() && !this.vs) {
                     this.Lt = aHu.bki.ug;
                     Vector2d var7 = new Vector2d(aHu.bki.uf, aHu.bki.uh);
                     aHu.bki.uf = var7.getX();
                     aHu.bki.uh = var7.getY();
                     aHu.bki.ug = this.Lt;
                     var1x.cF();
                     this.dj = true;
                     this.Lq.add(var5);
                  } else if (!var1x.isCancelled() && var5.getEntityID() == aHu.bki.getEntityId()) {
                     var1x.cF();
                  }
                  break;
               case net.minecraft.network.play.server.bc var6:
                  if (this.dj) {
                     this.Lq.add(var6);
                     var1x.cF();
                  }
                  break;
            
               default:
                  break;
            }
         }
      }
   };
   @EventLink
   public final dk<Event_fj> Lv = var1x -> {
      Packet var2x = var1x.ds();
      if (var2x instanceof net.minecraft.network.play.client.k
         && ((net.minecraft.network.play.client.k)var1x.ds()).lN() != null
         && ((net.minecraft.network.play.client.k)var1x.ds()).lN().bP() instanceof net.minecraft.item.az) {
         this.Lo = true;
         if (aHu.bki.aO) {
         }
      }
   };
   @EventLink
   public final dk<Event_ep> Lw = var0 -> {
      if (aHu.bki.cxN == 10) {
      }

      if (aHu.bki.ae == 1) {
         double var1x = net.minecraft.util.bt.aM(Math.toDegrees(ait.direction(aHu.bki.pn, (double)aHu.bki.cyp, (double)aHu.bki.cyo)));
         double var3 = (var1x + 360.0) % 360.0;
         double var5 = var3 % 90.0 / 90.0;
         double var7 = 1.05 + 0.549 * (1.0 - 4.0 * var5 * (1.0 - var5));
         if (!aHu.bki.a(net.minecraft.potion.a.djM)) {
            ait.strafe(var7);
         } else {
            ait.strafe(var7);
         }
      }

      if (aHu.bki.ae == 20 && !aHu.aLB.ckO.RS()) {
      }

      if (aHu.bki.tT > 3 && aHu.bki.tT < 33) {
         ait.strafe();
      }

      ait.useDiagonalSpeed();
      if (aHu.bki.tT == 31 && !aHu.aLB.ckO.RQ()) {
      }

      if (aHu.bki.tT == 32 && !aHu.aLB.ckO.RQ()) {
      }

      if (aHu.bki.tT == 33 && !aHu.aLB.ckO.RQ()) {
      }

      if (aHu.bki.ae == 33) {
      }
   };
   @EventLink
   public final dk<ej> Lx = var1x -> {
      if (aHu.bki.tT < 4) {
      }

      if (!this.dj && aHu.bki.tT < 7) {
         aHu.bki.cvk = true;
      }

      if (aHu.bki.tT < 2 && aHu.aLB.ckO.RS()) {
         aHu.aLB.ckO.az(false);
      }

      if (aHu.bki.aO) {
      }

      if (this.e(LongJumpModule.class).DG.xq() && !bk.bd() && aHu.bki.aO && this.dE >= 999 && !this.dj) {
      }

      if (aHu.bki.aO) {
         aHu.bki.tT = 0;
      }

      if ((aHu.bki.ae != 0 || !aHu.bki.a(net.minecraft.potion.a.djM)) && aHu.bki.ae == 0) {
      }

      if (aHu.bki.ae > 4 && aHu.bki.ae < 20 && this.vs && aHu.aLB.ckO.RQ() && !this.e(KillAuraModule.class).isEnabled()) {
         aHu.bki.ug = 0.35;
         ait.strafe();
      } else if (aHu.bki.ae > 0 && aHu.bki.ae < 21 && this.vs) {
         aHu.bki.ug = 0.005;
         ait.strafe();
      } else {
         aHu.bki.ug += 0.028;
      }

      if (aHu.bki.aO && this.vs) {
         this.e(FlightModule.class).toggle();
      }

      if (aHu.bki.ae == 3) {
      }

      if (aHu.bki.ae == 1) {
      }

      if (aHu.bki.tT == 2) {
      }

      if (aHu.bki.ae == 3) {
      }

      if (aHu.bki.aO && this.dE >= 999 && this.dj) {
      }

      if (this.dE >= 999 && this.dj && aHu.bki.tT == 0) {
         double var2x = net.minecraft.util.bt.aM(Math.toDegrees(ait.direction(aHu.bki.pn, (double)aHu.bki.cyp, (double)aHu.bki.cyo)));
         double var4 = (var2x + 360.0) % 360.0;
         double var6 = var4 % 90.0 / 90.0;
         this.Ls = 1.05 + 0.35 * (1.0 - 4.0 * var6 * (1.0 - var6));
         if (!aHu.bki.a(net.minecraft.potion.a.djM)) {
            ait.strafe(this.Ls);
         } else {
            ait.strafe(this.Ls);
         }
      }

      if (this.dE >= 999 && this.dj) {
         ait.strafe(this.Ls);
      }

      if (aHu.bki.tT == 1 && aHu.bki.a(net.minecraft.potion.a.djM)) {
      }

      if (aHu.bki.tT == 9) {
      }

      if (aHu.bki.tT == 10) {
      }

      if (aHu.bki.tT == 3) {
      }

      boolean var8 = aHu.bki.a(net.minecraft.potion.a.djM);
      ait.speed();
      if (this.Ln == 0) {
         bs.d(false);
         bs.a(new Vector2f(aHu.bki.pn - 180.0F, 89.0F), 10.0, cb.gG);
         int var5 = this.hN();
         if (var5 != -1 && var5 != aHu.bki.cLn.cMU) {
            this.qK = aHu.bki.cLn.cMU;
            aHu.bki.cLn.cMU = var5;
         }
      }

      if (this.Ln == 1) {
         if (!this.Lm) {
            ahu.m(new net.minecraft.network.play.client.k(aHu.bki.VW()));
            this.Lm = true;
            if (this.Lp != null && this.Lp.isEnabled()) {
               this.Lp.adA = 1500;
               this.Lp.adz.aX();
            }
         }
      } else if (this.Ln == 2 && this.qK != -1) {
         aHu.bki.cLn.cMU = this.qK;
         this.qK = -1;
      }

      if (this.hV > 1) {
         this.toggle();
      } else {
         if (this.Lk) {
            Ll = true;
            this.hV++;
         }

         if (this.Ln < 3) {
            this.Ln++;
         }

         if (this.Lk) {
            if (this.hV > 1) {
               Ll = this.Lk = false;
               this.hV = 0;
               return;
            }

            Ll = true;
            this.hV++;
         }

         ait.useDiagonalSpeed();
      }
   };
   @EventLink(
      cH = 4
   )
   public final dk<Event_ei> Ly = var1x -> {
      if (aHu.bki.cxN > 0) {
         this.dE = 999;
      }

      if (this.dE < 999) {
      }

      if (this.dj && aHu.bki.tT == 7) {
         aHu.bki.ae = 0;
         this.vs = true;
         this.dj = false;
         this.tv = true;
         new Vector2d(aHu.bki.uf, aHu.bki.uh);
         bm.dispatch();
         ait.strafe();
         this.Lq.forEach(ahu::q);
         aHu.bki.ug = 0.005;
         ait.strafe(1.59F);
         this.Lq.clear();
         this.tv = false;
      }
   };
   @EventLink
   public final dk<Event_eh> Lz = var1x -> {
      if (this.dE == 4) {
      }
   };

   public Flight_WatchdogMode(String var1, FlightModule var2) {
      super(var1, var2);
   }

   @Override
   public void onEnable() {
      aHu.bki.cvk = true;
      if (this.e(ScaffoldModule.class).isEnabled()) {
         this.e(ScaffoldModule.class).toggle();
      }

      this.Lp = a.a.g().c(AntiFireBallModule.class);
      this.dE = 0;
      if (this.hN() == -1) {
         ChatUtil.b("Could not find Fireball");
         this.toggle();
      } else {
         aHu.bki.uf *= -1.0;
         aHu.bki.uh *= -1.0;
         Ll = true;
         this.Ln = 0;
         this.dj = false;
         this.tv = false;
         this.Lr = aHu.bki.cLn.cMU;
         this.vs = false;
         this.hV = 0;
      }
   }

   private int hM() {
      for (int var1 = 0; var1 < 9; var1++) {
         ItemStack var2 = aHu.bki.cLn.fi(var1);
         if (var2 != null && var2.bP() == Items.cSz) {
            return var1;
         }
      }

      for (int var3 = 0; var3 < 9; var3++) {
         ItemStack var5 = aHu.bki.cLn.fi(var3);
         if (var5 != null && var5.bP() == Items.cUl) {
            return var3;
         }
      }

      for (int var4 = 0; var4 < 9; var4++) {
         ItemStack var6 = aHu.bki.cLn.fi(var4);
         if (var6 != null && var6.bP() == Items.cUj || var6 != null && var6.bP() == Items.cTX) {
            return var4;
         }
      }

      return -1;
   }

   @Override
   public void onDisable() {
      bm.dispatch();
      if (aHu.bki.aO) {
         ait.stop();
      }

      if (this.Lr != -1) {
         aHu.bki.cLn.cMU = this.Lr;
      }

      this.Lq.forEach(ahu::q);
      this.Lq.clear();
      if (this.qK != -1) {
         aHu.bki.cLn.cMU = this.qK;
      }

      this.hV = this.qK = -1;
      this.Lk = Ll = this.Lm = false;
   }

   private int hN() {
      int var1 = -1;

      for (int var2 = 0; var2 < 9; var2++) {
         ItemStack var3 = aHu.bki.cLn.fi(var2);
         if (var3 != null && var3.bP() == Items.cVf) {
            var1 = var2;
            break;
         }
      }

      return var1;
   }

   private void hO() {
      ait.strafe(1.768F);
   }
}
