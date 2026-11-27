package hackclient.rise;

import java.util.Comparator;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Vec3;

@gm(
   aliases = {"module.combat.throwableaura.name"},
   description = "module.combat.throwableaura.description",
   category = Category.COMBAT
)
public final class ThrowableAuraModule extends gj {
   private final NumberValue qu = new NumberValue("Rotation Range", this, 8.0, 1.0, 15.0, 0.1);
   private final NumberValue qv = new NumberValue("Range", this, 6.0, 1.0, 12.0, 0.1);
   private final NumberValue qw = new NumberValue("Minimum Range", this, 3.0, 1.0, 10.0, 0.1);
   private final NumberValue qx = new NumberValue("Throw Delay", this, 5.0, 0.0, 100.0, 1.0);
   private final NumberValue qy = new NumberValue("FOV", this, 180.0, 30.0, 360.0, 1.0);
   private final BooleanValue qz = new BooleanValue("Player Teammates", this, true);
   private final BooleanValue qA = new BooleanValue("Players", this, true);
   private final BooleanValue qB = new BooleanValue("Mobs", this, true);
   private final BooleanValue qC = new BooleanValue("Auto Switch", this, true);
   private final BooleanValue qD = new BooleanValue("Prediction", this, true);
   private final BooleanValue qE = new BooleanValue("Module Check", this, true);
   private final BooleanValue qF = new BooleanValue("AntiBot", this, true);
   private final BooleanValue qG = new BooleanValue("Snowballs", this, true);
   private final BooleanValue qH = new BooleanValue("Eggs", this, true);
   private final BooleanValue qI = new BooleanValue("Through Walls", this, true);
   private int qJ;
   private int qK = -1;
   private boolean qL;
   private EntityLivingBase jF;
   @EventLink
   public final dk<Event_ek> qM = var1 -> {
      if (aHu.bki != null && aHu.bkd != null && !this.qL) {
         if (this.gu()) {
            if (this.qJ < this.qx.xq().intValue()) {
               this.qJ++;
            } else {
               this.qJ = 0;
               this.jF = this.gv();
               if (this.jF != null) {
                  double var2 = (double)aHu.bki.T((Entity)this.jF);
                  if (!(var2 > this.qv.xq().doubleValue()) && !(var2 <= this.qw.xq().doubleValue())) {
                     int var4 = this.gw();
                     if (var4 != -1) {
                        if (this.s(this.jF) && this.t(this.jF)) {
                           int var5 = aHu.bki.cLn.cMU;
                           if (this.qC.xq() && var5 != var4) {
                              if (this.qK == -1) {
                                 this.qK = var5;
                              }

                              aHu.bki.cLn.cMU = var4;
                           }

                           ItemStack var6 = aHu.bki.VW();
                           if (!this.g(var6)) {
                              if (this.qC.xq() && this.qK != -1) {
                                 aHu.bki.cLn.cMU = this.qK;
                                 this.qK = -1;
                              }
                           } else {
                              KillAuraModule var7 = this.e(KillAuraModule.class);
                              EntityLivingBase var8 = this.a(var7) ? var7.jF : null;
                              if (var8 != null) {
                                 var7.jF = null;
                              }

                              this.qL = true;
                              this.g(this.jF);
                              this.qL = false;
                              if (var8 != null && var7 != null) {
                                 var7.jF = var8;
                              }

                              if (this.qC.xq() && this.qK != -1) {
                                 aHu.bki.cLn.cMU = this.qK;
                                 this.qK = -1;
                              }

                              this.jF = null;
                           }
                        }
                     }
                  } else {
                     this.jF = null;
                  }
               }
            }
         }
      }
   };

   @Override
   public void onEnable() {
      this.qJ = 0;
      this.qK = -1;
      this.qL = false;
      this.jF = null;
   }

   @Override
   public void onDisable() {
      if (this.qC.xq() && this.qK != -1 && aHu.bki != null) {
         aHu.bki.cLn.cMU = this.qK;
      }

      this.qL = false;
      this.jF = null;
      this.qK = -1;
   }

   private boolean gu() {
      if (!this.qE.xq()) {
         return true;
      } else {
         AimBackTrackModule var1 = this.e(AimBackTrackModule.class);
         return var1 == null || !var1.isEnabled();
      }
   }

   private EntityLivingBase gv() {
      return aHu.bkd
         .dGi
         .stream()
         .filter(EntityLivingBase.class::isInstance)
         .map(EntityLivingBase.class::cast)
         .filter(this::q)
         .min(Comparator.comparingDouble(var0 -> aHu.bki.U((Entity)var0)))
         .orElse(null);
   }

   private boolean q(EntityLivingBase var1) {
      if (var1 != aHu.bki && var1.UE()) {
         double var2 = (double)aHu.bki.T((Entity)var1);
         if (var2 > this.qu.xq().doubleValue() || var2 <= this.qw.xq().doubleValue()) {
            return false;
         } else if (!this.r(var1)) {
            return false;
         } else if (this.qI.xq() && !aHu.bki.aj(var1)) {
            return false;
         } else if (this.qF.xq() && a.a.x().a((Entity)var1)) {
            return false;
         } else if (var1 instanceof EntityPlayer) {
            return !this.qA.xq() ? false : !this.qz.xq() || !aiv.D(var1);
         } else {
            return var1 instanceof net.minecraft.entity.monster.aw ? this.qB.xq() : false;
         }
      } else {
         return false;
      }
   }

   private boolean r(EntityLivingBase var1) {
      if (this.qy.xq().doubleValue() >= 360.0) {
         return true;
      } else {
         Vec3 var2 = aHu.bki.UK().auD();
         Vec3 var3 = var1.SP().an(0.0, (double)var1.getEyeHeight() * 0.5, 0.0).v(aHu.bki.aQ(1.0F)).auD();
         double var4 = var2.t(var3);
         var4 = net.minecraft.util.bt.aj(var4, -1.0, 1.0);
         double var6 = Math.toDegrees(Math.acos(var4));
         return var6 <= this.qy.xq().doubleValue() / 2.0;
      }
   }

   private boolean s(EntityLivingBase var1) {
      Vec3 var2 = this.qD.xq() ? this.i(var1) : var1.SP().an(0.0, (double)var1.getEyeHeight() * 0.5, 0.0);
      Vec3 var3 = aHu.bki.aQ(1.0F);
      Vec3 var4 = aHu.bki.UK().auD();
      Vec3 var5 = var2.v(var3).auD();
      return var4.t(var5) > 0.9;
   }

   private boolean t(EntityLivingBase var1) {
      if (aHu.bkA != null && aHu.bkA.dCM == var1) {
         return true;
      } else {
         net.minecraft.util.ce var2 = aep.a(new Vector2f(aHu.bki.pn, aHu.bki.po), this.qv.xq().doubleValue(), 0.1F);
         return var2 != null && var2.dCM == var1;
      }
   }

   private int gw() {
      if (this.qG.xq()) {
         int var1 = aiy.e(Items.cTX);
         if (var1 != -1) {
            return var1;
         }
      }

      if (this.qH.xq()) {
         int var2 = aiy.e(Items.cUj);
         if (var2 != -1) {
            return var2;
         }
      }

      return -1;
   }

   private boolean g(ItemStack var1) {
      return var1 == null ? false : this.qG.xq() && var1.bP() == Items.cTX || this.qH.xq() && var1.bP() == Items.cUj;
   }

   private void g(Entity var1) {
      if (aHu.bjS != null && var1 != null) {
         float var2 = aHu.bki.pn;
         float var3 = aHu.bki.po;
         this.h(var1);
         ItemStack var4 = aHu.bki.VW();
         if (var4 != null) {
            aHu.bki.swingItem();
            aHu.bjS.a(aHu.bki, aHu.bkd, var4);
            aHu.BG().u(new net.minecraft.network.play.client.k(var4));
         }

         aHu.bki.pn = var2;
         aHu.bki.po = var3;
      }
   }

   private void h(Entity var1) {
      Vec3 var2 = this.qD.xq() ? this.i(var1) : var1.SP().an(0.0, (double)var1.getEyeHeight() * 0.5, 0.0);
      Vec3 var3 = aHu.bki.aQ(1.0F);
      double var4 = var2.dDW - var3.dDW;
      double var6 = var2.dDX - var3.dDX;
      double var8 = var2.dDY - var3.dDY;
      double var10 = Math.atan2(var8, var4) * 180.0 / Math.PI - 90.0;
      double var12 = Math.sqrt(var4 * var4 + var8 * var8);
      double var14 = -(Math.atan2(var6, var12) * 180.0 / Math.PI);
      aHu.bki.pn = (float)var10;
      aHu.bki.po = (float)var14;
   }

   private Vec3 i(Entity var1) {
      Vec3 var2 = var1.SP().an(0.0, (double)var1.getEyeHeight() * 0.5, 0.0);
      double var3 = (double)aHu.bki.T(var1);
      double var5 = var3 / 1.5;
      return var2.an(var1.uf * var5, var1.ug * var5, var1.uh * var5);
   }

   private boolean a(KillAuraModule var1) {
      return var1 != null && var1.isEnabled() && var1.jF != null ? !this.b(var1) : false;
   }

   private boolean b(KillAuraModule var1) {
      EntityLivingBase var2 = var1.jF;
      if (var2 == null) {
         return false;
      } else {
         double var3 = var1.mj.xq().doubleValue();
         net.minecraft.util.ce var5 = aep.c(bs.fk, var3);
         return var5 != null && var5.dCM == var2 ? true : (double)aHu.bki.T((Entity)var2) <= var3;
      }
   }
}
