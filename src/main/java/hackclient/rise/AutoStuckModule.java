package hackclient.rise;

import java.util.Optional;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Vec3;

@gm(
   aliases = {"module.movement.autostuck.name"},
   description = "module.movement.autostuck.description",
   category = Category.MOVEMENT
)
public final class AutoStuckModule extends gj {
   private final NumberValue CQ = new NumberValue("Pulse Ticks", this, 1.0, 1.0, 10.0, 1.0);
   private final BooleanValue CR = new BooleanValue("Use Pearl", this, true);
   private final BooleanValue CS = new BooleanValue("Require Void", this, true);
   private final BooleanValue CT = new BooleanValue("Lock Movement", this, true);
   private final NumberValue CU = new NumberValue("Min Fall Distance", this, 5.0, 0.0, 50.0, 0.5);
   private final NumberValue CV = new NumberValue("Min Void Depth", this, 5.0, 1.0, 200.0, 1.0);
   private final NumberValue CW = new NumberValue("Search Radius", this, 10.0, 2.0, 40.0, 1.0);
   private ExecutorService k;
   private Future<?> CX;
   private boolean CY;
   private boolean CZ;
   private boolean Da;
   private int Db;
   private static final int Dc = 3;
   private Vector2f fm;
   private int Dd;
   private int De = -1;
   private int Df = 0;
   @EventLink
   public final dk<fh> Dg = var1 -> {
      this.hc();
      this.he();
      this.CY = false;
      this.Da = false;
      this.CZ = false;
      this.Db = 0;
      this.Dd = 0;
      this.fm = null;
      this.De = -1;
      this.Df = 0;
   };
   @EventLink
   public final dk<Event_ek> Dh = var1 -> {
      if (aHu.bki != null && aHu.bkd != null) {
         boolean var2 = this.hh() != -1;
         boolean var3 = this.CS.xq() ? this.hg() : this.hf();
         if (var3) {
            if (!this.CY) {
               this.CY = true;
               this.Db = 0;
            }

            if (aHu.bki.aUE % this.CQ.xq().intValue() != 0) {
               this.hd();
            } else {
               this.he();
            }

            if (this.CR.xq() && var2) {
               this.hi();
            }
         } else if (this.CY) {
            this.CY = false;
            this.Da = false;
            this.Dd = 0;
            this.hc();
            this.he();
            this.De = -1;
            this.Df = 0;
         }

         if (this.CR.xq() && !var2) {
            this.Da = false;
            this.Dd = 0;
            this.De = -1;
            this.Df = 0;
         }

         if (this.CY && this.Da && this.fm != null) {
            bs.a(this.fm, 10.0, cb.gG);
            if (this.Dd++ >= 1) {
               this.Dd = 0;
               this.Da = false;
               this.hj();
            }
         }

         if (this.De != -1) {
            if (this.Df > 0) {
               this.Df--;
            } else {
               this.t(this.De);
               this.De = -1;
            }
         }
      }
   };
   @EventLink
   public final dk<Event_ea> Di = var1 -> {
      if (this.CT.xq() && this.CY) {
         var1.setForward(0.0F);
         var1.setStrafe(0.0F);
         var1.setJump(false);
         var1.setSneak(false);
      }
   };

   @Override
   public void onEnable() {
      this.CY = false;
      this.CZ = false;
      this.Da = false;
      this.Db = 0;
      this.Dd = 0;
      this.fm = null;
      this.De = -1;
      this.Df = 0;
      if (this.k == null || this.k.isShutdown()) {
         this.k = Executors.newSingleThreadExecutor();
      }
   }

   @Override
   public void onDisable() {
      this.hc();
      this.he();
      this.CY = false;
      this.Da = false;
      this.CZ = false;
      this.Db = 0;
      this.Dd = 0;
      this.fm = null;
      this.De = -1;
      this.Df = 0;
      if (this.k != null) {
         this.k.shutdownNow();
      }
   }

   private void hc() {
      if (this.CX != null && !this.CX.isDone()) {
         this.CX.cancel(true);
      }

      this.CX = null;
   }

   private void hd() {
      StuckModule var1 = this.e(StuckModule.class);
      if (var1 != null && !var1.isEnabled()) {
         var1.setEnabled(true);
      }
   }

   private void he() {
      StuckModule var1 = this.e(StuckModule.class);
      if (var1 != null && var1.isEnabled()) {
         var1.setEnabled(false);
      }
   }

   private boolean hf() {
      return aHu.bki != null && !aHu.bki.aO && aHu.bki.cvA >= this.CU.xq().floatValue();
   }

   private boolean hg() {
      if (!this.hf()) {
         return false;
      } else {
         net.minecraft.util.b var1 = new net.minecraft.util.b(aHu.bki.gW, aHu.bki.gX, aHu.bki.gY);
         net.minecraft.util.b var2 = var1.arK();
         if (!aHu.bkd.aG(var2)) {
            return false;
         } else {
            int var3 = 0;
            int var4 = this.CV.xq().intValue();

            for (int var5 = var2.xg(); var5 > 0 && var3 < var4 + 256; var5--) {
               net.minecraft.util.b var6 = new net.minecraft.util.b(var1.xf(), var5, var1.xj());
               if (!aHu.bkd.aG(var6)) {
                  break;
               }

               if (++var3 >= var4) {
                  return true;
               }
            }

            return var3 >= var4;
         }
      }
   }

   private int hh() {
      if (aHu.bki == null) {
         return -1;
      } else {
         for (int var1 = 0; var1 < aHu.bki.cLn.cMS.length; var1++) {
            ItemStack var2 = aHu.bki.cLn.cMS[var1];
            if (var2 != null && var2.bP() == Items.cUO) {
               return var1;
            }
         }

         return -1;
      }
   }

   private void hi() {
      if (!this.CZ && this.Db < 3) {
         this.CZ = true;
         this.Db++;
         Vec3 var1 = aHu.bki.SP();
         this.CX = this.k.submit(() -> {
            try {
               Optional var2 = this.a(var1, (int)this.CW.xq().doubleValue());
               if (var2.isPresent()) {
                  this.fm = this.c((Vec3)var2.get());
                  this.Da = this.fm != null;
               }
            } catch (Throwable var6) {
            } finally {
               this.CZ = false;
            }
         });
      }
   }

   private Optional<Vec3> a(Vec3 var1, int var2) {
      if (aHu.bkd == null) {
         return Optional.empty();
      } else {
         int var3 = (int)Math.floor(var1.dDW);
         int var4 = (int)Math.floor(var1.dDX);
         int var5 = (int)Math.floor(var1.dDY);
         Vec3 var6 = null;
         double var7 = Double.MAX_VALUE;

         for (int var9 = -var2; var9 <= var2; var9++) {
            for (int var10 = -var2; var10 <= var2; var10++) {
               for (int var11 = -5; var11 <= 5; var11++) {
                  net.minecraft.util.b var12 = new net.minecraft.util.b(var3 + var9, var4 + var11, var5 + var10);
                  if (!aHu.bkd.aG(var12) && aHu.bkd.aG(var12.arJ()) && aHu.bkd.aG(var12.hq(2))) {
                     Vec3 var13 = new Vec3((double)var12.xf() + 0.5, (double)var12.xg() + 1.0, (double)var12.xj() + 0.5);
                     double var14 = var13.y(var1);
                     if (var14 < var7) {
                        var7 = var14;
                        var6 = var13;
                     }
                  }
               }
            }
         }

         return var6 == null ? Optional.empty() : Optional.of(var6);
      }
   }

   private void hj() {
      if (aHu.bki != null && aHu.bkd != null) {
         if (this.CR.xq()) {
            int var1 = this.hh();
            if (var1 != -1) {
               if (var1 <= 8) {
                  this.De = var1;
                  this.Df = 0;
               } else {
                  int var2 = this.hk();
                  if (var2 == -1) {
                     var2 = 0;
                  }

                  int var3 = aHu.bki.cLp.cWb;
                  aHu.bjS.a(var3, var1, var2, 2, aHu.bki);
                  this.De = var2;
                  this.Df = 1;
               }
            }
         }
      }
   }

   private int hk() {
      for (int var1 = 0; var1 < 9; var1++) {
         if (aHu.bki.cLn.cMS[var1] == null) {
            return var1;
         }
      }

      return -1;
   }

   private void t(int var1) {
      if (aHu.bki != null && aHu.bkd != null) {
         int var2 = aHu.bki.cLn.cMU;
         aHu.bki.cLn.cMU = var1;
         aHu.bjS.If();
         ItemStack var3 = aHu.bki.VW();
         if (var3 != null && var3.bP() == Items.cUO) {
            aHu.bjS.a(aHu.bki, aHu.bkd, var3);
         }

         aHu.bki.cLn.cMU = var2;
         aHu.bjS.If();
      }
   }

   private Vector2f c(Vec3 var1) {
      if (aHu.bki == null) {
         return null;
      } else {
         Vec3 var2 = new Vec3(aHu.bki.gW, aHu.bki.gX + (double)aHu.bki.getEyeHeight(), aHu.bki.gY);
         double var3 = var1.dDW - var2.dDW;
         double var5 = var1.dDY - var2.dDY;
         double var7 = var1.dDX - var2.dDX;
         double var9 = Math.sqrt(var3 * var3 + var5 * var5);
         if (var9 < 0.001) {
            return null;
         } else {
            float var11 = (float)(Math.toDegrees(Math.atan2(var5, var3)) - 90.0);
            double var18 = 5.0625 - 0.03 * (0.03 * var9 * var9 + 2.0 * var7 * 2.25);
            double var20;
            if (var18 > 0.0) {
               double var22 = Math.sqrt(var18);
               double var24 = (2.25 - var22) / (0.03 * var9);
               double var26 = Math.atan(var24);
               var20 = -Math.toDegrees(var26);
            } else {
               var20 = -45.0;
            }

            var20 -= 4.0;
            var20 = Math.max(-89.0, Math.min(-1.0, var20));
            return new Vector2f(var11, (float)var20);
         }
      }
   }
}
