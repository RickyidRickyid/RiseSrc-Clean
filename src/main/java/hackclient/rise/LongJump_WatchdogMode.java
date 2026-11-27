package hackclient.rise;

import java.util.ArrayList;
import java.util.Objects;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.t;

public class LongJump_WatchdogMode extends aks<LongJumpModule> {
   private final ArrayList<Packet<?>> Pc = new ArrayList<>();
   private boolean dj;
   private boolean tv;
   private boolean vs;
   int Lr = -1;
   double jz;
   double Lt = -1.0;
   private int dE;
   private int hV;
   private final BooleanValue Pd = new BooleanValue("Smooth Camera", this, false);
   @EventLink(
      cH = 1
   )
   public final dk<Event_fi> Pe = var1x -> {
      if (!this.tv) {
         Packet var10000 = var1x.ds();
         Objects.requireNonNull(var10000);
         Object var2x = var10000;
         switch (var2x) {
            case t var4:
               if (!var1x.isCancelled() && var4.getEntityID() == aHu.bki.getEntityId() && !this.vs) {
                  this.Lt = aHu.bki.ug;
                  Vector2d var6 = new Vector2d(aHu.bki.uf, aHu.bki.uh);
                  aHu.bki.uf = var6.getX();
                  aHu.bki.uh = var6.getY();
                  aHu.bki.ug = this.Lt;
                  var1x.cF();
                  this.dj = true;
                  this.Pc.add(var4);
               } else if (!var1x.isCancelled() && var4.getEntityID() == aHu.bki.getEntityId()) {
                  var1x.cF();
               }
               break;
            case net.minecraft.network.play.server.bc var5:
               if (this.dj) {
                  this.Pc.add(var5);
                  var1x.cF();
               }
               break;
         
            default:
               break;
         }
      }
   };
   @EventLink
   public final dk<Event_ep> Pf = var1x -> {
      if ((aHu.bki.gX > this.jz || aHu.bki.tT < 14) && this.Pd.xq()) {
         cl.cn();
      }

      double var2x = Math.hypot(aHu.bki.uf - (aHu.bki.cvC - aHu.bki.cvF), aHu.bki.uh - (aHu.bki.cvE - aHu.bki.cvH));
      if (var2x < 0.0125) {
      }

      if (aHu.bki.ae == 1 && this.vs) {
      }

      if (aHu.bki.ae > 7 && this.vs) {
      }

      if (aHu.bki.ae <= 120 && aHu.bki.ae >= 100 && !aHu.bki.a(net.minecraft.potion.a.djM) && aHu.bki.ae != 12 && aHu.bki.ae == 13) {
      }

      ait.useDiagonalSpeed();
      if (this.dE < 4 && aHu.bki.tT == 9) {
      }

      if (!this.vs) {
         if (aHu.bki.tT == 1) {
            if (aHu.bki.a(net.minecraft.potion.a.djM) && aHu.bki.b(net.minecraft.potion.a.djM).dkA + 1 >= 2) {
               ait.strafe(0.475);
            } else if (aHu.bki.a(net.minecraft.potion.a.djM) && aHu.bki.b(net.minecraft.potion.a.djM).dkA + 1 == 1) {
               ait.strafe(0.395);
            } else {
               ChatUtil.b(ait.speed());
               ait.strafe();
            }
         }

         if (aHu.bki.ug <= 0.0) {
            aHu.bki.ug += 0.0284;
         }

         if (aHu.bki.ug < 0.0) {
         }

         if (aHu.bki.tT == 1) {
         }

         if (aHu.bki.tT == 11) {
            aHu.bki.ug += 0.0904;
         }

         if (aHu.bki.tT == 12) {
            aHu.bki.ug += 0.0904;
         }

         ait.useDiagonalSpeed();
      }
   };
   @EventLink
   public final dk<ej> Pg = var1x -> {
      if (this.Pd.xq()) {
         aHu.bki.aTt = 0.1F;
      }

      if (this.e(LongJumpModule.class).DG.xq() && !bk.bd() && aHu.bki.aO && this.dE >= 999 && !this.dj) {
         this.e(LongJumpModule.class).toggle();
      }

      if (aHu.bki.aO) {
         aHu.bki.tT = 0;
      }

      if (aHu.bki.ae == 0 && aHu.bki.a(net.minecraft.potion.a.djM)) {
         aiv.fakeDamage();
         ait.strafe();
         aHu.bki.uf *= 2.42;
         aHu.bki.uh *= 2.42;
      } else if (aHu.bki.ae == 0) {
         aiv.fakeDamage();
         ait.strafe();
         aHu.bki.uf *= 2.42;
         aHu.bki.uh *= 2.42;
      }

      if (aHu.bki.ae == 2) {
      }

      if (aHu.bki.ae == 3) {
      }

      if ((aHu.bki.ae != 1 || !aHu.bki.a(net.minecraft.potion.a.djM)) && aHu.bki.ae == 1) {
      }

      if (aHu.bki.ae == 3) {
      }

      if (aHu.bki.ae > 1 && this.vs) {
         aHu.bki.ug += 0.0284;
      }

      if (aHu.bki.aO && this.dE >= 999 && this.dj) {
         ait.strafe(ait.getAllowedHorizontalDistance() - 0.01);
         aHu.bki.jump();
      }

      aHu.bki.a(net.minecraft.potion.a.djM);
      ait.speed();
   };
   @EventLink(
      cH = 4
   )
   public final dk<Event_ei> Ph = var1x -> {
      if (aHu.bki.cxN > 0) {
         this.dE = 999;
      }

      if (this.dE < 999) {
         ait.stop();
      }

      if (this.dj && aHu.bki.tT == 15) {
         aHu.bki.ae = 0;
         this.vs = true;
         this.dj = false;
         this.tv = true;
         new Vector2d(aHu.bki.uf, aHu.bki.uh);
         this.Pc.forEach(ahu::q);
         this.Pc.clear();
         this.tv = false;
      }
   };
   @EventLink
   public final dk<Event_eh> Pi = var1x -> {
      if (this.dE == 4) {
      }
   };

   public LongJump_WatchdogMode(String var1, LongJumpModule var2) {
      super(var1, var2);
   }

   @Override
   public void onEnable() {
      this.jz = aHu.bki.gX;
      ait.stop();
      this.dj = false;
      this.tv = false;
      this.Lr = aHu.bki.cLn.cMU;
      this.vs = false;
      if (this.hM() == -1) {
         ChatUtil.b("you need a projectile in your hotbar for this");
      } else {
         int var1 = this.hM();
         if (var1 != -1) {
            bu var10000 = this.d(bu.class);
            bu.setSlot(var1);
         } else {
            ChatUtil.b("you need a projectile in your hotbar for this");
         }

         bg.damage(false);
         this.dE = 0;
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
      ait.stop();
      if (this.Lr != -1) {
         aHu.bki.cLn.cMU = this.Lr;
      }

      this.Pc.forEach(ahu::q);
      this.Pc.clear();
   }
}
