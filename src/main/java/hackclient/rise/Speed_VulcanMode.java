package hackclient.rise;

import net.minecraft.block.BlockAir;

public final class Speed_VulcanMode extends aks<SpeedModule> {
   private final NumberValue Tz = new NumberValue("Speed", this, 2, 1, 10, 1);
   BooleanModeValue lK = new BooleanModeValue("Mode", this)
      .add(new SubMode("BHop"))
      .add(new SubMode("Lowhop"))
      .add(new SubMode("Funny"))
      .add(new SubMode("Use Disabler"))
      .add(new SubMode("Ground"))
      .add(new SubMode("Yport"))
      .cr("Yport");
   private int Tr;
   private int FZ;
   private double xw;
   private int Sh = 0;
   private double az = 0.0;
   private double aB = 0.0;
   private boolean zJ = false;
   @EventLink
   public final dk<Event_ee> TA = var1x -> this.Sh++;
   @EventLink
   public final dk<Event_fd> TB = var1x -> {
      String var2x = this.lK.xq().getName();
      byte var3 = -1;
      switch (var2x.hashCode()) {
         case 2038951:
            if (!var2x.equals("BHop")) {
               break;
            }

            var3 = 0;
         default:
            switch (var3) {
               case 0:
                  ait.strafe(0.22);
            }
      }
   };
   @EventLink
   public final dk<ej> TC = var1x -> {
      if (aHu.bki.ae < 2) {
         aHu.bki.uf *= 1.4;
         aHu.bki.uh *= 1.4;
         if (ait.isMoving()) {
            ait.strafe();
         } else {
            aHu.bki.uf *= -1.0;
            aHu.bki.uh *= -1.0;
         }

         if (aHu.bki.ae == 2) {
            aHu.bki.uf *= 1.3;
            aHu.bki.uh *= 1.3;
         }
      }

      if (this.lK.xq().getName().equals("BHop")) {
         if (aHu.bki.tT == 0) {
            ait.strafe();
         }

         if (aHu.bki.tT == 1) {
            ait.strafe();
         }

         if (aHu.bki.tT == 2) {
            ait.strafe();
         }

         if (aHu.bki.tT == 3) {
         }

         if (aHu.bki.tT == 4) {
            ait.strafe();
         }

         if (aHu.bki.tT == 5) {
            aHu.bki.aO = true;
            ait.strafe();
            var1x.setOnGround(true);
         }
      }

      if (this.lK.xq().getName().equals("Ground")) {
         if (aHu.bki.cyn) {
            aHu.bki.uf *= 0.75;
            aHu.bki.uh *= 0.75;
         }

         if (aHu.bki.aO && ait.isMoving()) {
            double var2x = Math.hypot(aHu.bki.uf, aHu.bki.uh);
            boolean var4 = (aHu.bki.a(net.minecraft.potion.a.djM) ? aHu.bki.b(net.minecraft.potion.a.djM).dkA + 1 : 0) >= 2;
            switch (this.FZ) {
               case 1:
                  this.xw = 0.58F;
                  var2x = var4 ? var2x + 0.2 : 0.487;
                  var1x.setOnGround(true);
                  aHu.bki.aO = true;
                  break;
               case 2:
                  var2x = var4 ? var2x * 0.71 : 0.197;
                  this.xw -= 0.0784F;
                  var1x.setOnGround(false);
                  aHu.bki.aO = true;
                  break;
               default:
                  this.FZ = 0;
                  var2x /= var4 ? 0.64 : 0.58;
                  var1x.setOnGround(true);
                  aHu.bki.aO = true;
            }

            ait.strafe(var2x);
            this.FZ++;
            var1x.setPosY(var1x.getPosY() + this.xw);
            ait.preventDiagonalSpeed();
         } else {
            ait.strafe();
            this.FZ = 0;
         }
      }
   };
   @EventLink
   public final dk<Event_ei> TD = var1x -> {
      if (this.lK.xq().getName().equals("Use Disabler")) {
         if (aHu.bki.aO) {
            aHu.bki.ug = 0.42F;
         }

         int var2x = aHu.bki.a(net.minecraft.potion.a.djM) ? aHu.bki.b(net.minecraft.potion.a.djM).dkA + 1 : 0;
         boolean var3 = aHu.bki.tT == 11;
         boolean var4 = aHu.bki.aO;
         switch (var2x) {
            case 0:
               ait.strafe(var3 ? 0.3225 : (var4 ? 0.6505 : 0.36));
               break;
            case 1:
               ait.strafe(var3 ? 0.3975 : (var4 ? 0.7255 : 0.4275));
               break;
            default:
               ait.strafe(var3 ? 0.4725 : (var4 ? 0.8005 : 0.495));
         }
      }
   };
   @EventLink
   public final dk<Event_ea> TE = var1x -> {
      if (this.lK.xq().getName().equals("BHop")) {
         var1x.setJump(false);
      }
   };
   @EventLink
   public final dk<Event_ep> TF = var1x -> {
      Math.sqrt(aHu.bki.uf * aHu.bki.uf + aHu.bki.uh * aHu.bki.uh);
      if (ait.isMoving()) {
         label372: {
            label373: {
               String var4 = this.lK.xq().getName();
               byte var5 = -1;
               label314:
               switch (var4.hashCode()) {
                  case -2012992363:
                     if (!var4.equals("Lowhop")) {
                        return;
                     }

                     boolean var18 = true;
                     break label372;
                  case 2038951:
                     if (!var4.equals("BHop")) {
                        return;
                     }

                     var5 = 2;
                     break label373;
                  case 68241258:
                     if (!var4.equals("Funny")) {
                        return;
                     }

                     var5 = 3;
                  default:
                     switch (var5) {
                        case 0:
                           break label314;
                        case 1:
                           break label372;
                        case 2:
                           break label373;
                        case 3:
                           int var14 = aiy.wr();
                           if (var14 == -1) {
                              ChatUtil.b("This speed requires a block to be in your HotBar.");
                              return;
                           }

                           if (!bb.a(false, true, false, false, false)) {
                              bu var10000 = this.d(bu.class);
                              bu.setSlot(var14);
                           }

                           int var15 = aHu.bki.a(net.minecraft.potion.a.djM) ? aHu.bki.b(net.minecraft.potion.a.djM).dkA + 1 : 0;
                           if (!bb.a(false, true, false, false, false) && this.Tr < aHu.bki.aUE) {
                              this.Tr = aHu.bki.aUE + 2;
                              net.minecraft.util.b var10002 = new net.minecraft.util.b(aHu.bki).arK();
                              int var10003 = net.minecraft.util.ao.dzH.PK();
                              bu var10004 = this.d(bu.class);
                              ahu.m(new net.minecraft.network.play.client.k(var10002, var10003, bu.bO(), 0.0F, 1.0F, 0.0F));
                           }

                           switch (aHu.bki.tT) {
                              case 0:
                                 switch (var15) {
                                    case 0:
                                       ait.strafe(0.55);
                                       break;
                                    case 1:
                                       ait.strafe(0.54);
                                       break;
                                    default:
                                       ait.strafe(0.6699999999999999);
                                 }

                                 aHu.bki.ug = 0.2F;
                                 return;
                              case 1:
                                 aHu.bki.ug = -0.0784000015258789;
                                 switch (var15) {
                                    case 0:
                                       ait.strafe(0.43);
                                       return;
                                    case 1:
                                       ait.strafe(0.49);
                                       return;
                                    default:
                                       ait.strafe(0.5700000000000001);
                                       return;
                                 }
                              case 2:
                                 switch (var15) {
                                    case 0:
                                       ait.strafe(0.37);
                                       return;
                                    case 1:
                                       ait.strafe(0.44000000000000006);
                                       return;
                                    default:
                                       ait.strafe(0.47000000000000003);
                                       return;
                                 }
                              default:
                                 return;
                           }
                        default:
                           return;
                     }
                  case 85640282:
                     if (!var4.equals("Yport")) {
                        return;
                     }

                     boolean var16 = false;
               }

               ait.strafe();
               if (ait.speed() < 0.22) {
               }

               if (aHu.bki.tT == 1) {
                  aHu.bki.ug = -0.15;
               }

               if (aHu.bki.tT == 2) {
                  aHu.bki.ug = -0.3;
               }

               if (aHu.bki.aO) {
               }

               double var6 = Math.hypot(aHu.bki.uf - (aHu.bki.cvC - aHu.bki.cvF), aHu.bki.uh - (aHu.bki.cvE - aHu.bki.cvH));
               if (var6 < 0.022) {
               }

               if ((aHu.bki.cxN > 0 || aHu.bki.ae < 40) && this.e(VelocityModule.class).qR.xq().getName() == "Vulcan") {
               }

               if (aHu.bki.aO) {
                  aHu.bki.jump();
                  if ((!aHu.bki.a(net.minecraft.potion.a.djM) || aHu.bki.ae <= 11) && aHu.bki.ae > 11) {
                  }
               }

               if (aHu.bki.tT == 1) {
                  if (aHu.bki.a(net.minecraft.potion.a.djM) && aHu.bki.ae > 11) {
                     ait.strafe(0.05 * (double)(1 + aHu.bki.b(net.minecraft.potion.a.djM).ajR()) + 0.308);
                  } else if (aHu.bki.ae > 11) {
                     ait.strafe(0.3035);
                  } else {
                     ait.strafe();
                  }
               }

               if (aHu.bki.tT == 2 && (!aHu.bki.a(net.minecraft.potion.a.djM) || aHu.bki.ae <= 11)) {
                  if (aHu.bki.ae > 11) {
                     ait.strafe();
                  } else {
                     ait.strafe();
                  }
               }

               ait.preventDiagonalSpeed();
               return;
            }

            if (aHu.bki.ae == 1) {
            }

            if (ait.speed() < 0.22) {
               ait.strafe(0.22);
            }

            if ((aHu.bki.cxN > 0 || aHu.bki.cvN < 50) && this.e(VelocityModule.class).qR.xq().getName() == "Vulcan") {
            }

            double var12 = Math.hypot(aHu.bki.uf - (aHu.bki.cvC - aHu.bki.cvF), aHu.bki.uh - (aHu.bki.cvE - aHu.bki.cvH));
            if (var12 < 0.022) {
               ait.strafe();
            }

            if (ait.speed() < 0.22) {
               ait.strafe(0.22);
            }

            switch (aHu.bki.tT) {
               case 0:
                  if (!aHu.bki.a(net.minecraft.potion.a.djM) && aHu.bki.ae > 30) {
                     aHu.bki.uf *= 0.985;
                     aHu.bki.uh *= 0.985;
                  }

                  if (!(aiv.q(0.0, aHu.bki.ug, 0.0) instanceof BlockAir)) {
                     aHu.bki.jump();
                  }

                  if (ait.speed() < 487.0 && aHu.bki.ae > 10) {
                     ait.strafe(0.487);
                     break;
                  }

                  ait.strafe();
                  break;
               case 1:
                  if (ait.speed() < 0.3355 && aHu.bki.ae > 10) {
                     ait.strafe(0.3355);
                  } else {
                     ait.strafe();
                  }

                  if (!aHu.bki.a(net.minecraft.potion.a.djM)
                     || aHu.bki.b(net.minecraft.potion.a.djM).dkA + 1 < 2
                     || !(ait.speed() < 0.06 * (double)(1 + aHu.bki.b(net.minecraft.potion.a.djM).ajR()) + 0.487)) {
                     if (aHu.bki.a(net.minecraft.potion.a.djM)
                        && aHu.bki.b(net.minecraft.potion.a.djM).dkA + 1 == 1
                        && ait.speed() < 0.06 * (double)(1 + aHu.bki.b(net.minecraft.potion.a.djM).ajR()) + 0.41) {
                        ait.strafe();
                     } else {
                        ait.strafe();
                        if (ait.speed() < 0.3355) {
                        }
                     }
                  }
               case 2:
               case 3:
               case 4:
               case 6:
               case 7:
               case 8:
               case 11:
               default:
                  break;
               case 5:
                  if (aHu.bki.ae > 10) {
                     ait.strafe(0.27);
                  }

                  if (!(aiv.q(0.0, 1.0, 0.0) instanceof BlockAir)) {
                     aHu.bki.ug = 0.003;
                  }
                  break;
               case 9:
                  if (!(aiv.q(0.0, aHu.bki.ug, 0.0) instanceof BlockAir)) {
                     ait.strafe();
                  }

                  if ((
                        !aHu.bki.a(net.minecraft.potion.a.djM)
                           || aHu.bki.b(net.minecraft.potion.a.djM).dkA + 1 < 2
                           || !(ait.speed() < 0.06 * (double)(1 + aHu.bki.b(net.minecraft.potion.a.djM).ajR()) + 0.46)
                     )
                     && (
                        !aHu.bki.a(net.minecraft.potion.a.djM)
                           || aHu.bki.b(net.minecraft.potion.a.djM).dkA + 1 != 1
                           || !(ait.speed() < 0.06 * (double)(1 + aHu.bki.b(net.minecraft.potion.a.djM).ajR()) + 0.385)
                     )) {
                     if (ait.speed() < 0.299) {
                        ait.strafe(0.299);
                     } else {
                        ait.strafe();
                     }
                  }

                  aHu.bki.ug = -0.8;
                  break;
               case 10:
                  aHu.bki.ug = -10.0;
            }

            this.a(aHu.bki.gY, aHu.bki.gW, aHu.bki.isSprinting(), aHu.bki.cwl, aHu.bki.tT);
            ait.useDiagonalSpeed();
            return;
         }

         if ((aHu.bki.cxN > 0 || aHu.bki.ae < 40) && this.e(VelocityModule.class).qR.xq().getName() == "Vulcan") {
            ait.strafe();
         }

         if (ait.speed() < 0.22) {
            ait.strafe(0.22);
         }

         double var19 = ait.vX() / 2.29;
         double var10 = Math.hypot(aHu.bki.uf - (aHu.bki.cvC - aHu.bki.cvF), aHu.bki.uh - (aHu.bki.cvE - aHu.bki.cvH));
         if (var10 < 0.022) {
            ait.strafe();
         }

         switch (aHu.bki.tT) {
            case 0:
               aHu.bki.jump();
               if (aHu.bki.a(net.minecraft.potion.a.djM) && aHu.bki.ae > 11) {
                  ait.strafe(0.06 * (double)(1 + aHu.bki.b(net.minecraft.potion.a.djM).ajR()) + 0.485);
               } else if (aHu.bki.ae > 11) {
                  ait.strafe(0.485);
               } else {
                  ait.strafe();
               }
               break;
            case 1:
               ait.strafe();
               break;
            case 2:
               if (this.Sh % 4 != 1 && !aHu.bki.cvr) {
                  aHu.bki.ug = ait.predictedMotion(aHu.bki.ug, 2);
               }
            case 3:
            case 6:
            case 7:
            case 9:
            default:
               break;
            case 4:
               if (this.Sh % 4 == 1 || aHu.bki.cvr) {
                  aHu.bki.ug = ait.predictedMotion(aHu.bki.ug, 4);
               }
               break;
            case 5:
               if (this.Sh % 4 == 1) {
                  ait.strafe();
               }
               break;
            case 8:
               ait.strafe();
         }

         if (!(aiv.q(0.0, aHu.bki.ug, 0.0) instanceof BlockAir)) {
            ait.strafe();
         }

         this.a(aHu.bki.gY, aHu.bki.gW, aHu.bki.isSprinting(), aHu.bki.cwl, aHu.bki.tT);
      }
   };
   @EventLink
   public final dk<Event_ff> TG = var1x -> {
      String var2x = this.lK.xq().getName();
      byte var3 = -1;
      switch (var2x.hashCode()) {
         case 85640282:
            if (!var2x.equals("Yport")) {
               break;
            }

            var3 = 0;
         default:
            switch (var3) {
               case 0:
                  if (aHu.bki.tT == 0) {
                     ait.strafe();
                  }

                  if (aHu.bki.tT == 2) {
                     ait.strafe();
                  }

                  if (aHu.bki.tT == 3) {
                     ait.strafe();
                  }

                  this.a(aHu.bki.gY, aHu.bki.gW, aHu.bki.isSprinting(), aHu.bki.cwl, aHu.bki.tT);
            }
      }
   };

   public Speed_VulcanMode(String var1, SpeedModule var2) {
      super(var1, var2);
   }

   @Override
   public void onDisable() {
      if (this.lK.xq().getName().equals("Ground")) {
         ait.strafe(ait.getAllowedHorizontalDistance() * 0.6 - 0.02);
      }
   }

   public void a(double var1, double var3, boolean var5, int var6, int var7) {
      double var8 = (aHu.bki.cvC - aHu.bki.cvF) * 0.91F;
      double var10 = (aHu.bki.cvC - aHu.bki.cvF) * 0.91F;
      double var12 = 1000000.0;
      double var14 = var1 * var12;
      double var16 = var3 * var12;
      double var18 = var14 - var8;
      double var20 = var16 - var10;
      double var22 = Math.hypot(var18, var20);
      var22 /= this.zJ ? 1.3 : 1.3;
      var22 -= !var5 && var6 >= 2 ? 0.026 : 0.026;
      if (aHu.bki.aUE % 2 == 0) {
      }

      boolean var24 = var22 > 0.0075 && Math.hypot(var14, var16) > 0.25 && var7 > 2;
      if (!var24) {
         ait.strafe();
      }

      this.az = var14;
      this.aB = var16;
      this.zJ = var5;
   }
}
