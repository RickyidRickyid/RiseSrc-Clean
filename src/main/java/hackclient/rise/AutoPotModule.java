package hackclient.rise;

import java.util.List;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

@gm(
   aliases = {"module.player.autopot.name"},
   description = "module.player.autopot.description",
   category = Category.PLAYER
)
public class AutoPotModule extends gj {
   private final NumberValue adM = new NumberValue("Health", this, 15, 1, 20, 1);
   private final BoundsNumberValue adN = new BoundsNumberValue("Delay", this, 500, 1000, 50, 5000, 50);
   private final BoundsNumberValue adO = new BoundsNumberValue("Rotation Speed", this, 5, 10, 0, 10, 1);
   private final rip.vantage.commons.util.time.a adP = new rip.vantage.commons.util.time.a();
   private int BX;
   private long adQ;
   @EventLink
   public final dk<Event_ek> adR = var1 -> {
      this.BX++;
      if (aHu.bkp != null) {
         this.BX = 0;
      }

      if (aHu.bki.cuV > 1 && this.adP.T(this.adQ) && this.BX >= 10 && !this.e(ScaffoldModule.class).isEnabled()) {
         for (int var2 = 0; var2 < 9; var2++) {
            ItemStack var3 = aHu.bki.cLn.fi(var2);
            if (var3 != null) {
               Item var4 = var3.bP();
               if (var4 instanceof net.minecraft.item.by) {
                  net.minecraft.item.by var5 = (net.minecraft.item.by)var4;
                  List var6 = var5.aH(var3);
                  if (!var6.isEmpty()) {
                     net.minecraft.potion.d var7 = (net.minecraft.potion.d)var6.get(0);
                     if (net.minecraft.item.by.gb(var3.yP())
                        && aiv.aw(var7.ajQ())
                        && (
                           var7.ajQ() != net.minecraft.potion.a.djV.dkr && var7.ajQ() != net.minecraft.potion.a.djR.dkr
                              || !(aHu.bki.getHealth() > this.adM.xq().floatValue())
                        )
                        && (!aHu.bki.isPotionActive(var7.dkz) || aHu.bki.eJ(var7.dkz).cKg == 0)) {
                        double var8 = this.adO.xq().doubleValue();
                        double var10 = this.adO.xC().doubleValue();
                        float var12 = (float)ahr.l(var8, var10);
                        bs.a(new Vector2f((float)((double)aHu.bki.pn + (Math.random() - 0.5) * 3.0), (float)(87.0 + Math.random() * 3.0)), (double)var12, cb.gH);
                        bu var10000 = this.d(bu.class);
                        bu.setSlot(var2);
                        if (bs.fk.y > 85.0F && !bb.a(false, true, false, true, false)) {
                           aHu.bjS.If();
                           bu var10002 = this.d(bu.class);
                           ahu.m(new net.minecraft.network.play.client.k(bu.bO()));
                           this.adQ = Math.round(ahr.l((double)this.adN.xq().longValue(), (double)this.adN.xC().longValue()));
                           this.adP.aX();
                           break;
                        }
                     }
                  }
               }
            }
         }
      }
   };
   @EventLink
   public final dk<Event_er> adS = var1 -> this.BX = 0;
}
