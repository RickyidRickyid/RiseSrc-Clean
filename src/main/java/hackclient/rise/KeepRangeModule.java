package hackclient.rise;

import net.minecraft.block.BlockAir;
import net.minecraft.entity.EntityLivingBase;

@gm(
   aliases = {"module.combat.keeprange.name", "S Tap"},
   description = "module.combat.keeprange.description",
   category = Category.COMBAT
)
public final class KeepRangeModule extends gj {
   private final NumberValue lM = new NumberValue("Range", this, 3, 0, 6, 0.1);
   private final BooleanValue lN = new BooleanValue("Disable Near Edge", this, true);
   private final NumberValue lO = new NumberValue("Edge Range", this, 5, 0, 6, 1, () -> !this.lN.xq());
   private final BooleanModeValue lP = new BooleanModeValue("Mode", this).add(new SubMode("BackWards")).add(new SubMode("Stop")).cr("Stop");
   private final NumberValue lQ = new NumberValue("Combo To Start", this, 2, 0, 6, 1);
   private boolean lR;
   private int lS;
   @EventLink
   public final dk<ex> lT = var1 -> {
      if (aHu.bki.aO) {
         this.lR = false;
         int var2 = this.lO.xq().intValue();

         for (int var3 = -var2; var3 <= var2; var3++) {
            for (int var4 = -var2; var4 <= var2; var4++) {
               for (int var5 = -5; var5 <= 0; var5++) {
                  boolean var6 = aiv.q((double)var3, (double)var5, (double)var4) instanceof BlockAir;
                  if (!var6) {
                     break;
                  }

                  if (var5 == 0) {
                     this.lR = true;
                     return;
                  }
               }
            }
         }
      }
   };
   @EventLink
   public final dk<Event_ea> lU = var1 -> {
      EntityLivingBase var2 = bv.e(10.0);
      double var3 = this.lM.xq().doubleValue();
      if (aHu.bki.aY <= 7) {
         var3 -= 0.2;
      }

      if (var2 != null && (!this.lR || !this.lN.xq())) {
         if (var2.cxN > 0) {
            this.lS++;
         }

         if (aHu.bki.cxN > 0) {
            this.lS = 0;
         }

         if (this.lS > this.lQ.xq().intValue() * 8 || this.lQ.xq().intValue() <= 0) {
            if (aiv.v(var2) < var3 - 0.05) {
               float var5 = var1.getForward();
               float var6 = var1.getStrafe();
               double var7 = net.minecraft.util.bt.aM((double)(ajj.z(var2).getX() - 180.0F));
               if (var5 == 0.0F && var6 == 0.0F) {
                  return;
               }

               float var9 = 0.0F;
               float var10 = 0.0F;
               float var11 = Float.MAX_VALUE;

               for (float var12 = -1.0F; var12 <= 1.0F; var12++) {
                  for (float var13 = -1.0F; var13 <= 1.0F; var13++) {
                     if (var13 != 0.0F || var12 != 0.0F) {
                        double var14 = net.minecraft.util.bt.aM(Math.toDegrees(ait.direction(aHu.bki.pn, (double)var12, (double)var13)));
                        double var16 = ahr.n(var7, var14);
                        if (var16 < (double)var11) {
                           var11 = (float)var16;
                           var9 = var12;
                           var10 = var13;
                        }
                     }
                  }
               }

               String var18 = this.lP.xq().getName();
               byte var19 = -1;
               label63:
               switch (var18.hashCode()) {
                  case -963780432:
                     if (!var18.equals("BackWards")) {
                        return;
                     }

                     var19 = 1;
                  default:
                     switch (var19) {
                        case 0:
                           break label63;
                        case 1:
                           var1.setForward(var9);
                           var1.setStrafe(var10);
                           return;
                        default:
                           return;
                     }
                  case 2587682:
                     if (!var18.equals("Stop")) {
                        return;
                     }

                     boolean var20 = false;
               }

               if (var9 == var5 * -1.0F) {
                  var1.setForward(0.0F);
               }

               if (var10 == var6 * -1.0F) {
                  var1.setStrafe(0.0F);
               }
            }
         }
      } else {
         this.lS = 0;
      }
   };
}
