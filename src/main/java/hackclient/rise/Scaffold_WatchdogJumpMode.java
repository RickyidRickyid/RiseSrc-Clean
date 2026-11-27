package hackclient.rise;

import java.util.Random;
import lombok.Generated;
import net.minecraft.block.BlockAir;
import net.minecraft.init.Blocks;

public class Scaffold_WatchdogJumpMode extends aks<ScaffoldModule> {
   private boolean HL = false;
   private boolean gD = false;
   private boolean amA = false;
   private int amB = -1;
   public static boolean amC = false;
   public static boolean amD = false;
   public static boolean amE = false;
   public static boolean amF = false;
   private int amG = 0;
   private int amx;
   public final BooleanValue amH = new BooleanValue("Place Extra blocks", this, false);
   private final vx amI;
   @EventLink(
      cH = 3
   )
   public final dk<ej> amJ = var1x -> {
      this.xk().ajF = 1;
      if (Math.abs(aHu.bki.ug) < 0.1 && aHu.bki.tT < 2) {
      }

      float var2x = aHu.bki.pn;
      float var3 = net.minecraft.util.bt.bN(var2x);
      boolean var4 = Math.abs(var3 % 90.0F) <= 10.0F || Math.abs(var3 % 90.0F) >= 80.0F;
      double var5 = net.minecraft.util.bt.aM(Math.toDegrees(ait.direction()));
      double var7 = net.minecraft.util.bt.aM(Math.toDegrees(Math.atan2(aHu.bki.uh, aHu.bki.uf)) - 90.0);
      if (Math.abs(var5 - var7) < 5.0 && aHu.bki.abP > 7 && !aHu.aLB.ckS.RQ() && !aHu.aLB.ckP.RQ()) {
         if (aHu.bki.cuV > 2 && !aHu.aLB.ckO.RQ() && !a.a.g().c(SpeedModule.class).isEnabled() && !aHu.bki.a(net.minecraft.potion.a.djM) && aHu.bki.abP > 7) {
            ait.strafe();
            if (var4) {
               aHu.bki.uh *= 1.1225;
               aHu.bki.uf *= 1.1225;
            } else {
               aHu.bki.uh *= 1.129;
               aHu.bki.uf *= 1.129;
            }
         } else if (aHu.bki.cuV > 2
            && !aHu.aLB.ckO.RQ()
            && !a.a.g().c(SpeedModule.class).isEnabled()
            && aHu.bki.a(net.minecraft.potion.a.djM)
            && aHu.bki.b(net.minecraft.potion.a.djM).dkA + 1 >= 2
            && aHu.bki.abP > 7) {
            ait.strafe();
            aHu.bki.uh *= 1.1055;
            aHu.bki.uf *= 1.1055;
         } else if (aHu.bki.cuV > 2
            && !aHu.aLB.ckO.RQ()
            && !a.a.g().c(SpeedModule.class).isEnabled()
            && aHu.bki.a(net.minecraft.potion.a.djM)
            && aHu.bki.b(net.minecraft.potion.a.djM).dkA + 1 == 1
            && aHu.bki.abP > 7) {
            ait.strafe();
            aHu.bki.uh *= 1.098;
            aHu.bki.uf *= 1.098;
         }
      }

      if (!aHu.aLB.ckP.RQ()) {
         int var9 = aHu.bki.aUE;
         if (!this.e(FlightModule.class).isEnabled()
            && !this.e(LongJumpModule.class).isEnabled()
            && !bb.a(true, true, false, true, false)
            && Math.random() > 0.5
            && amE
            && ait.isMoving()
            && !(aHu.bki.VW().bP() instanceof net.minecraft.item.cp)) {
            Random var11 = new Random();
            var11.nextFloat();
            var11.nextFloat();
            amE = false;
         }

         if ((this.amB == -1 || var9 - this.amB < 4) && this.amB == -1) {
            this.amB = var9;
         }

         if (aHu.bki.aO) {
            ait.strafe();
         }

         if (this.gD && !aHu.aLB.ckO.RQ()) {
            Scaffold_WatchdogMode_3.anA = aHu.bki.pn;
            Scaffold_WatchdogMode_3.qJ = 17;
            Scaffold_WatchdogMode_3.hV = 0;
            ait.stop();
            this.gD = false;
            bs.a(new Vector2f((float)((double)aHu.bki.pn + (Math.random() - 0.5) * 3.0), 90.0F), 10.0, cb.gH);
            if (!(aiv.p(aHu.bki.gW, aHu.bki.aI - 2.0, aHu.bki.gX) instanceof BlockAir)) {
               this.xk().OC = aHu.bki.aI - 1.0;
            }
         }

         if (aHu.aLB.ckO.RQ()) {
            this.gD = true;
         }
      }
   };
   @EventLink(
      cH = 2
   )
   public final dk<Event_ek> amK = var1x -> {
      boolean var2x = aHu.bki.aI == this.xk().OC;
      if (!this.amH.xq()) {
         var2x = true;
      }

      label161: {
         bu var10000 = this.d(bu.class);
         if (bu.bO() == null
            || !(aHu.bki.gX > this.xk().OC)
            || !(aHu.bki.gX + ait.predictedMotion(aHu.bki.ug, 2) < this.xk().OC + 1.0)
            || this.amA && !amC
            || !a.a.g().c(SpeedModule.class).isEnabled()
            || this.e(ScaffoldModule.class).aiO.xq().getName().equals("Auto Jump")) {
            var10000 = this.d(bu.class);
            if (bu.bO() == null
               || !(aHu.bki.gX > this.xk().OC)
               || !(aHu.bki.gX + ait.predictedMotion(aHu.bki.ug, 2) < this.xk().OC + 1.0)
               || !this.e(ScaffoldModule.class).aiO.xq().getName().equals("Auto Jump")) {
               break label161;
            }
         }

         var10000 = this.d(bu.class);
         bu.setSlot(aiy.wr());
      }

      if (a.a.g().c(SpeedModule.class).isEnabled()) {
         var2x = false;
      }

      if (this.amA) {
         var2x = true;
      }

      if (aHu.bki.tT > 8) {
         this.amA = false;
      }

      if ((aiv.af(2.0) || aiv.af(1.0) || aiv.af(0.0) || aiv.af(3.0) || aHu.aLB.ckO.RS() || aHu.bki.a(net.minecraft.potion.a.djM) || this.gD) && aHu.bki.cuV < 1
         )
       {
         aHu.bki.cvk = false;
      }

      if (aHu.aLB.ckO.RS()
         && aHu.bki.aO
         && !this.gD
         && (amD || this.e(ScaffoldModule.class).aiO.xq().getName().equals("Auto Jump"))
         && !a.a.g().c(SpeedModule.class).isEnabled()) {
         amD = false;
         ait.strafe(ait.vX() * 0.9);
         if (this.e(ScaffoldModule.class).aiO.xq().getName().equals("Auto Jump")) {
            ait.strafe(ait.getAllowedHorizontalDistance() - 0.001);
         }
      }

      if (aHu.bki.tT == 4
         && !aHu.aLB.ckO.RQ()
         && !a.a.g().c(SpeedModule.class).isEnabled()
         && !var2x
         && this.e(ScaffoldModule.class).aiO.xq().getName().equals("Auto Jump")) {
         aHu.bki.ug -= 0.19;
      }

      if (aHu.bki.tT == 1 && !aHu.aLB.ckO.RQ()) {
         ait.strafe();
      }

      if (aiv.q(0.0, aHu.bki.ug, 0.0) != Blocks.cOs && aHu.bki.tT > 2) {
         ait.strafe();
      }

      if ((!var2x || aHu.aLB.ckO.RQ() || aHu.bki.aO || this.e(SpeedModule.class).isEnabled() || !this.amH.xq())
         && var2x
         && !aHu.aLB.ckO.RQ()
         && !aHu.bki.aO
         && this.amH.xq()) {
      }

      if (var2x && aHu.bki.aO && !aHu.aLB.ckO.RQ()) {
         this.amG++;
      }

      if (!var2x) {
         this.amG = 0;
      }
   };
   @EventLink
   public final dk<Event_fi> amL = var1x -> {
      if (var1x.ds() instanceof net.minecraft.network.play.server.an) {
         amE = true;
         this.amx++;
      }
   };
   @EventLink
   public final dk<Event_ep> amM = var1x -> {
      if (!this.e(ScaffoldModule.class).aiO.xq().getName().equals("Auto Jump")
         && aHu.bki.aO
         && this.amA
         && amC
         && !a.a.g().c(SpeedModule.class).isEnabled()
         && !aHu.aLB.ckO.RQ()) {
         amC = false;
      }
   };

   public Scaffold_WatchdogJumpMode(String var1, ScaffoldModule var2) {
      super(var1, var2);
      this.amI = new vx(var2);
   }

   @Override
   public void onEnable() {
      amE = false;
      amF = false;
      if (!this.e(ScaffoldModule.class).aiO.xq().getName().equals("Auto Jump")) {
         if (aHu.bki.cuV > 9) {
            amC = true;
            this.amA = true;
         }
      } else {
         aHu.bki.cvk = false;
      }

      amD = true;
      this.gD = false;
      if (!aHu.bki.aO && !aHu.aLB.ckO.RQ()) {
         aHu.bki.uf *= 0.0;
         aHu.bki.uh *= 0.0;
      }

      this.amB = -1;
      this.amx = 0;
      amD = true;
   }

   @Override
   public void onDisable() {
      this.HL = false;
      amE = false;
      aHu.bki.cvk = false;
      amC = false;
      this.amA = false;
      if (aHu.bki.abP < 20) {
      }

      float var1 = aHu.bki.pn;
      float var2 = net.minecraft.util.bt.bN(var1);
      boolean var3 = Math.abs(var2 % 90.0F) <= 10.0F || Math.abs(var2 % 90.0F) >= 80.0F;
      if (var3) {
         if (aHu.bki.cuV > 2 && aHu.bki.aUE % 3 == 1) {
            aHu.bka.dDF = 0.5F;
            ahu.m(new net.minecraft.network.play.client.e(aHu.bki.aO));
         } else if (aHu.bki.cuV > 2 && aHu.bki.aUE % 3 == 2) {
            aHu.bka.dDF = 0.33F;
            ahu.m(new net.minecraft.network.play.client.e(aHu.bki.aO));
            ahu.m(new net.minecraft.network.play.client.e(aHu.bki.aO));
         } else if (aHu.bki.cuV > 2) {
            aHu.bka.dDF = 0.5F;
            ahu.m(new net.minecraft.network.play.client.e(aHu.bki.aO));
         }
      } else if (aHu.bki.cuV > 2) {
         aHu.bka.dDF = 0.33F;
         ahu.m(new net.minecraft.network.play.client.e(aHu.bki.aO));
         ahu.m(new net.minecraft.network.play.client.e(aHu.bki.aO));
      }

      amD = false;
      if (this.gD) {
      }

      bm.dispatch();
   }

   @Generated
   public vx ll() {
      return this.amI;
   }
}
