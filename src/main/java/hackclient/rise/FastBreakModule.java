package hackclient.rise;

import lombok.Generated;
import net.minecraft.block.Block;
import net.minecraft.init.Blocks;

@gm(
   aliases = {"module.player.fastbreak.name"},
   description = "module.player.fastbreak.description",
   category = Category.PLAYER
)
public final class FastBreakModule extends gj {
   public final BooleanModeValue afz = new BooleanModeValue("Mode", this).add(new SubMode("Percentage")).add(new SubMode("Ticks")).cr("Ticks");
   public final NumberValue afA = new NumberValue("Speed", this, 50, 0, 100, 1, () -> this.afz.xq().getName().equals("Ticks"));
   public final NumberValue afB = new NumberValue("Ticks", this, 1, 1, 100, 1, () -> this.afz.xq().getName().equals("Percentage"));
   public final BooleanValue afC = new BooleanValue("Ignore Mining Fatigue", this, false);
   public final BooleanValue afD = new BooleanValue("Equal Air/Ground Dig", this, true);
   @EventLink
   public final dk<Event_ek> afE = var1 -> {
      if (this.afC.xq()) {
         aHu.bki.eL(net.minecraft.potion.a.djP.getId());
      }

      double var2;
      label63: {
         aHu.bjS.bGX = 0;
         var2 = 0.0;
         String var4 = this.afz.xq().getName();
         byte var5 = -1;
         label58:
         switch (var4.hashCode()) {
            case 80802390:
               if (!var4.equals("Ticks")) {
                  break label63;
               }

               var5 = 1;
            default:
               switch (var5) {
                  case 0:
                     break label58;
                  case 1:
                     if (aHu.bkA != null && aHu.bkA.dCK == net.minecraft.util.cf.dCO) {
                        net.minecraft.util.b var6 = aHu.bkA.dh();
                        Block var7 = aiv.u(var6);
                        float var8 = var7.a(aHu.bki, aHu.bkd, var6);
                        var2 = (double)(var8 * (float)this.afB.xq().intValue());
                        if (aHu.bki.tT == 1 && this.afD.xq()) {
                           aHu.bjS.bGV /= 5.0F;
                           var2 = 0.81F;
                        }

                        if (aiv.q(0.0, aHu.bki.ug, 0.0) != Blocks.cOs && !aHu.bki.aO && this.afD.xq()) {
                           aHu.bjS.bGV *= 5.0F;
                           var2 -= 0.81F;
                        }
                     }
                  default:
                     break label63;
               }
            case 1071632058:
               if (!var4.equals("Percentage")) {
                  break label63;
               }

               boolean var9 = false;
         }

         var2 = this.afA.xq().doubleValue() / 100.0;
         if (aHu.bki.tT == 1 && this.afD.xq()) {
            aHu.bjS.bGV /= 5.0F;
            var2 = 0.8F;
         }

         if (aiv.q(0.0, aHu.bki.ug, 0.0) != Blocks.cOs && !aHu.bki.aO && this.afD.xq()) {
            aHu.bjS.bGV *= 5.0F;
            var2 -= 0.8F;
         }
      }

      if ((double)aHu.bjS.bGV > 1.0 - var2 && aHu.bjS.bGV < 0.99F) {
         aHu.bjS.bGV = 0.99F;
      }
   };

   @Generated
   public NumberValue km() {
      return this.afA;
   }
}
