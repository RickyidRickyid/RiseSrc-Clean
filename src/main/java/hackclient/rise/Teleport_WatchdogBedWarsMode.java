package hackclient.rise;

import net.minecraft.util.Vec3;

public final class Teleport_WatchdogBedWarsMode extends aks<TeleportModule> {
   public Vec3 LA = new Vec3(0.0, 0.0, 0.0);
   @EventLink
   public final dk<ej> Va = var1x -> {
      var1x.setPosY(this.LA.dDX);
      var1x.setPosX(this.LA.dDW);
      var1x.setPosZ(this.LA.dDY);
   };

   public Teleport_WatchdogBedWarsMode(String var1, TeleportModule var2) {
      super(var1, var2);
   }

   @Override
   public void onEnable() {
      this.LA = new Vec3(aHu.bki.gW, aHu.bki.gX, aHu.bki.gY);
      ChatUtil.b("Die -> Fly to where you want to teleport -> Toggle");
   }
}
