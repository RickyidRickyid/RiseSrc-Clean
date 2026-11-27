package de.florianmichael.viamcp.fixes;

import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import de.florianmichael.vialoadingbase.ViaLoadingBase;
import net.minecraft.client.d;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.ce;
import net.minecraft.util.cf;

public class AttackOrder {
   private static final d mc = d.BL();

   public static void sendConditionalSwing(ce var0) {
      if (var0 != null && var0.dCK != cf.dCP) {
         mc.bki.swingItem();
      }
   }

   public static void sendFixedAttack(EntityPlayer var0, Entity var1) {
      if (ViaLoadingBase.getInstance().getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_8)) {
         mc.bki.swingItem();
         mc.bjS.a(var0, var1);
      } else {
         mc.bjS.a(var0, var1);
         mc.bki.swingItem();
      }
   }
}
