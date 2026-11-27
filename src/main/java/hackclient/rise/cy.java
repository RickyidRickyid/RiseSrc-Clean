package hackclient.rise;

import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import de.florianmichael.vialoadingbase.ViaLoadingBase;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.aa;
import net.minecraft.network.play.client.z;

public final class cy extends am {
   public static double il = 0.0;
   private boolean im;
   @EventLink(
      cH = 0
   )
   public final dk<Event_fj> in = var1 -> {
      TerrainSpeedModule var2 = this.e(TerrainSpeedModule.class);
      if (aHu.bki.aUE < 2) {
         il = 0.0;
      }

      if ((
            ViaLoadingBase.getInstance().getTargetVersion().newerThan(ProtocolVersion.v1_8)
               || "Bloxd".equals(var2.Fg.xq().getName()) && var2.isEnabled() && !this.e(LongJumpModule.class).isEnabled()
         )
         && var1.ds() instanceof net.minecraft.network.play.client.e var4) {
         if ("Bloxd".equals(var2.Fg.xq().getName()) && var2.isEnabled() && !this.e(LongJumpModule.class).isEnabled() && !var4.isMoving() && aHu.bki.abP > 2) {
            il++;
            var1.cF();
         }

         il = il - ((double)aHu.bka.dDF - 1.6);
         if (!var4.isMoving() && !var4.isRotating() && var4.aO == this.im) {
            var1.cF();
         }

         this.im = var4.aO;
      }

      if (ViaLoadingBase.getInstance().getTargetVersion().newerThan(ProtocolVersion.v1_8)) {
         Packet var5 = var1.ds();
         if (var5 instanceof net.minecraft.network.play.client.i var6
            && (
               var6.agI() == net.minecraft.network.play.client.j.deq
                  || var6.agI() == net.minecraft.network.play.client.j.dep
                  || var6.agI() == net.minecraft.network.play.client.j.der
                  || var6.agI() == net.minecraft.network.play.client.j.deu
            )
            && BreakerModule.aeO != null) {
         }

         if (BreakerModule.aeO != null && !this.e(BreakerModule.class).aeH.xq()) {
         }

         if (!(var5 instanceof net.minecraft.network.play.client.r)
            && (!(var5 instanceof z) || ((z)var5).agT() != aa.dfh)
            && var5 instanceof net.minecraft.network.play.client.q) {
         }

         if (var5 instanceof net.minecraft.network.play.client.c var7
            && var7.agC() == net.minecraft.network.play.client.d.dek
            && (!(il < 10.0) || this.e(KillAuraModule.class).isEnabled())
            && il < 1.0
            && this.e(KillAuraModule.class).isEnabled()) {
         }
      }
   };
   @EventLink
   public final dk<Event_ek> io = var1 -> {
      if (!this.e(KillAuraModule.class).isEnabled() ? il < 10.0 : il < 1.0) {
      }
   };
}
