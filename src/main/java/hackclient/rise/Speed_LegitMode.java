package hackclient.rise;

import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import de.florianmichael.vialoadingbase.ViaLoadingBase;

public class Speed_LegitMode extends aks<SpeedModule> {
   private final BooleanModeValue St = new BooleanModeValue("Rotation Exploit Mode", this)
      .add(new SubMode("Off"))
      .add(new SubMode("Rotate (Fully Legit)"))
      .add(new SubMode("Speed Equivalent (Almost legit, Very hard to flag)"))
      .cr("Speed Equivalent (Almost legit, Very hard to flag)");
   private final BooleanValue Su = new BooleanValue("CPU SpeedUp Exploit", this, true);
   private final BooleanValue Sv = new BooleanValue("No Jump Delay", this, true);
   @EventLink(
      cH = 1
   )
   public final dk<Event_ek> Sw = var1x -> {
      label47: {
         String var2x = this.St.xq().getName();
         byte var3 = -1;
         label43:
         switch (var2x.hashCode()) {
            case -1678930839:
               if (!var2x.equals("Speed Equivalent (Almost legit, Very hard to flag)")) {
                  break label47;
               }

               var3 = 1;
            default:
               switch (var3) {
                  case 0:
                     break label43;
                  case 1:
                     ait.useDiagonalSpeed();
                  default:
                     break label47;
               }
            case 732128041:
               if (!var2x.equals("Rotate (Fully Legit)")) {
                  break label47;
               }

               boolean var4 = false;
         }

         if ((!KillAuraModule.mD || !this.e(KillAuraModule.class).isEnabled()) && !aHu.bki.aO && !aHu.aLB.ckN.RQ() && !aHu.aLB.ckL.RQ() && aHu.bki.abP > 5) {
            bs.a(new Vector2f(aHu.bki.pn + 45.0F, aHu.bki.po), 10.0, cb.gH);
         }
      }

      if (this.Sv.xq()) {
         aHu.bki.cyD = 0;
      }

      if (this.Su.xq()) {
         aHu.bka.dDF = 1.004F;
      }
   };
   @EventLink
   dk<Event_fj> Sx = var0 -> {
      boolean var1x = aHu.bki.isSprinting();
      if (aHu.bki.isSprinting() && !var1x) {
      }
   };
   @EventLink(
      cH = 4
   )
   public final dk<Event_ep> Sy = var1x -> {
      if (aHu.bki.cvm && !this.e(ScaffoldModule.class).isEnabled()) {
      }

      if (!ViaLoadingBase.getInstance().getTargetVersion().newerThanOrEqualTo(ProtocolVersion.v1_21_2)
         && aHu.bki.ae > 2
         && aHu.bki.abP > 2
         && ViaLoadingBase.getInstance().getTargetVersion().newerThanOrEqualTo(ProtocolVersion.v1_19_4)) {
         ait.moveFlying(1.0E-5);
      }

      if (ViaLoadingBase.getInstance().getTargetVersion().equalTo(ProtocolVersion.v1_8)) {
      }

      if (aHu.bki.aO && ait.isMoving() && aHu.aLB.ckO.RQ() && !aHu.bki.cvU) {
         aHu.bki.jump();
      }
   };

   public Speed_LegitMode(String var1, SpeedModule var2) {
      super(var1, var2);
   }
}
