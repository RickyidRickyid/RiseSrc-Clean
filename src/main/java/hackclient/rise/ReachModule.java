package hackclient.rise;

import net.minecraft.entity.EntityLivingBase;

@gm(
   aliases = {"module.ghost.reach.name"},
   description = "module.ghost.reach.description",
   category = Category.GHOST
)
public class ReachModule extends gj {
   public final BoundsNumberValue BS = new BoundsNumberValue("Range", this, 3, 4, 3, 6, 0.01);
   private final NumberValue BT = new NumberValue("Buffer Decrease", this, 1, 0.1, 10, 0.1, () -> !this.BV.xq());
   private final NumberValue BU = new NumberValue("Max Buffer", this, 5, 1, 200, 1, () -> !this.BV.xq());
   private final BooleanValue BV = new BooleanValue("Buffer Abuse", this, false);
   private int BW;
   private int BX;
   private double BP;
   @EventLink
   public final dk<ej> BY = var1 -> this.BX++;
   @EventLink
   public final dk<Event_fs> BZ = var1 -> {
      double var2 = ahr.l(this.BS.xq().doubleValue(), this.BS.xC().doubleValue());
      var1.i(var2);
      if (!this.gT()) {
         net.minecraft.util.ce var4 = aep.a(bs.bH(), var2, var1.dD(), aHu.bki, false);
         if (var4 != null && var4.dCK == net.minecraft.util.cf.dCP) {
            var1.a(var4);
         }
      }
   };
   @EventLink
   public final dk<Event_eb> Ca = var0 -> aHu.bkA = aep.c(bs.fk, 4.5);
   @EventLink
   public final dk<Event_er> Cb = var1 -> {
      EntityLivingBase var2 = var1.dd();
      if (this.BV.xq()) {
         if (aep.c(bs.fk, 3.0).dCK != net.minecraft.util.cf.dCP) {
            if ((this.BX > 9 || var2.getEntityId() != this.BW) && this.BP < (double)this.BU.xq().intValue()) {
               this.BP++;
            } else {
               var1.cF();
            }
         } else {
            this.BP = Math.max(0.0, this.BP - this.BT.xq().doubleValue());
         }
      } else {
         this.BP = 0.0;
      }

      this.BW = var2.getEntityId();
      this.BX = 0;
   };

   private boolean gT() {
      if (!aHu.bkL || aHu.bkp != null) {
         return false;
      } else if (!aHu.aLB.ckS.RQ() && !aHu.aLB.ckU.RQ()) {
         return false;
      } else {
         net.minecraft.util.ce var1 = aep.a(new Vector2f(aHu.bki.pn, aHu.bki.po), (double)aHu.bjS.Id(), 0.0F, aHu.bki, false);
         return var1 != null && var1.dCK == net.minecraft.util.cf.dCO;
      }
   }
}
