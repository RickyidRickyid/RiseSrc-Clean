package hackclient.rise;

import net.minecraft.block.Block;
import net.minecraft.block.BlockAir;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;

public class Scaffold_WatchdogMode_3 extends aks<ScaffoldModule> {
   public static int qJ;
   int dm;
   public static int hV;
   private boolean anu;
   private boolean HL;
   private int anv = 0;
   private int anw = 0;
   float anx;
   boolean any = true;
   boolean anz = false;
   private int rY;
   public static float anA;
   double anB = Double.NaN;
   double anC = Double.NaN;
   private int anD;
   private boolean gD = false;
   @EventLink
   public final dk<Event_ee> anE = var0 -> {
   };
   @EventLink(
      cH = 1
   )
   public dk<ej> Ft = var1x -> {
      double var2x = (double)aHu.bki.pn;
      double var4 = Math.toRadians(var2x);
      double var10000 = -Math.sin(var4);
      double var8 = Math.cos(var4);
      double var10 = var8 * 1.0;
      if (var10 < 0.0) {
         boolean var47 = true;
      } else {
         boolean var48 = false;
      }

      if (aHu.bki.aUE % 3 != 0 || !aHu.bki.aO || aHu.bki.cuV <= 2) {
         if (!aHu.aLB.ckO.RQ() && ait.isMoving()) {
            anA = aHu.bki.pn;
            hV = 0;
            qJ = 0;
         } else if (!aHu.aLB.ckO.RQ()) {
            hV = 100;
            return;
         }

         if (ait.isMoving()) {
            qJ++;
         } else if (qJ > 20) {
            qJ--;
         }

         if (aHu.aLB.ckO.RQ()) {
            hV++;
         }

         if (qJ >= 23) {
            qJ = 1;
            anA = aHu.bki.pn;
            hV = 99;
         }

         if (aHu.bki.aO) {
            hV = 0;
            this.rY = 0;
            anA = aHu.bki.pn;
         } else if (hV == 100) {
            ait.strafe(0.0);
         }

         if (!ait.isMoving()) {
            double var13 = (double)aHu.bki.pn;
            double var15 = Math.toRadians(var13);
            var10000 = -Math.sin(var15);
            double var19 = Math.cos(var15);
            boolean var21 = var19 * 1.0 < 0.0;
            this.xk().ajF = 1;
            if (!this.anz) {
               if (!var21) {
                  this.anB = Math.floor(aHu.bki.gY) + 0.999999999999;
                  this.anC = Double.NaN;
               } else {
                  this.anC = Math.floor(aHu.bki.gW) + 0.999999999999;
                  this.anB = Double.NaN;
               }

               this.anz = true;
            }

            this.rY++;
            if (Math.abs((double)this.anD - aHu.bki.gX) >= 1.0) {
               if (this.rY == 1) {
                  ait.stop();
                  if (!this.lp()) {
                     if (!Double.isNaN(this.anC)) {
                        double var22 = aHu.bki.gW + (this.anC - aHu.bki.gW) / 3.0;
                        double var24 = aHu.bki.gX;
                        double var26 = aHu.bki.gY;
                        if (this.f(var22, var24, var26)) {
                           aHu.bki.setPosition(var22, var24, var26);
                        }
                     } else if (!Double.isNaN(this.anB)) {
                        double var29 = aHu.bki.gW;
                        double var35 = aHu.bki.gX;
                        double var41 = aHu.bki.gY + (this.anB - aHu.bki.gY) / 3.0;
                        if (this.f(var29, var35, var41)) {
                           aHu.bki.setPosition(var29, var35, var41);
                        }
                     }
                  }
               } else if (this.rY == 2) {
                  ait.stop();
                  if (!this.lp()) {
                     if (!Double.isNaN(this.anC)) {
                        double var30 = aHu.bki.gW + 2.0 * (this.anC - aHu.bki.gW) / 3.0;
                        double var36 = aHu.bki.gX;
                        double var42 = aHu.bki.gY;
                        if (this.f(var30, var36, var42)) {
                           aHu.bki.setPosition(var30, var36, var42);
                        }
                     } else if (!Double.isNaN(this.anB)) {
                        double var31 = aHu.bki.gW;
                        double var37 = aHu.bki.gX;
                        double var43 = aHu.bki.gY + 2.0 * (this.anB - aHu.bki.gY) / 3.0;
                        if (this.f(var31, var37, var43)) {
                           aHu.bki.setPosition(var31, var37, var43);
                        }
                     }

                     this.lo();
                  } else {
                     this.lo();
                  }
               } else if (this.rY == 3) {
                  ait.stop();
                  if (!this.lp()) {
                     if (!Double.isNaN(this.anC)) {
                        double var32 = this.anC;
                        double var38 = aHu.bki.gX;
                        double var44 = aHu.bki.gY;
                        if (this.f(var32, var38, var44)) {
                           aHu.bki.setPosition(var32, var38, var44);
                           this.lo();
                        }
                     } else if (!Double.isNaN(this.anB)) {
                        double var33 = aHu.bki.gW;
                        double var39 = aHu.bki.gX;
                        double var45 = this.anB;
                        if (this.f(var33, var39, var45)) {
                           aHu.bki.setPosition(var33, var39, var45);
                        }
                     }

                     double var34 = aHu.bki.gW;
                     double var40 = aHu.bki.gX;
                     double var46 = this.anB;
                     if (this.f(var34, var40, var46)) {
                     }

                     this.lo();
                     this.rY = 0;
                     this.anz = false;
                  } else {
                     this.lo();
                  }
               }
            } else {
               this.lo();
               this.rY = 0;
               this.anz = false;
            }
         } else {
            this.anz = false;
         }

         if (this.HL && !ait.isMoving()) {
            aHu.aLB.ckO.az(true);
         }

         if (aHu.bki.abP < 1) {
            this.anz = false;
         }

         if (aHu.aLB.ckO.RQ()) {
            this.gD = true;
         }

         qJ = 0;
         if (aHu.bki.ug < 0.3 && this.HL && aHu.bki.ug > 0.17) {
            this.xk().toggle();
            if (aHu.bki.aO) {
               aHu.bki.jump();
            }

            this.HL = false;
         }

         if (this.gD && !aHu.aLB.ckO.RQ()) {
            if (aHu.bki.ug < 0.3 && this.HL && !(aHu.bki.ug > 0.17)) {
            }

            this.gD = false;
         }

         if (!aHu.aLB.ckO.RS() && !aHu.aLB.ckO.RQ()) {
         }

         float var28 = hV == 1 ? 90.0F : 0.0F;
         if (net.minecraft.util.bt.bN(aHu.bki.pn - anA) < var28) {
            anA = aHu.bki.pn;
         } else if (net.minecraft.util.bt.bN(aHu.bki.pn - anA) < 0.0F) {
            anA -= var28;
         } else if (net.minecraft.util.bt.bN(aHu.bki.pn - anA) > 0.0F) {
            anA += var28;
         }

         if (qJ < 20 && !a.a.g().c(SpeedModule.class).isEnabled()) {
            if (aHu.bki.a(net.minecraft.potion.a.djM)) {
            }

            if (aHu.aLB.ckO.RQ()) {
               if (aHu.bki.a(net.minecraft.potion.a.djM)) {
               }

               switch (hV) {
                  case 0:
                     ait.strafe();
                     if (aHu.bki.a(net.minecraft.potion.a.djM) && aHu.bki.b(net.minecraft.potion.a.djM).dkA + 1 >= 2) {
                        aHu.bki.uh *= 1.045;
                        aHu.bki.uf *= 1.045;
                     } else if (aHu.bki.a(net.minecraft.potion.a.djM)) {
                        aHu.bki.uh *= 1.035;
                        aHu.bki.uf *= 1.035;
                     }

                     if (a.a.g().c(ScaffoldModule.class).aiO.xq().getName().equals("Off")) {
                     }

                     if (ait.speed() < 0.24) {
                     }

                     aHu.bki.ug = 0.42;
                     break;
                  case 1:
                     ait.strafe();
                     if (ait.speed() < 0.24) {
                     }

                     if (aHu.bki.a(net.minecraft.potion.a.djM) && aHu.bki.b(net.minecraft.potion.a.djM).dkA + 1 >= 2) {
                     }

                     aHu.bki.ug = 0.33;
                     if (aHu.bki.a(net.minecraft.potion.a.djM) && aHu.bki.b(net.minecraft.potion.a.djM).dkA + 1 >= 2) {
                        aHu.bki.uh *= 1.015;
                        aHu.bki.uf *= 1.015;
                     } else if (aHu.bki.a(net.minecraft.potion.a.djM)) {
                        aHu.bki.uh *= 1.005;
                        aHu.bki.uf *= 1.005;
                     }

                     if (a.a.g().c(ScaffoldModule.class).aiO.xq().getName().equals("Off")) {
                     }
                     break;
                  case 2:
                     if (aHu.bki.a(net.minecraft.potion.a.djM)) {
                     }

                     if (this.e(DisablerModule.class).wv.xq() && this.e(DisablerModule.class).isEnabled()) {
                        ait.strafe();
                     }

                     aHu.bki.ug = 1.0 - aHu.bki.gX % 1.0;
               }
            }
         } else if (!aHu.bki.aO) {
         }

         if (aHu.bki.ug > 0.0 && !aHu.aLB.ckO.RQ()) {
         }

         if (qJ != 20 && qJ != 21) {
            if (qJ > 20) {
            }
         } else {
            this.anx = anA;
         }

         if (qJ == 22 && !a.a.g().c(SpeedModule.class).isEnabled()) {
            if (aHu.bki.cuV == 0 && !aHu.bki.a(net.minecraft.potion.a.djM)) {
            }

            if (aHu.bki.cuV == 1) {
            }

            if (aHu.bki.ug < 0.2 && aHu.bki.ug > 0.1) {
               aHu.bki.ug -= 0.42;
            } else {
               aHu.bki.ug = -0.0784000015258789;
            }

            if (aHu.bki.a(net.minecraft.potion.a.djM)) {
            }
         }

         if (aHu.bki.abP == 1) {
         }

         if (hV == 2) {
            hV = -1;
         }

         this.xk().ajF = 1;
      }
   };
   @EventLink
   public final dk<Event_ei> anF = var0 -> {
      if (hV == 2) {
      }
   };
   @EventLink
   public final dk<Event_ea> anG = var1x -> {
      if (ait.isMoving() && aHu.aLB.ckO.RQ() && !this.e(SpeedModule.class).isEnabled()) {
         var1x.setForward(var1x.getForward() * 5.0F);
      }
   };
   @EventLink
   public final dk<Event_ep> anH = var0 -> {
      if (aHu.aLB.ckO.RQ() && (aHu.aLB.ckN.RQ() || aHu.aLB.ckL.RQ())) {
         ait.strafe(0.25);
      }

      if (ait.speed() < 0.19 && aHu.aLB.ckO.RQ() && aHu.bki.abP > 9) {
         ait.strafe(0.19);
      }

      if (qJ >= 16 && aHu.bki.a(net.minecraft.potion.a.djM)) {
      }
   };
   @EventLink
   public final dk<Event_dx> anI = var1x -> {
      if (var1x.cO() == this.xk().getKey() && !this.HL && aHu.aLB.ckO.RQ() && !a.a.g().c(SpeedModule.class).isEnabled()) {
         var1x.cF();
         this.HL = true;
      }
   };
   @EventLink
   public final dk<Event_ff> anJ = var0 -> {
   };
   @EventLink
   public final dk<Event_fj> anK = var1x -> {
      double var2x = (double)aHu.bki.pn;
      double var4 = Math.toRadians(var2x);
      double var10000 = -Math.sin(var4);
      double var8 = Math.cos(var4);
      double var10 = var8 * 1.0;
      if (var10 < 0.0) {
         boolean var17 = true;
      } else {
         boolean var18 = false;
      }

      label41: {
         if (var1x.ds() instanceof net.minecraft.network.play.client.k var13
            && var13.getPlacedBlockDirection() == 1
            && (var13.lN() == null || var13.lN().bP() != Item.I(Blocks.cQa))) {
            this.anu = true;
            this.anv++;
            if (this.anv >= 2) {
            }
            break label41;
         }

         if (var1x.ds() instanceof net.minecraft.network.play.client.k var14 && (var14.lN() == null || var14.lN().bP() != Item.I(Blocks.cQa))) {
            this.anv = 0;
            this.anu = false;
         }
      }

      if (this.anu && !this.e(SpeedModule.class).isEnabled() && this.anv >= 2 && hV == 1) {
      }
   };
   @EventLink
   public final dk<Event_ee> anL = var1x -> {
      if (!this.e(SpeedModule.class).isEnabled() && aHu.aLB.ckO.RQ() && !aHu.bki.a(net.minecraft.potion.a.djM)) {
         ait.strafe(0.15);
      }

      if (this.HL) {
         ait.strafe(0.0);
      }
   };

   public Scaffold_WatchdogMode_3(String var1, ScaffoldModule var2) {
      super(var1, var2);
   }

   @Override
   public void onEnable() {
      this.anu = false;
      bu var10000 = this.d(bu.class);
      bu.setSlot(aiy.wr());
      this.anw = 0;
      this.HL = false;
      this.anB = Double.NaN;
      qJ = 0;
      this.rY = 0;
      anA = aHu.bki.pn;
      this.anz = false;
      if (aHu.bki.aO) {
         hV = 0;
      } else {
         hV = 100;
      }

      if (a.a.g().c(ScaffoldModule.class).aiO.xq().getName().equals("Off") && !aHu.bki.aO) {
         this.any = true;
      }

      this.gD = false;
   }

   @Override
   public void onDisable() {
      this.anz = false;
      this.any = false;
      this.HL = false;
      anA = aHu.bki.pn;
      hV = 100;
      this.rY = 0;
      if (aHu.aLB.ckO.RQ()) {
         ait.strafe(0.23);
      }
   }

   public void lo() {
      this.anD = (int)Math.floor(aHu.bki.gX);
      double var1 = (double)aHu.bki.pn;
      double var3 = Math.toRadians(var1);
      double var10000 = -Math.sin(var3);
      double var7 = Math.cos(var3);
      double var9 = var7 * 1.0;
      boolean var11 = var9 < 0.0;
      Vector3d var12;
      if (var11) {
         bs.d(false);
         bs.a(new Vector2f((float)((double)(aHu.bki.pn - 164.0F) + (Math.random() - 0.5) * 3.0), 86.0F), 10.0, cb.gG);
         var12 = new Vector3d(1.0, 0.0, 0.0);
      } else {
         var12 = new Vector3d(0.0, 0.0, 1.0);
      }

      this.xk().ajy = var12;
      ajj.d(var12);
      if (!ait.isMoving() && !var11) {
         bs.d(false);
         float var14 = (float)(var1 + 164.0 + (Math.random() - 0.5) * 3.0);
         float var15 = 86.0F;
         bs.d(false);
         bs.a(new Vector2f(var14, var15), 10.0, cb.gG);
      }
   }

   private boolean lp() {
      int var1 = (int)Math.floor(aHu.bki.gW);
      int var2 = (int)Math.floor(aHu.bki.gX);
      int var3 = (int)Math.floor(aHu.bki.gY);
      Block[] var4 = new Block[]{
         aiv.p((double)(var1 + 1), (double)var2, (double)var3),
         aiv.p((double)(var1 - 1), (double)var2, (double)var3),
         aiv.p((double)var1, (double)var2, (double)(var3 + 1)),
         aiv.p((double)var1, (double)var2, (double)(var3 - 1))
      };

      for (Block var8 : var4) {
         if (var8 instanceof BlockAir) {
            return false;
         }
      }

      return true;
   }

   private boolean f(double var1, double var3, double var5) {
      float var7 = aHu.bki.width / 2.0F;
      double var8 = var1 - (double)var7;
      double var10 = var3;
      double var12 = var5 - (double)var7;
      double var14 = var1 + (double)var7;
      double var16 = var3 + (double)aHu.bki.height;
      double var18 = var5 + (double)var7;

      for (int var20 = net.minecraft.util.bt.aI(var8); var20 <= net.minecraft.util.bt.aI(var14); var20++) {
         for (int var21 = net.minecraft.util.bt.aI(var10); var21 <= net.minecraft.util.bt.aI(var16); var21++) {
            for (int var22 = net.minecraft.util.bt.aI(var12); var22 <= net.minecraft.util.bt.aI(var18); var22++) {
               Block var23 = aiv.p((double)var20, (double)var21, (double)var22);
               if (!(var23 instanceof BlockAir)) {
                  return false;
               }
            }
         }
      }

      return true;
   }
}
