package hackclient.rise;

import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import de.florianmichael.vialoadingbase.ViaLoadingBase;

public class Scaffold__18Mode extends aks<ScaffoldModule> {
   @EventLink
   public final dk<ej> ant = var0 -> {
      if (aHu.aLB.ckO.RQ()) {
         if (aHu.bki.aO && !ait.enoughMovementForSprinting()) {
            aHu.bki.jump();
         }

         if (ViaLoadingBase.getInstance().getTargetVersion().olderThan(ProtocolVersion.v1_18)) {
            if (aHu.bki.tT == 4 && ait.speed() == 0.0) {
               aHu.bki.ug -= 0.03;
            }

            if (aHu.bki.tT == 5 && ait.speed() == 0.0) {
               aHu.bki.ug -= 0.5;
            }
         }
      }
   };

   public Scaffold__18Mode(String var1, ScaffoldModule var2) {
      super(var1, var2);
   }
}
