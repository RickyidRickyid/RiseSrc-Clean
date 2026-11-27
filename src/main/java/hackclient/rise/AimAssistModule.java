package hackclient.rise;

import java.util.List;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.AxisAlignedBB;

@gm(
   aliases = {"module.ghost.aimassist.name"},
   description = "module.ghost.aimassist.description",
   category = Category.GHOST
)
public final class AimAssistModule extends gj {
   private final BooleanModeValue Am = new BooleanModeValue("Mode", this).add(new SubMode("Legit")).add(new SubMode("Blatant")).cr("Legit");
   private final NumberValue An = new NumberValue("Speed", this, 2, 1, 180, 1);
   private final BooleanValue Ao = new BooleanValue("Silent", this, false);
   private final BooleanValue Ap = new BooleanValue("Require Swinging", this, true);
   private final BooleanValue Aq = new BooleanValue("Sticky", this, false);
   private final BooleanValue Ar = new BooleanValue("Require Mouse Movement", this, false);
   private final BooleanValue As = new BooleanValue("Limit Items", this, false);
   private final BooleanValue At = new BooleanValue("Aim Whilst on Target", this, false);
   private final NumberValue Au = new NumberValue("FOV", this, 90, 0, 360, 1);
   private final BooleanValue Av = new BooleanValue("Targets", this, false);
   public final BooleanValue Aw = new BooleanValue("Player", this, true, () -> !this.Av.xq());
   public final BooleanValue Ax = new BooleanValue("Invisibles", this, false, () -> !this.Av.xq());
   public final BooleanValue Ay = new BooleanValue("Animals", this, false, () -> !this.Av.xq());
   public final BooleanValue Az = new BooleanValue("Mobs", this, false, () -> !this.Av.xq());
   public final BooleanValue AA = new BooleanValue("Player Teammates", this, true, () -> !this.Av.xq());
   EntityLivingBase jF;
   @EventLink
   public final dk<Event_ek> AB = var1 -> {
      double var2 = this.n(4.0);
      Vector2f var4 = new Vector2f(aHu.bki.pn, aHu.bki.po);
      if (this.d(var4)) {
         this.e(var4);
      } else {
         List var5 = bv.a(var2, this.Aw.xq(), this.Ax.xq(), this.Ay.xq(), this.Az.xq(), this.AA.xq());
         if (var5.isEmpty()) {
            this.jF = null;
         } else {
            this.jF = (EntityLivingBase)var5.get(0);
            if (this.jF != null) {
               boolean var6 = this.gQ();
               Vector2f var7 = this.gP();
               Vector2f var8 = this.b(this.jF, var2, var6);
               float var9 = Math.abs(net.minecraft.util.bt.bN(ajj.z(this.jF).getX() - var4.getX()));
               if (var6 || ajj.a(var8, this.jF, var2, false, this.gR() ? this.gt() : 0.0F)) {
                  if (!(var9 > (float)this.Au.xq().intValue())) {
                     if (this.As.xq()) {
                        bu var10000 = this.d(bu.class);
                        if (bu.bO() == null) {
                           return;
                        }

                        var10000 = this.d(bu.class);
                        if (!(bu.bO().bP() instanceof net.minecraft.item.cp)) {
                           return;
                        }
                     }

                     double var10 = this.i(var9);
                     if (this.t(var6)) {
                        Vector2f var12 = this.a(var7, var8, var6);
                        bs.d(false);
                        bs.a(var12, var10 / 36.0, cb.gH, null, this.Ao.xq(), !this.Ao.xq());
                     }
                  }
               }
            }
         }
      }
   };

   private boolean d(Vector2f var1) {
      if (!aHu.bkL || aHu.bkp != null) {
         return false;
      } else if (!aHu.aLB.ckS.RQ() && !aHu.aLB.ckU.RQ()) {
         return false;
      } else {
         net.minecraft.util.ce var2 = aep.a(var1, (double)aHu.bjS.Id(), 0.0F, aHu.bki, false);
         return var2 != null && var2.dCK == net.minecraft.util.cf.dCO;
      }
   }

   private void e(Vector2f var1) {
      this.jF = null;
      bs.d(false);
      bs.a(var1, 10.0, cb.gH, null, true, false);
   }

   private boolean t(boolean var1) {
      if (this.Ar.xq() && aHu.bkC.dCF == 0 && aHu.bkC.dCG == 0) {
         return false;
      } else if (this.Ap.xq() && !aHu.bki.cxK) {
         return false;
      } else if (this.At.xq()) {
         return true;
      } else {
         net.minecraft.util.ce var2 = aep.a(new Vector2f(aHu.bki.pn, aHu.bki.po), 3.0, 0.0F, aHu.bki, false);
         return var2 == null || var2.dCK != net.minecraft.util.cf.dCP;
      }
   }

   private Vector2f gP() {
      return this.Ao.xq() ? bs.bH() : new Vector2f(aHu.bki.pn, aHu.bki.po);
   }

   private double i(float var1) {
      double var2 = this.An.xq().doubleValue() * (double)(this.Aq.xq() ? 10 : 1);
      double var4 = Math.min(1.0, (double)var1 / 45.0);
      return Math.max(0.05, var2 * (0.35 + var4 * 0.65));
   }

   private Vector2f a(Vector2f var1, Vector2f var2, boolean var3) {
      return new Vector2f(var2.getX(), !this.gR() && !var3 ? var1.getY() : var2.getY());
   }

   private Vector2f b(EntityLivingBase var1, double var2, boolean var4) {
      if (!this.gR() && !var4) {
         return ajj.z(var1);
      } else {
         AxisAlignedBB var5 = var1.Ve();
         float var6 = this.gt();
         if (var5 != null && !var5.arI()) {
            if (var6 > 0.0F) {
               var5 = var5.af((double)var6, (double)var6, (double)var6);
            }

            return ajj.a(var1, var5, true, var2, var4, var6);
         } else {
            return ajj.z(var1);
         }
      }
   }

   private double n(double var1) {
      PeircingModule var3 = this.e(PeircingModule.class);
      if (var3 != null && var3.isEnabled()) {
         return Math.max(var1, var3.gs());
      } else {
         ReachModule var4 = this.e(ReachModule.class);
         return var4 != null && var4.isEnabled() ? Math.max(var1, var4.BS.xC().doubleValue()) : var1;
      }
   }

   private float gt() {
      PeircingModule var1 = this.e(PeircingModule.class);
      if (var1 != null && var1.isEnabled()) {
         return var1.gt();
      } else {
         HitboxModule var2 = this.e(HitboxModule.class);
         return var2 != null && var2.isEnabled() ? var2.Bl.xq().floatValue() : 0.0F;
      }
   }

   private boolean gQ() {
      PeircingModule var1 = this.e(PeircingModule.class);
      return var1 != null && var1.isEnabled();
   }

   private boolean gR() {
      return this.Am.xq().getName().equals("Blatant");
   }
}
