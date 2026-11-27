package hackclient.rise;

import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import de.florianmichael.vialoadingbase.ViaLoadingBase;
import java.util.Objects;
import net.minecraft.block.Block;
import net.minecraft.block.BlockAir;
import net.minecraft.util.AxisAlignedBB;

public class WallClimb_WatchdogMode extends aks<mp> {
   private double VL = 0.42;
   private boolean VM;
   @EventLink
   public final dk<ej> VN = var1x -> {
      if (aHu.bki != null) {
         if (aHu.bki.ug < 0.0) {
            this.VM = true;
         }

         if (this.VM) {
            float var2x = aHu.bki.pn;
            float var3 = aHu.bki.bnP.cyp;
            if (var3 != 0.0F) {
               var2x += var3 < 0.0F ? 180.0F : 0.0F;
               var3 = var3 < 0.0F ? -0.5F : 0.5F;
            }

            float var4 = aHu.bki.bnP.dCI;
            if (var4 != 0.0F) {
               var2x += (var4 < 0.0F ? 90.0F : -90.0F) * var3;
            }

            double var5 = Math.toRadians((double)var2x);
            var1x.setYaw(var2x);
            if (!Objects.equals(bi.dy, "35565") && !Objects.equals(bi.dx, "testnet.hypixel.net")) {
               var1x.setPosX(var1x.getPosX() - Math.sin(var5) * 1.0E-8);
               var1x.setPosZ(var1x.getPosZ() + Math.cos(var5) * 1.0E-8);
            }

            this.VM = false;
         }

         if (aHu.bki.cvm && aHu.bki.aO && !aHu.aLB.ckO.RQ()) {
            aHu.bki.jump();
         }
      }
   };
   @EventLink
   public final dk<Event_ea> VO = var0 -> {
      if (aHu.bki.cvm) {
         var0.setStrafe(0.0F);
      }
   };
   @EventLink
   public final dk<Event_ep> VP = var1x -> {
      if (aHu.bki != null) {
         if (aHu.bki.tT == 5 && ait.speed() == 0.0) {
         }

         if (aHu.bki.tT == 6 && ait.speed() == 0.0) {
         }

         if (aHu.bki.cvm && aHu.aLB.ckO.RQ() && this.VL > 0.42 && aHu.bki.aO) {
         }
      }
   };
   @EventLink
   public final dk<Event_et> VQ = var0 -> {
      if (aHu.bki != null) {
         net.minecraft.util.b var1x = var0.dh();
         if (var1x != null) {
            Block var2x = var0.dg();
            if (var2x instanceof BlockAir) {
               if (!((double)var1x.xg() >= aHu.bki.gX)) {
                  if (aHu.bki.cvm) {
                     if (!aHu.bki.isOnLadder()) {
                        double var3 = (double)((int)aHu.bki.gX) - 1.0;
                        AxisAlignedBB var5 = AxisAlignedBB.h(0.0, 0.0, 0.0, 1.0, 1.0, 1.0).ag(aHu.bki.gW, var3, aHu.bki.gY);
                        var5 = var5.af(-1.0E-7, 0.0, -1.0E-7);
                        var0.a(var5);
                     }
                  }
               }
            }
         }
      }
   };

   public WallClimb_WatchdogMode(String var1, mp var2) {
      super(var1, var2);
   }

   @Override
   public void onEnable() {
      if (ViaLoadingBase.getInstance().getTargetVersion().newerThan(ProtocolVersion.v1_8) && bi.dx != null && bi.dx.contains("hypixel")) {
         ChatUtil.b("this will only work 1.8 on hypixel");
      } else {
         ChatUtil.b("don't move horizontally while you spider and only spider on full blocks");
      }

      this.VM = false;
   }

   @Override
   public void onDisable() {
      aHu.bka.dDF = 1.0F;
      this.VM = false;
   }
}
