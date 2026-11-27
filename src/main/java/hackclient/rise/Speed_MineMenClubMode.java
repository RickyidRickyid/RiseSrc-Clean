package hackclient.rise;

import net.minecraft.init.Blocks;
import net.minecraft.network.play.server.t;

public class Speed_MineMenClubMode extends aks<SpeedModule> {
   private static float SE = 0.0F;
   private static final float SF = 45.0F;
   private int Sh = 0;
   public final BooleanValue SG = new BooleanValue("allow more strafing", this, true);
   @EventLink
   public final dk<Event_ee> SH = var1x -> this.Sh++;
   private double ug;
   private double uf;
   private double uh;
   @EventLink
   public final dk<Event_fi> SI = var1x -> {
      if (var1x.ds() instanceof t var2x && var2x.getEntityID() == aHu.bki.getEntityId()) {
         this.uf = (double)var2x.ahz() / 8000.0;
         this.uh = (double)var2x.ahB() / 8000.0;
         this.ug = (double)var2x.ahB() / 8000.0;
      }
   };
   @EventLink
   public final dk<Event_fa> SJ = var1x -> {
      double var2x = net.minecraft.util.bt.aM(Math.toDegrees(ait.direction()));
      double var4 = net.minecraft.util.bt.aM(Math.toDegrees(Math.atan2(aHu.bki.uh, aHu.bki.uf)) - 90.0);
      double var10000 = var2x / 1.4;
      if (aHu.bki.ae > 8) {
         if (aHu.bki.aO) {
            ait.strafe();
         }

         if (ahr.n(var2x, var4) < 90.0) {
            ait.strafe();
         } else if (this.SG.xq()) {
            ait.strafe(ait.speed() * 0.7);
         }
      }
   };
   @EventLink
   public final dk<Event_ep> SK = var1x -> {
      if (this.Sh % 2 == 1 && aHu.bki.aO) {
      }

      if (aHu.bki.tT == 10) {
      }

      Math.hypot(aHu.bki.uf - (aHu.bki.cvC - aHu.bki.cvF), aHu.bki.uh - (aHu.bki.cvE - aHu.bki.cvH));
      if ((aHu.bki.ae < 8 || aHu.bki.aO || aHu.bki.tT == 1 || aiv.q(0.0, aHu.bki.ug, 0.0) != Blocks.cOs && aHu.bki.tT > 10)
         && (aHu.bki.aO || aHu.bki.tT == 1 || aiv.q(0.0, aHu.bki.ug, 0.0) != Blocks.cOs)
         && aHu.bki.ae >= 8) {
      }
   };
   @EventLink
   public final dk<ej> SL = var0 -> {
      if (aHu.bki.ae > 20) {
      }

      ait.roundToGround(var0.getPosY());
      if (aHu.bki.aO) {
         aHu.bki.jump();
      }
   };

   public Speed_MineMenClubMode(String var1, SpeedModule var2) {
      super(var1, var2);
   }

   public static void a(Event_fa var0, double var1, float var3, float var4, float var5) {
      if (var3 != 0.0F || var4 != 0.0F) {
         float var6 = var5;
         boolean var7 = var3 < 0.0F;
         float var8 = 90.0F * (var3 > 0.0F ? 0.5F : (var7 ? -0.5F : 1.0F));
         if (var7) {
            var6 = var5 + 180.0F;
         }

         if (var4 > 0.0F) {
            var6 -= var8;
         } else if (var4 < 0.0F) {
            var6 += var8;
         }

         var6 = (var6 + 360.0F) % 360.0F;
         float var9 = var6 - SE;
         var9 = (var9 + 180.0F) % 360.0F - 180.0F;
         if (Math.abs(var9) < 45.0F) {
            SE = var6;
         } else {
            SE = SE + Math.signum(var9) * 45.0F;
         }

         SE = (SE + 360.0F) % 360.0F;
         double var10 = StrictMath.cos(Math.toRadians((double)SE + 90.0));
         double var12 = StrictMath.cos(Math.toRadians((double)SE));
         var0.setPosX(var10 * var1);
         var0.setPosZ(var12 * var1);
      }
   }

   @Override
   public void onEnable() {
      this.uf = 0.0;
      this.uh = 0.0;
   }
}
