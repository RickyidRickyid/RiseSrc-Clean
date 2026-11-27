package hackclient.rise;

import java.util.Objects;
import java.util.Random;
import net.minecraft.block.BlockIce;
import net.minecraft.block.BlockPackedIce;
import net.minecraft.init.Blocks;
import net.minecraft.network.play.server.t;

public class Speed_WatchdogMode extends aks<SpeedModule> {
   private final BooleanModeValue TR = new BooleanModeValue("Type", this)
      .add(new SubMode("Strafe"))
      .add(new SubMode("Low Strafe"))
      .add(new SubMode("NCP Strafe"))
      .cr("Low Strafe");
   public final BooleanValue TS = new BooleanValue("Air Strafe", this, true);
   public final BooleanValue TT = new BooleanValue("Always Glide Strafe", this, true);
   public final BooleanValue TU = new BooleanValue("Friction Override", this, true);
   public final BooleanValue TV = new BooleanValue("Friction Full Disabler", this, true);
   public final BooleanValue TW = new BooleanValue("Damage Boost", this, false);
   public final BooleanValue TX = new BooleanValue("Damage Strafe (Hypixel Fly Disabler)", this, false);
   public final BooleanValue TY = new BooleanValue("UHC Mode", this, false);
   public final BooleanValue TZ = new BooleanValue("Alternate Motion", this, false);
   public static boolean Ua = false;
   boolean Ub = false;
   public static boolean Uc = false;
   boolean Ud = false;
   boolean Ue = false;
   boolean Uf = false;
   boolean Ug = false;
   private double NV;
   private int RN;
   private int sI;
   private boolean vj;
   private int Uh;
   private boolean Ui;
   public static boolean HL;
   private boolean En;
   private boolean Uj;
   private static float SE = 0.0F;
   private static final float Uk = 8.0F;
   @EventLink
   public final dk<Event_ea> Ul = var0 -> var0.setJump(false);
   @EventLink
   public final dk<Event_fi> Um = var1x -> {
      if (!this.e(VelocityModule.class).isEnabled()
         && this.TR.xq().getName() == "Low Strafe"
         && var1x.ds() instanceof t var2x
         && var2x.getEntityID() == aHu.bki.getEntityId()
         && (aHu.bki.tT == 1 || aHu.bki.tT == 2 || aHu.bki.tT == 3)) {
         var1x.cF();
      }
   };
   @EventLink(
      cH = 3
   )
   public final dk<ej> Un = var1x -> {
      Ua = this.TW.xq();
      Uc = this.TX.xq();
      if (ait.isMoving()) {
         if (aHu.bki.ae < 10 && this.TX.xq()) {
            ait.strafe();
         } else if (aHu.bki.ae == 1) {
            ait.strafe();
         }
      } else if (aHu.bki.ae == 1) {
         aHu.bki.uf *= -1.0;
         aHu.bki.uh *= -1.0;
      }

      if (aHu.bki.isInWater() && aHu.bki.cvu && aHu.bki.isInLava()) {
         this.vj = true;
      } else {
         if (this.e(ScaffoldModule.class).isEnabled()) {
            this.Ue = true;
         }

         if (aHu.bki.cvm || aHu.bki.abP < 2) {
            this.Uj = true;
            this.RN = aHu.bki.aUE + 9;
         }

         if (!aHu.bki.cvm && aHu.bki.aUE > this.RN) {
            this.Uj = false;
            this.Ui = false;
         }

         if (aiv.q(0.0, -1.0, 0.0) == Blocks.cRT || aiv.q(0.0, -1.0, 0.0) == Blocks.cQa) {
            this.Ub = true;
         } else if (aHu.bki.tT > 1) {
            this.Ub = false;
         }

         if (aHu.bki.aO) {
            this.Uf = false;
         }

         if (aiv.q(0.0, aHu.bki.ug, 0.0) != Blocks.cOs) {
            this.vj = false;
         }

         if (aHu.bki.cvr && !aHu.bki.aO && this.TR.xq().getName() == "Low Strafe" && aiv.b(2.0, true)) {
            this.vj = true;
         }

         if (aHu.bki.cwr <= 10) {
         }

         double var2x = var1x.getPosY();
         if (Math.abs(var2x - (double)Math.round(var2x)) > 0.0325 && aHu.bki.aO) {
            this.Ud = true;
         } else if (aHu.bki.aO) {
            this.Ud = false;
         }

         if (aHu.bki.aO && aHu.bki.cvu) {
         }

         if (aHu.bki.cvu) {
            aHu.bki.ug = -0.0784000015258789;
            ait.strafe(ait.getAllowedHorizontalDistance() * 3.1);
         }

         if (aHu.bki.cvu && aHu.bki.a(net.minecraft.potion.a.djM) && aHu.bki.b(net.minecraft.potion.a.djM).dkA + 1 >= 1 && !aHu.bki.aO) {
            ait.strafe(ait.getAllowedHorizontalDistance() * 3.8);
         }

         if (aHu.bki.cvu && aHu.bki.a(net.minecraft.potion.a.djM) && aHu.bki.b(net.minecraft.potion.a.djM).dkA + 1 >= 2 && !aHu.bki.aO) {
            ait.strafe(ait.getAllowedHorizontalDistance() * 4.0);
         }

         if (aiv.b(0.0, true)) {
         }

         if ((double)bd.cY > 1.4) {
         }

         if (aHu.bki.aO && !(Math.abs(var2x - (double)Math.round(var2x)) > 0.03) && !this.Ue) {
         }

         if (aHu.bki.tT == 5 && !this.Ue) {
            this.Ue = false;
         }
      }
   };
   @EventLink
   public final dk<Event_fa> Uo = var0 -> {
      if (aHu.bki.ug < 0.0) {
      }
   };
   @EventLink(
      cH = 3
   )
   public final dk<Event_ep> Up = var1x -> {
      if (aHu.bki.cuV > 1 && this.e(ScaffoldModule.class).isEnabled() && aHu.bki.aUE % 3 == 1) {
         ait.stop();
      } else {
         if (aHu.bki.ae < 2 && this.TX.xq() && this.TR.xq().getName() != "Strafe") {
            this.vj = true;
         }

         if (aHu.bki.ae < 20 && this.TX.xq()) {
            ait.partialStrafePercent(100.0);
         }

         if (aHu.bki.isInWater() && aHu.bki.cvu && aHu.bki.isInLava()) {
            this.vj = true;
         } else {
            if (this.e(ScaffoldModule.class).isEnabled() && aHu.bki.a(net.minecraft.potion.a.djM) && aHu.aLB.ckO.RQ()) {
               this.Uj = true;
               this.RN = aHu.bki.aUE + 8;
            }

            double var2x = net.minecraft.util.bt.aM(Math.toDegrees(ait.direction()));
            double var4 = net.minecraft.util.bt.aM(Math.toDegrees(Math.atan2(aHu.bki.uh, aHu.bki.uf)) - 90.0);
            if ((
                  !(aHu.bkp instanceof net.minecraft.client.gui.inventory.h)
                     || this.TR.xq().getName() == "Strafe"
                     || !this.e(InventoryMoveModule.class).isEnabled()
               )
               && !InventoryMove_WatchdogMode.Mm) {
               if (aHu.bkp instanceof net.minecraft.client.gui.inventory.h && this.e(InventoryMoveModule.class).isEnabled() || InventoryMove_WatchdogMode.Mm) {
                  return;
               }
            } else {
               HL = true;
            }

            label1259: {
               label1277: {
                  String var6 = this.TR.xq().getName();
                  byte var7 = -1;
                  label1100:
                  switch (var6.hashCode()) {
                     case -1808126673:
                        if (!var6.equals("Strafe")) {
                           break label1259;
                        }

                        boolean var47 = false;
                        break label1277;
                     case -475455564:
                        if (!var6.equals("NCP Strafe")) {
                           break label1259;
                        }

                        var7 = 2;
                     default:
                        switch (var7) {
                           case 0:
                              break label1277;
                           case 1:
                              break label1100;
                           case 2:
                              if (this.TX.xq() && aHu.bki.ae > 20) {
                              }

                              if (aHu.bki.aO && ait.isMoving()) {
                                 ait.strafe(ait.getAllowedHorizontalDistance());
                                 aHu.bki.jump();
                              }

                              double var10000 = aHu.bki.gX % 1.0;
                              if (aHu.bki.tT == 1 && !this.vj) {
                                 if (aHu.bki.a(net.minecraft.potion.a.djM) && aHu.bki.b(net.minecraft.potion.a.djM).dkA + 1 >= 2) {
                                    ait.strafe(0.48);
                                 } else if (aHu.bki.a(net.minecraft.potion.a.djM) && aHu.bki.b(net.minecraft.potion.a.djM).dkA + 1 == 1) {
                                    ait.strafe(0.4);
                                 } else {
                                    ait.strafe(0.334);
                                 }

                                 aHu.bki.ug += 0.03F;
                                 ait.preventDiagonalSpeed();
                              }

                              if (aHu.bki.tT == 2 && !this.vj) {
                                 double var42 = aHu.bki.uf;
                                 double var44 = aHu.bki.uh;
                                 ait.strafe();
                                 aHu.bki.uh = (aHu.bki.uh * 1.0 + var44 * 3.0) / 4.0;
                                 aHu.bki.uf = (aHu.bki.uf * 1.0 + var42 * 3.0) / 4.0;
                                 ait.useDiagonalSpeed();
                                 aHu.bki.ug -= 0.005F;
                              }

                              if (aHu.bki.tT == 3 && !this.vj) {
                                 ait.useDiagonalSpeed();
                                 aHu.bki.ug -= 0.04F;
                              }

                              if (aHu.bki.tT == 4 && (aHu.bki.ae > 1 || this.TW.xq()) && !this.vj) {
                                 ait.useDiagonalSpeed();
                                 aHu.bki.ug -= 0.05F;
                              }

                              if (aHu.bki.tT == 5 && !this.vj) {
                                 ait.useDiagonalSpeed();
                              }

                              if (aHu.bki.tT == 6 && !this.vj && aHu.bki.ae > 10 && this.TX.xq()) {
                                 ait.useDiagonalSpeed();
                                 aHu.bki.uh *= 1.01;
                                 aHu.bki.uf *= 1.01;
                              }

                              if (aHu.bki.tT == 7 && !this.vj && aHu.bki.ae > 10 && this.TX.xq()) {
                                 ait.useDiagonalSpeed();
                                 if (!aHu.bki.a(net.minecraft.potion.a.djM)) {
                                    aHu.bki.uh *= 1.01;
                                    aHu.bki.uf *= 1.01;
                                 } else {
                                    aHu.bki.uh *= 1.008;
                                    aHu.bki.uf *= 1.008;
                                 }
                              }

                              if (aHu.bki.tT == 8 && aiv.q(0.0, aHu.bki.ug * 3.0, 0.0) != Blocks.cOs) {
                                 ait.useDiagonalSpeed();
                                 if (this.TT.xq()) {
                                    aHu.bki.ug += 0.075F;
                                    ait.strafe();
                                 }
                              }

                              if (aHu.bki.tT == 9 && aiv.q(0.0, aHu.bki.ug * 3.0, 0.0) != Blocks.cOs) {
                                 ait.useDiagonalSpeed();
                                 if (this.TT.xq()) {
                                    ait.strafe();
                                 }
                              }

                              if (aiv.q(0.0, aHu.bki.ug, 0.0) != Blocks.cOs) {
                                 if (aHu.bki.a(net.minecraft.potion.a.djM) && aHu.bki.b(net.minecraft.potion.a.djM).dkA + 1 >= 2) {
                                    ait.strafe(0.45);
                                 } else if (aHu.bki.a(net.minecraft.potion.a.djM) && aHu.bki.b(net.minecraft.potion.a.djM).dkA + 1 == 1) {
                                    ait.strafe(0.375);
                                 } else {
                                    ait.strafe(0.31);
                                 }
                              }

                              if (this.e(ScaffoldModule.class).isEnabled() && aHu.aLB.ckO.RQ()) {
                                 if (aHu.bki.aO && HL) {
                                    this.xk().toggle();
                                    HL = false;
                                 }
                              } else if ((this.vj || aHu.bki.tT > 4 || aHu.bki.aO) && HL) {
                                 this.xk().toggle();
                                 HL = false;
                              }

                              if (ait.speed() <= 0.125) {
                                 ait.strafe(0.125);
                              }

                              double var56 = Math.hypot(aHu.bki.uf - (aHu.bki.cvC - aHu.bki.cvF), aHu.bki.uh - (aHu.bki.cvE - aHu.bki.cvH));
                              if (var56 <= 0.0125) {
                                 ait.strafe();
                              }
                           default:
                              break label1259;
                        }
                     case 1244080027:
                        if (!var6.equals("Low Strafe")) {
                           break label1259;
                        }

                        boolean var46 = true;
                  }

                  ait.useDiagonalSpeed();
                  if (aiv.b(0.5, true)) {
                  }

                  if (this.TX.xq() && aHu.bki.ae > 20) {
                  }

                  if (aHu.bki.a(net.minecraft.potion.a.djM) && aHu.bki.aO) {
                     if (this.e(ScaffoldModule.class).isEnabled() && aHu.aLB.ckO.RQ()
                        || this.Uj
                        || !(ait.speed() < ait.getAllowedHorizontalDistance()) && aHu.bki.ae <= 5 && this.TW.xq()) {
                        if (!this.e(ScaffoldModule.class).isEnabled() || this.Uj || !(ait.speed() < 0.29) && aHu.bki.ae <= 5 && this.TW.xq()) {
                           if (ait.speed() < 0.29 && aHu.bki.ae < 5 && this.TW.xq() && !this.Uj) {
                              aHu.bki.jump();
                              if (aHu.bki.ae > 1) {
                                 ait.strafe();
                              }
                           } else {
                              ait.strafe(0.29);
                              aHu.bki.jump();
                           }
                        } else {
                           ait.strafe(0.29);
                           aHu.bki.jump();
                        }
                     } else {
                        ait.strafe(this.TT.xq() ? ait.getAllowedHorizontalDistance() : ait.getAllowedHorizontalDistance());
                        aHu.bki.jump();
                     }
                  } else if (aHu.bki.aO) {
                     if (this.Uj || !(ait.speed() < ait.getAllowedHorizontalDistance()) && aHu.bki.ae <= 5 && this.TW.xq()) {
                        if (this.e(ScaffoldModule.class).isEnabled()) {
                           ait.strafe(0.23);
                           aHu.bki.jump();
                        } else if (!(ait.speed() < ait.vX()) && aHu.bki.ae <= 5 && this.TW.xq()) {
                           aHu.bki.jump();
                           if (aHu.bki.ae > 1) {
                              ait.strafe();
                           }
                        } else {
                           ait.strafe(ait.vX());
                           aHu.bki.jump();
                        }
                     } else {
                        ait.strafe(ait.getAllowedHorizontalDistance());
                        aHu.bki.jump();
                     }
                  }

                  if (aHu.bki.tT == 1 && !this.vj) {
                     this.Ug = true;
                     aHu.bki.ug += 0.057F;
                     if (!aHu.bki.a(net.minecraft.potion.a.djM)
                        || this.e(ScaffoldModule.class).isEnabled() && aHu.aLB.ckO.RQ()
                        || aHu.bki.b(net.minecraft.potion.a.djM).dkA + 1 < 2
                        || this.vj
                        || this.Uj
                        || !(ait.speed() < 0.48) && aHu.bki.ae <= 5 && this.TW.xq()) {
                        if (!aHu.bki.a(net.minecraft.potion.a.djM)
                           || aHu.bki.b(net.minecraft.potion.a.djM).dkA + 1 < 2
                           || !(ait.speed() < 0.4) && aHu.bki.ae <= 5 && this.TW.xq()) {
                           if (this.Uj
                              || !aHu.bki.a(net.minecraft.potion.a.djM)
                              || aHu.bki.b(net.minecraft.potion.a.djM).dkA + 1 != 1
                              || !(ait.speed() < 0.41) && aHu.bki.ae <= 5 && this.TW.xq()) {
                              if (!this.Uj
                                 || !aHu.bki.a(net.minecraft.potion.a.djM)
                                 || aHu.bki.b(net.minecraft.potion.a.djM).dkA + 1 != 1
                                 || !(ait.speed() < 0.41) && aHu.bki.ae <= 5 && this.TW.xq()) {
                                 if (!(ait.speed() < 0.33) && aHu.bki.ae <= 3 && this.TW.xq()) {
                                    ait.strafe();
                                 } else {
                                    ait.strafe(0.3325);
                                 }
                              } else {
                                 ait.strafe(0.35);
                              }
                           } else {
                              ait.strafe(0.41);
                           }
                        } else {
                           ait.strafe(0.4);
                        }
                     } else {
                        ait.strafe(0.4875);
                     }
                  }

                  if (aHu.bki.tT == 2 && this.TS.xq()) {
                     double var23 = aHu.bki.uf;
                     double var25 = aHu.bki.uh;
                     aHu.bki.uh = (aHu.bki.uh * 1.0 + var25 * 2.0) / 3.0;
                     aHu.bki.uf = (aHu.bki.uf * 1.0 + var23 * 2.0) / 3.0;
                     if (aHu.bki.ae < 3 && aHu.bki.ae != 1) {
                     }
                  }

                  if (aHu.bki.tT == 3 && !this.vj) {
                     aHu.bki.ug -= 0.1309F;
                  }

                  if (aHu.bki.tT == 4 && !this.vj) {
                     aHu.bki.ug -= 0.2;
                  }

                  if ((aHu.bki.tT <= 1 || aHu.bki.tT >= 6 || !aHu.bki.a(net.minecraft.potion.a.djM) || !this.TS.xq())
                     && aHu.bki.tT > 1
                     && aHu.bki.tT < 6
                     && this.TS.xq()) {
                  }

                  double var53 = net.minecraft.util.bt.aM(Math.toDegrees(ait.direction()));
                  double var54 = net.minecraft.util.bt.aM(Math.toDegrees(Math.atan2(aHu.bki.uh, aHu.bki.uf)) - 90.0);
                  double var28 = Math.abs(var53 - var54);
                  double var30 = Math.hypot(aHu.bki.uf - (aHu.bki.cvC - aHu.bki.cvF), aHu.bki.uh - (aHu.bki.cvE - aHu.bki.cvH));
                  boolean var27;
                  if (!(var28 < 5.0) && !(ahr.n(var53, var54) > 90.0) && !HL && !(var30 < 0.0125)) {
                     var27 = true;
                  } else {
                     var27 = false;
                  }

                  if (var28 < 7.0 && !this.TT.xq()) {
                  }

                  if (aHu.bki.tT == 6
                     && !this.vj
                     && aiv.ag(aHu.bki.ug * 3.0)
                     && (this.TT.xq() || var27)
                     && (ait.speed() < ait.getAllowedHorizontalDistance() * 0.994 || !this.TW.xq() || aHu.bki.ae > 5)
                     && (!this.vj || !this.TX.xq())
                     && aHu.bki.ae > 1) {
                     aHu.bki.ug += 0.075;
                     ait.strafe(ait.speed());
                     double var32 = Math.sqrt(aHu.bki.uf * aHu.bki.uf + aHu.bki.uh * aHu.bki.uh);
                     if ((var32 < ait.getAllowedHorizontalDistance() || aHu.bki.uf == 0.0 || aHu.bki.uh == 0.0)
                        && !this.vj
                        && !this.Uj
                        && aHu.bki.a(net.minecraft.potion.a.djM)
                        && !this.e(ScaffoldModule.class).isEnabled()) {
                        ait.strafe(ait.getAllowedHorizontalDistance() * 0.994);
                     } else if (!this.vj
                        && !this.e(ScaffoldModule.class).isEnabled()
                        && (var32 < ait.getAllowedHorizontalDistance() || aHu.bki.uf == 0.0 || aHu.bki.uh == 0.0)) {
                        ait.strafe(ait.getAllowedHorizontalDistance() - 0.05);
                     }
                  }

                  if (aHu.bki.tT < 7 && aiv.q(0.0, aHu.bki.ug, 0.0) != Blocks.cOs && aHu.bki.a(net.minecraft.potion.a.djM) && !this.Ud) {
                     this.Ui = true;
                     this.RN = aHu.bki.aUE + 9;
                     this.Uj = true;
                  }

                  if (aHu.bki.tT == 7
                     && !this.vj
                     && aiv.ag(aHu.bki.ug * 2.0)
                     && !this.e(ScaffoldModule.class).isEnabled()
                     && (ait.speed() < ait.getAllowedHorizontalDistance() * 1.1 || !this.TW.xq() || aHu.bki.ae > 5)
                     && aHu.bki.ae > 1) {
                     ait.strafe(this.TT.xq() ? ait.speed() : ait.getAllowedHorizontalDistance() * 1.1);
                  }

                  if (aHu.bki.tT == 9) {
                  }

                  if (!aiv.ag(aHu.bki.ug)
                     || aHu.bki.ae <= 1
                     || this.vj
                     || this.TY.xq()
                     || (aHu.bki.tT <= 6 || !this.TT.xq()) && (aHu.bki.tT <= 6 || this.TT.xq())
                     || this.Uf
                     || !(ait.speed() < ait.getAllowedHorizontalDistance() * 1.095) && this.TW.xq() && aHu.bki.ae <= 5) {
                     if ((!aiv.ag(aHu.bki.ug) || this.vj || aHu.bki.ae <= 1 || this.TY.xq() || aHu.bki.tT <= 6 || !this.TT.xq())
                        && (
                           aHu.bki.tT <= 6 || this.TT.xq() || this.Uf || !(ait.speed() < ait.getAllowedHorizontalDistance()) && this.TW.xq() && aHu.bki.ae <= 5
                        )) {
                        if (!aiv.ag(aHu.bki.ug)
                           || aHu.bki.tT <= 5
                           || this.Uf
                           || aHu.bki.ae <= 1
                           || !(ait.speed() < ait.getAllowedHorizontalDistance()) && this.TW.xq() && aHu.bki.ae <= 5) {
                           if (aiv.ag(aHu.bki.ug) && aHu.bki.tT > 5 && !this.Uf && aHu.bki.ae > 1 && this.TW.xq()) {
                              ait.strafe();
                           }
                        } else {
                           ait.strafe(ait.getAllowedHorizontalDistance());
                           this.Uf = true;
                        }
                     } else {
                        ait.strafe(ait.getAllowedHorizontalDistance());
                        this.Uf = true;
                     }
                  } else {
                     if (this.TT.xq()) {
                        if (aHu.bki.a(net.minecraft.potion.a.djM) && aHu.bki.b(net.minecraft.potion.a.djM).dkA + 1 >= 2) {
                           ait.strafe(ait.getAllowedHorizontalDistance() * 1.093);
                        } else {
                           ait.strafe(ait.getAllowedHorizontalDistance() * 1.095);
                        }
                     } else if (aHu.bki.a(net.minecraft.potion.a.djM) && aHu.bki.b(net.minecraft.potion.a.djM).dkA + 1 >= 2) {
                        ait.strafe(ait.getAllowedHorizontalDistance() * 1.093);
                     } else {
                        ait.strafe(ait.getAllowedHorizontalDistance() * 1.095);
                     }

                     this.Uf = true;
                  }

                  if (this.e(ScaffoldModule.class).isEnabled() && aHu.aLB.ckO.RQ()) {
                     if (aHu.bki.aO && HL) {
                        this.xk().toggle();
                        HL = false;
                     }
                  } else if ((this.vj || aHu.bki.tT > 3 || aHu.bki.aO) && HL) {
                     this.xk().toggle();
                     HL = false;
                  }

                  double var55 = Math.hypot(aHu.bki.uf - (aHu.bki.cvC - aHu.bki.cvF), aHu.bki.uh - (aHu.bki.cvE - aHu.bki.cvH));
                  if (var55 < 0.0125) {
                     ait.strafe();
                  }

                  if (!aHu.bki.aO && aHu.bki.tT != 11 && aHu.bki.tT != 1) {
                  }

                  if (ait.speed() < 0.1245 && this.TU.xq()) {
                     ait.strafe(0.1245);
                  }

                  if (aHu.bki.tT > 1 && !aHu.bki.cvm) {
                     ait.moveFlying(9.0E-4);
                  }
                  break label1259;
               }

               if (aHu.bki.aO && this.vj) {
                  aHu.bki.ug = 0.42;
               }

               aHu.bki.bob = true;
               if (aHu.bki.aO && !aHu.bki.a(net.minecraft.potion.a.djM) && ait.isMoving() && !this.Uj) {
                  ait.strafe(ait.getAllowedHorizontalDistance());
                  aHu.bki.jump();
               } else if (aHu.bki.aO && ait.isMoving() && !this.Uj) {
                  ait.strafe(ait.getAllowedHorizontalDistance());
                  aHu.bki.jump();
               } else if (aHu.bki.aO && ait.isMoving()) {
                  ait.strafe(ait.vX());
                  aHu.bki.jump();
               }

               if (aHu.bki.tT == 1 && aHu.bki.cvG - aHu.bki.cvD > -0.43 && !this.vj && !this.Uj) {
                  if (aHu.bki.a(net.minecraft.potion.a.djM) && aHu.bki.b(net.minecraft.potion.a.djM).dkA + 1 >= 2) {
                     ait.strafe(0.48);
                  } else if (aHu.bki.a(net.minecraft.potion.a.djM) && aHu.bki.b(net.minecraft.potion.a.djM).dkA + 1 == 1) {
                     ait.strafe(0.4);
                  } else {
                     ait.strafe(0.33);
                  }

                  ait.strafe();
               }

               if (aHu.bki.tT == 2 && this.TS.xq() && !this.vj) {
                  double var8 = aHu.bki.uf;
                  double var10 = aHu.bki.uh;
                  aHu.bki.uh = (aHu.bki.uh * 1.0 + var10 * 2.0) / 3.0;
                  aHu.bki.uf = (aHu.bki.uf * 1.0 + var8 * 2.0) / 3.0;
                  double var12 = Math.sqrt(aHu.bki.uf * aHu.bki.uf + aHu.bki.uh * aHu.bki.uh);
                  if ((var12 < ait.getAllowedHorizontalDistance() - 0.05 || aHu.bki.uf == 0.0 || aHu.bki.uh == 0.0) && !this.Uj) {
                  }
               }

               if (aHu.bki.tT == 3 && aHu.bki.a(net.minecraft.potion.a.djM)) {
               }

               if (!this.Uj
                  && (aHu.bki.tT == 2 || aHu.bki.tT == 3 || aHu.bki.tT == 4 || aHu.bki.tT == 5 || aHu.bki.tT == 6 || aHu.bki.tT == 7 || aHu.bki.tT == 8)
                  && this.TS.xq()
                  && !this.Uj) {
               }

               if (aHu.bki.tT == 8 && aiv.q(0.0, aHu.bki.ug * 4.7, 0.0) != Blocks.cOs) {
                  if (aHu.bki.a(net.minecraft.potion.a.djM)) {
                     aHu.bki.uh *= 1.001;
                     aHu.bki.uf *= 1.001;
                  } else {
                     aHu.bki.uh *= 1.001;
                     aHu.bki.uf *= 1.001;
                  }
               }

               double var48 = net.minecraft.util.bt.aM(Math.toDegrees(ait.direction()));
               double var49 = net.minecraft.util.bt.aM(Math.toDegrees(Math.atan2(aHu.bki.uh, aHu.bki.uf)) - 90.0);
               double var13 = Math.abs(var48 - var49);
               double var15 = Math.hypot(aHu.bki.uf - (aHu.bki.cvC - aHu.bki.cvF), aHu.bki.uh - (aHu.bki.cvE - aHu.bki.cvH));
               boolean var50;
               if (!(var13 < 2.0) && !(ahr.n(var48, var49) > 90.0) && !HL && !(var15 < 0.0125)) {
                  var50 = true;
               } else {
                  var50 = false;
               }

               if (aHu.bki.tT == 9 && aiv.q(0.0, aHu.bki.ug * 3.5, 0.0) != Blocks.cOs) {
                  if (!this.vj) {
                     if (aHu.bki.a(net.minecraft.potion.a.djM)) {
                        aHu.bki.uh *= 1.003;
                        aHu.bki.uf *= 1.003;
                     } else if (!this.e(ScaffoldModule.class).isEnabled()) {
                        aHu.bki.uh *= 1.003;
                        aHu.bki.uf *= 1.003;
                     }

                     if (this.TT.xq() || var50) {
                        aHu.bki.ug += 0.075;
                        ait.strafe();
                     }
                  }

                  if (this.TT.xq() && !this.Uj) {
                     double var17 = Math.sqrt(aHu.bki.uf * aHu.bki.uf + aHu.bki.uh * aHu.bki.uh);
                     if ((var17 < ait.getAllowedHorizontalDistance() - 0.02 || aHu.bki.uf == 0.0 || aHu.bki.uh == 0.0) && !this.vj && !this.Uj) {
                     }
                  }
               }

               if (aHu.bki.tT == 10 && aiv.q(0.0, aHu.bki.ug * 2.0, 0.0) != Blocks.cOs) {
                  if (!this.vj && !this.Uj) {
                     if (aHu.bki.a(net.minecraft.potion.a.djM)) {
                        aHu.bki.uh *= 1.005;
                        aHu.bki.uf *= 1.005;
                     } else {
                        aHu.bki.uh *= 1.005;
                        aHu.bki.uf *= 1.005;
                     }
                  }

                  if (this.TT.xq() && !this.Uj) {
                     double var51 = Math.sqrt(aHu.bki.uf * aHu.bki.uf + aHu.bki.uh * aHu.bki.uh);
                     if ((var51 < ait.getAllowedHorizontalDistance() || aHu.bki.uf == 0.0 || aHu.bki.uh == 0.0) && !this.vj && !this.Uj) {
                        ait.strafe(ait.getAllowedHorizontalDistance());
                     }

                     ait.strafe();
                  }
               }

               if (aiv.q(0.0, aHu.bki.ug, 0.0) != Blocks.cOs) {
                  ait.strafe();
                  if (aHu.bki.tT == 11) {
                     if (aHu.bki.a(net.minecraft.potion.a.djM) && aHu.bki.b(net.minecraft.potion.a.djM).dkA + 1 >= 2) {
                        ait.strafe(0.45);
                     } else if (aHu.bki.a(net.minecraft.potion.a.djM) && aHu.bki.b(net.minecraft.potion.a.djM).dkA + 1 == 1) {
                        ait.strafe(0.375);
                     } else {
                        ait.strafe(0.31);
                     }
                  }
               }

               double var52 = ait.vX() / 2.29;
               this.NV = Math.hypot(aHu.bki.uf - (aHu.bki.cvC - aHu.bki.cvF), aHu.bki.uh - (aHu.bki.cvE - aHu.bki.cvH));
               if (this.NV < 0.0125 && this.TU.xq()) {
                  ait.strafe();
               }

               if (this.NV > 0.0125 && this.NV < ait.vX() && this.TU.xq()) {
               }

               ait.useDiagonalSpeed();
               if (ait.speed() < 0.125) {
                  ait.strafe(0.125);
               }
            }

            if (ait.speed() < 0.45
               || aHu.bki.a(net.minecraft.potion.a.djM) && aHu.bki.b(net.minecraft.potion.a.djM).dkA + 1 == 1 && ait.speed() < 0.55
               || aHu.bki.a(net.minecraft.potion.a.djM) && aHu.bki.b(net.minecraft.potion.a.djM).dkA + 1 >= 2 && ait.speed() < 0.55) {
               if (this.Ub && aHu.bki.aO && !this.vj) {
                  aHu.bki.uf *= 1.45;
                  aHu.bki.uh *= 1.45;
               }

               if (this.Ub && (aiv.q(0.0, aHu.bki.ug, 0.0) == Blocks.cQa || aiv.q(0.0, aHu.bki.ug, 0.0) == Blocks.cRT) && !this.vj && !this.vj) {
                  aHu.bki.uf *= 1.01;
                  aHu.bki.uh *= 1.01;
               }

               if (this.Ub && aHu.bki.tT == 1 && !this.vj) {
                  aHu.bki.uf *= 1.15;
                  aHu.bki.uh *= 1.15;
               }

               if (this.Ub && aHu.bki.tT > 1 && !this.vj && this.TR.xq().getName() == "Low Strafe") {
                  aHu.bki.uf *= 1.015;
                  aHu.bki.uh *= 1.015;
               }
            }

            if (ahr.n(var2x, var4) < 5.0
               && Objects.equals(this.TR.xq().getName(), "Low Strafe")
               && this.TV.xq()
               && (!this.Ui || aHu.bki.tT > 2 && aHu.bki.tT < 6)
               && (!aHu.aLB.ckO.RQ() || !this.e(ScaffoldModule.class).isEnabled())
               && aHu.bki.abP > 10
               && !this.vj
               && aHu.bki.ae > 1
               && ait.speed() < ait.vX() - 0.0323
               && aHu.bki.tT < 18) {
               ChatUtil.c(aHu.bki.tT);
               if (aHu.bki.a(net.minecraft.potion.a.djM)) {
                  var1x.setSpeed(ait.vX() - 0.003);
               } else {
                  var1x.setSpeed(ait.vX() - 0.001);
               }
            }
         }
      }
   };
   @EventLink
   public final dk<Event_ee> Uq = var1x -> {
      if (aHu.bki.isInLava() || aHu.bki.cvu) {
         var1x.cF();
      }

      if (!this.vj && this.TR.xq().getName() == "Low Strafe" && this.TZ.xq()) {
         var1x.setJumpMotion(0.42001F);
      } else if (this.TR.xq().getName() == "Low Strafe" && this.TZ.xq()) {
         var1x.setJumpMotion(0.42001F);
      }
   };
   @EventLink
   public final dk<Event_ei> Ur = var1x -> {
      if (aHu.bki.ae > 1 || !this.TW.xq() && aHu.bki.tT < 12) {
         double var2x = net.minecraft.util.bt.aM(Math.toDegrees(ait.direction()));
         double var4 = net.minecraft.util.bt.aM(Math.toDegrees(Math.atan2(aHu.bki.uh, aHu.bki.uf)) - 90.0);
         if (this.TS.xq() && this.TR.xq().getName() == "Strafe") {
            if (ahr.n(var2x, var4) > 90.0) {
               if (aHu.bki.a(net.minecraft.potion.a.djM)) {
                  ait.a(ait.speed(), (float)var4 - 180.0F);
               } else {
                  ait.a(ait.speed(), (float)var4 - 180.0F);
               }
            } else if (this.TX.xq() && aHu.bki.ae > 20) {
               double var11 = aHu.bki.uf;
               double var13 = aHu.bki.uh;
               ait.strafe();
               aHu.bki.uh = (aHu.bki.uh * 3.0 + var13 * 1.0) / 4.0;
               aHu.bki.uf = (aHu.bki.uf * 3.0 + var11 * 1.0) / 4.0;
            }
         } else if (this.TS.xq()) {
            if (ahr.n(var2x, var4) > 90.0) {
               ait.a(ait.speed(), (float)var4 - 180.0F);
            } else {
               if (this.TX.xq() && aHu.bki.ae > 20) {
                  double var6 = aHu.bki.uf;
                  double var8 = aHu.bki.uh;
                  ait.strafe();
                  aHu.bki.uh = (aHu.bki.uh * 3.0 + var8 * 1.0) / 4.0;
                  aHu.bki.uf = (aHu.bki.uf * 3.0 + var6 * 1.0) / 4.0;
               }

               double var10 = aHu.bki.uf;
               double var12 = aHu.bki.uh;
            }
         }
      }
   };
   @EventLink
   public final dk<Event_et> Us = var0 -> {
      if (!(var0.dg() instanceof BlockIce) && !(var0.dg() instanceof BlockPackedIce) && aHu.bki.cuV > 1) {
      }
   };
   @EventLink
   public final dk<Event_dx> Ut = var1x -> {
      if (this.TR.xq().getName() != "Strafe" && var1x.cO() == this.xk().getKey() && !HL) {
         var1x.cF();
         HL = true;
      }
   };

   public Speed_WatchdogMode(String var1, SpeedModule var2) {
      super(var1, var2);
   }

   @Override
   public void onEnable() {
      HL = false;
      if (!bb.a(true, true, false, true, true) && !this.e(ScaffoldModule.class).isEnabled()) {
         Random var1 = new Random();
         var1.nextFloat();
         var1.nextFloat();
      }

      this.Ud = false;
      this.Ug = false;
      if (a.a.g().c(ScaffoldModule.class).isEnabled()) {
      }

      this.Uf = false;
      if (this.e(ScaffoldModule.class).aiO.xq().getName().equals("On") && a.a.g().c(ScaffoldModule.class).isEnabled()) {
         ait.stop();
      }

      if (aHu.bki.aO) {
      }

      HL = false;
      if (aHu.bki.tT > 2) {
         this.vj = true;
      }

      this.Uj = false;
   }

   @Override
   public void onDisable() {
      Scaffold_WatchdogMode_3.hV = 0;
      Scaffold_WatchdogMode_3.qJ = 0;
      this.Ub = false;
      ChatUtil.c(aHu.bki.tT + ": " + aHu.bki.ae);
      this.Ug = false;
      if (a.a.g().c(ScaffoldModule.class).isEnabled()) {
         aHu.bki.uf *= 0.85;
         aHu.bki.uh *= 0.85;
      }

      if (this.e(ScaffoldModule.class).isEnabled() && aHu.aLB.ckO.RQ() && !aHu.bki.a(net.minecraft.potion.a.djM)) {
         ait.strafe(0.355);
      }

      this.vj = false;
      aHu.bki.bob = false;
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
         if (Math.abs(var9) < 8.0F) {
            SE = var6;
         } else {
            SE = SE + Math.signum(var9) * 8.0F;
         }

         SE = (SE + 360.0F) % 360.0F;
         double var10 = StrictMath.cos(Math.toRadians((double)SE + 90.0));
         double var12 = StrictMath.cos(Math.toRadians((double)SE));
         var0.setPosX(var10 * var1);
         var0.setPosZ(var12 * var1);
      }
   }
}
