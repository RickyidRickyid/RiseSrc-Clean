package hackclient.rise;

import net.minecraft.block.Block;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.network.Packet;

public class InventoryMove_WatchdogMode extends aks<InventoryMoveModule> {
   private boolean Mj = false;
   private boolean Mk = false;
   private long Ml = 0L;
   private float jp;
   private float jq;
   public static boolean Mm;
   public static boolean Mn;
   int dm;
   int Mo;
   private final net.minecraft.client.settings.d[] Mp = new net.minecraft.client.settings.d[]{aHu.aLB.ckK, aHu.aLB.ckM, aHu.aLB.ckN, aHu.aLB.ckL, aHu.aLB.ckO};
   public final BooleanValue Mq = new BooleanValue("Prediction Mode", this, false);
   public final NumberValue Mr = new NumberValue("Ticks", this, 1, 1, 20, 1);
   public final BooleanValue Ms = new BooleanValue("Measure Chest Open", this, true);
   private int Mt;
   private int Mu = -1;
   private int Mv = -1;
   private int Mw = -1;
   private net.minecraft.util.b Mx;
   private net.minecraft.util.b My;
   private String Mz = "unknown";
   private String MA = "unknown";
   private boolean MB;
   private boolean MD;
   @EventLink
   private final dk<ej> ME = var1x -> {
      if (aHu.bkp != null && !(aHu.bkp instanceof net.minecraft.client.gui.f) && aHu.bkp != this.v()) {
         if (aHu.bkp instanceof net.minecraft.client.gui.inventory.h) {
         }

         for (net.minecraft.client.settings.d var5 : this.Mp) {
            var5.az(net.minecraft.client.settings.a.a(var5));
         }

         if (Mn && aHu.bki.aUE % 2 == 0) {
         }
      }
   };
   @EventLink
   private final dk<Event_fj> MF = var1x -> {
      Packet var2x = var1x.ds();
      if (!var1x.isCancelled() && aHu.bki != null && aHu.bkd != null && this.Ms.xq() && var2x instanceof net.minecraft.network.play.client.k var5) {
         net.minecraft.util.b var7 = var5.yY();
         if (!(aHu.bkp instanceof net.minecraft.client.gui.inventory.h) && this.h(var7)) {
            this.My = var7;
            this.MA = "C08 at " + var7;
            this.MB = true;
         }
      } else if (!var1x.isCancelled() && aHu.bki != null && aHu.bkd != null && this.Ms.xq() && var2x instanceof net.minecraft.network.play.client.c var3) {
         Entity var4 = var3.j(aHu.bkd);
         if (!(aHu.bkp instanceof net.minecraft.client.gui.inventory.h) && var3.agC() != net.minecraft.network.play.client.d.dek && this.o(var4)) {
            this.My = null;
            this.MA = "C02 at " + var4.yH() + " (" + var4.getEntityId() + ")";
            this.MB = true;
         }
      }

      if (var2x instanceof net.minecraft.network.play.client.r var6
         && aHu.bkp instanceof net.minecraft.client.gui.inventory.q
         && var6.getMode() < 1
         && var6.agP() != null) {
         Mm = true;
      }
   };
   @EventLink
   public final dk<ej> MG = var1x -> {
      if (!(aHu.bkp instanceof net.minecraft.client.gui.inventory.q)) {
         Mm = false;
      }

      if (aHu.bkp instanceof net.minecraft.client.gui.inventory.q var2x && !Mm && !bb.a(false, false, false, false, true)) {
         aHu.bki.bnB.v(new net.minecraft.network.play.client.q(var2x.bzG.cWb));
      }

      if ((aHu.bkp instanceof net.minecraft.client.gui.inventory.h || Mm) && !this.Mq.xq()) {
         if (this.e(SpeedModule.class).isEnabled() && !this.Mj) {
            aHu.bki.uh *= -0.1;
            aHu.bki.uf *= -0.1;
            this.Mj = true;
         }

         if (aHu.bki.cuV < 10 && !(Math.abs(aHu.bki.gX - (double)Math.round(aHu.bki.gX)) > 0.03) && !(aHu.bkp instanceof net.minecraft.client.gui.inventory.h)) {
            ait.strafe(0.0365);
         } else if (!aHu.bki.aO) {
            ait.stop();
         } else if (aHu.bki.a(net.minecraft.potion.a.djM) && 1 + aHu.bki.b(net.minecraft.potion.a.djM).ajR() > 1) {
            ait.strafe(0.0185 * (double)(1 + aHu.bki.b(net.minecraft.potion.a.djM).ajR()));
         } else if (aHu.bki.a(net.minecraft.potion.a.djM) && 1 + aHu.bki.b(net.minecraft.potion.a.djM).ajR() == 1) {
            ait.strafe(0.0635 * (double)(1 + aHu.bki.b(net.minecraft.potion.a.djM).ajR()));
         } else {
            ait.strafe(0.09);
         }

         if (aHu.bki.cyn && aHu.bki.aO) {
            ait.stop();
         } else if (aHu.bki.cyn) {
            ait.stop();
         }

         ait.preventDiagonalSpeed();
      } else if (this.Mj) {
         this.e(SpeedModule.class).setEnabled(true);
         this.Mj = false;
      }

      if ((aHu.bkp instanceof net.minecraft.client.gui.inventory.h || Mm) && this.Mq.xq() && !aHu.bki.a(net.minecraft.potion.a.djM)) {
         var1x.setSprinting(false);
         aHu.aLB.ckQ.az(false);
         aHu.aLB.ckO.az(false);
         net.minecraft.client.settings.d[] var7 = new net.minecraft.client.settings.d[]{aHu.aLB.ckK, aHu.aLB.ckN, aHu.aLB.ckM, aHu.aLB.ckL};

         for (net.minecraft.client.settings.d var6 : var7) {
            if (var6.RQ()) {
               this.Mo++;
            }
         }
      } else if ((aHu.bkp instanceof net.minecraft.client.gui.inventory.h || Mm) && this.Mq.xq()) {
         var1x.setSprinting(false);
      }
   };
   @EventLink(
      cH = 3
   )
   dk<Event_ea> yt = var1x -> {
      this.jp = var1x.getForward();
      this.jq = var1x.getStrafe();
   };
   @EventLink(
      cH = 1
   )
   dk<Event_eo> pd = var0 -> {
      if (aHu.bkp instanceof net.minecraft.client.gui.inventory.h || Mm) {
         aHu.bki.setSprinting(false);
      }
   };
   @EventLink(
      cH = 1
   )
   dk<Event_ek> dq = var1x -> {
      if (aHu.bki != null && aHu.bkd != null && aHu.bki.aUE >= 50) {
         this.hS();
         this.hR();
         this.hT();
         net.minecraft.client.settings.d[] var2x = new net.minecraft.client.settings.d[]{aHu.aLB.ckK, aHu.aLB.ckN, aHu.aLB.ckM, aHu.aLB.ckL};
         int var3 = 0;

         for (net.minecraft.client.settings.d var7 : var2x) {
            if (var7.RQ()) {
               var3++;
            }
         }

         if ((aHu.bkp instanceof net.minecraft.client.gui.inventory.h || Mm) && var3 > 1) {
            bs.a(new Vector2f((float)Math.toDegrees(ait.h(this.jp, this.jq)), aHu.bki.po), 10.0, cb.gH);
         }
      }
   };
   @EventLink
   public final dk<Event_ea> MH = var1x -> {
      net.minecraft.client.settings.d[] var2x = new net.minecraft.client.settings.d[]{aHu.aLB.ckK, aHu.aLB.ckN, aHu.aLB.ckM, aHu.aLB.ckL};
      int var3 = 0;

      for (net.minecraft.client.settings.d var7 : var2x) {
         if (var7.RQ()) {
            var3++;
         }
      }

      if (Mn && aHu.bki.aUE % 5 != 0 && aHu.bkp instanceof net.minecraft.client.gui.inventory.h) {
         var1x.setStrafe(0.0F);
         var1x.setForward(0.0F);
      }

      if (!(aHu.bkp instanceof net.minecraft.client.gui.inventory.h)) {
         Mn = false;
      }

      if (var3 == 2) {
      }

      if (!(aHu.bkp instanceof net.minecraft.client.gui.inventory.h) && !Mm || !this.Mq.xq() || !aHu.bki.a(net.minecraft.potion.a.djM) && aHu.bki.aO) {
         if (Mm && !this.Mk) {
            var1x.setStrafe(0.0F);
            var1x.setForward(0.0F);
            if (this.Ml == 0L) {
               this.Ml = System.currentTimeMillis();
            }
         } else {
            this.Ml = 0L;
         }
      } else {
         var1x.setStrafe(0.0F);
         var1x.setForward(0.0F);
      }

      if (this.Ml != 0L && System.currentTimeMillis() - this.Ml >= 60L) {
         this.Mk = true;
         this.Ml = 0L;
      }

      if (!(aHu.bkp instanceof net.minecraft.client.gui.inventory.h) && !Mm) {
         this.Mk = false;
      }
   };
   @EventLink
   public final dk<Event_fa> MI = var1x -> {
      if ((aHu.bkp instanceof net.minecraft.client.gui.inventory.h || Mm) && !this.Mq.xq() && !aHu.bki.aO) {
         var1x.setPosZ(0.0);
         var1x.setPosX(0.0);
      }
   };

   public InventoryMove_WatchdogMode(String var1, InventoryMoveModule var2) {
      super(var1, var2);
   }

   private void hR() {
      if (this.MD) {
         if (aHu.bkp instanceof net.minecraft.client.gui.inventory.h) {
            int var1 = aHu.bki.aUE - this.Mu;
            this.Mv = var1;
            if (this.Mw == -1) {
               this.Mw = aHu.bki.aUE;
            }

            this.MD = false;
         } else {
            if (aHu.bki.aUE - this.Mu > 40) {
               this.MD = false;
            }
         }
      }
   }

   private void hS() {
      if (this.MB) {
         this.Mu = aHu.bki.aUE;
         this.Mx = this.My;
         this.Mz = this.MA;
         this.MB = false;
         this.MD = true;
      }
   }

   private void hT() {
      if (!(aHu.bkp instanceof net.minecraft.client.gui.inventory.h)) {
         this.Mw = -1;
         Mn = false;
      } else {
         if (this.Mw == -1) {
            this.Mw = aHu.bki.aUE;
         }

         if (!Mn && this.Mv >= 0 && aHu.bki.aUE - this.Mw >= this.Mv - this.Mr.xq().intValue()) {
            Mn = true;
         }
      }
   }

   private boolean h(net.minecraft.util.b var1) {
      if (var1 != null && aHu.bkd != null && !var1.equals(new net.minecraft.util.b(-1, -1, -1))) {
         Block var2 = aHu.bkd.L(var1).dg();
         return var2 == Blocks.cPw || var2 == Blocks.cRy || var2 == Blocks.cRi;
      } else {
         return false;
      }
   }

   private boolean o(Entity var1) {
      if (var1 == null || var1 == aHu.bki) {
         return false;
      } else {
         return var1 instanceof EntityPlayer ? aHu.BG().d(((EntityPlayer)var1).UX()) == null : !var1.agt && this.p(var1);
      }
   }

   private boolean p(Entity var1) {
      return Math.abs(var1.gW - var1.cvC) < 0.03
         && Math.abs(var1.gX - var1.cvD) < 0.03
         && Math.abs(var1.gY - var1.cvE) < 0.03
         && Math.abs(var1.uf) < 0.03
         && Math.abs(var1.ug) < 0.03
         && Math.abs(var1.uh) < 0.03;
   }
}
