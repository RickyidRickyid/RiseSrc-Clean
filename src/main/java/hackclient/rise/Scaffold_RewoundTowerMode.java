package hackclient.rise;

import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.Vec3;
import net.minecraft.world.World;

public final class Scaffold_RewoundTowerMode extends aks<ScaffoldModule> {
   @EventLink(
      cH = 0
   )
   private final dk<Event_ea> anm = var1x -> {
      if (this.gO()) {
         var1x.setJump(false);
      }
   };
   @EventLink(
      cH = 0
   )
   private final dk<Event_ep> ann = var1x -> {
      if (this.gO() && (var1x.getForward() != 0.0F || var1x.getStrafe() != 0.0F)) {
         SpeedModule var2x = this.e(SpeedModule.class);
         if (var2x == null || !var2x.isEnabled() || !var2x.hn().xq().getName().equals("NCP")) {
            double var3 = ait.getAllowedHorizontalDistance();
            if (!aHu.bki.isSprinting()) {
               var3 /= 1.3F;
            }

            var1x.setSpeed(var3 * 0.98);
         }
      }
   };
   @EventLink(
      cH = 1
   )
   private final dk<Event_ek> ano = var1x -> {
      if (this.gO()) {
         if (aHu.bki.aO) {
            aHu.bki.ug = ait.jumpMotion();
         } else {
            double var2x = aHu.bki.gX;
            double var4 = Math.floor(var2x);
            double var6 = var2x - var4;
            double var8 = aHu.bki.ug;
            boolean var10 = var8 > 0.0 && var6 <= 0.00153598;
            boolean var11 = var8 < 0.0 && var6 <= 0.025;
            if ((var10 || var11) && aiv.af(var6 + 0.001)) {
               aHu.bki.setPosition(aHu.bki.gW, var4, aHu.bki.gY);
               aHu.bki.ug = ait.jumpMotion();
            }
         }
      }
   };

   public Scaffold_RewoundTowerMode(String var1, ScaffoldModule var2) {
      super(var1, var2);
   }

   public boolean gO() {
      return aHu.bki != null
         && net.minecraft.client.settings.a.a(aHu.aLB.ckO)
         && !aHu.bki.isInWater()
         && !aHu.bki.isInLava()
         && !aHu.bki.cLJ.cNa
         && !aHu.bki.isRiding();
   }

   public Vec3 ln() {
      double var1 = aHu.bki.gW;
      double var3 = aHu.bki.gX;
      double var5 = aHu.bki.gY;
      double var7 = Math.floor(var3);
      double var9 = aHu.bki.uf;
      double var11 = aHu.bki.ug;
      double var13 = aHu.bki.uh;
      double var15 = var3 - var7;
      if (!aHu.bki.aO && var11 > 0.0 && var15 > 0.00153598) {
         float var17 = aHu.bki.bnP.cyp * 0.98F;
         float var18 = aHu.bki.bnP.dCI * 0.98F;
         double var19 = Math.max(1.0, Math.hypot((double)var17, (double)var18));
         double var21 = (double)aHu.bki.cyb / var19;
         double var23 = Math.toRadians((double)aHu.bki.pr);
         double var25 = ((double)var18 * Math.cos(var23) - (double)var17 * Math.sin(var23)) * var21;
         double var27 = ((double)var17 * Math.cos(var23) + (double)var18 * Math.sin(var23)) * var21;
         AxisAlignedBB var29 = aHu.bki.Ve();

         for (int var30 = 0; var30 < 3; var30++) {
            var9 += var25;
            var13 += var27;
            AxisAlignedBB var31 = var29.ag(var9, var11, var13);
            if (!aHu.bkd.a(aHu.bki, var31).isEmpty()) {
               break;
            }

            var1 += var9;
            var3 += var11;
            var5 += var13;
            var29 = var31;
            if (var3 >= var7 + 1.0) {
               break;
            }

            var9 *= 0.91;
            var11 = ait.predictedMotion(var11);
            var13 *= 0.91;
         }

         if (var3 < var7 + 1.0) {
            var1 = aHu.bki.gW;
            var5 = aHu.bki.gY;
         }
      }

      net.minecraft.util.b var34 = new net.minecraft.util.b(var1, var7 - 1.0, var5);
      if (!aHu.bkd.L(var34).dg().a((World)aHu.bkd, var34)) {
         var34 = new net.minecraft.util.b(aHu.bki.gW, var7 - 1.0, aHu.bki.gY);
         if (!aHu.bkd.L(var34).dg().a((World)aHu.bkd, var34)) {
            return null;
         }
      }

      Vec3 var35 = new Vec3((double)var34.xf(), (double)var34.xg(), (double)var34.xj());
      return aiv.e(var35) != null ? var35 : aiv.a((double)var34.xf() + 0.5 - aHu.bki.gW, 0.0, (double)var34.xj() + 0.5 - aHu.bki.gY, (int)var7);
   }
}
