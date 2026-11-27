package hackclient.rise;

import net.minecraft.network.Packet;
import net.minecraft.network.play.server.t;

public class Flight_Mode_ne extends aks<FlightModule> {
   private final BooleanModeValue GE = new BooleanModeValue("Lag Mode", this)
      .add(new SubMode("Packet"))
      .add(new SubMode("VoidTP"))
      .add(new SubMode("VoidTP2"))
      .add(new SubMode("Packet2"))
      .add(new SubMode("Packet3"))
      .cr("Packet");
   private final BooleanModeValue GF = new BooleanModeValue("Jump Mode", this).add(new SubMode("SlowJump")).add(new SubMode("Jump")).cr("SlowJump");
   private final BooleanValue GG = new BooleanValue("Motion Modify", this, false);
   private final NumberValue GH = new NumberValue("Motion", this, 0.27, 0.12, 0.4, 0.01, () -> !this.GG.xq());
   private final NumberValue GI = new NumberValue("Offset Size", this, 10.0, 10.0, 1024.0, 1.0);
   private final BooleanValue GJ = new BooleanValue("Spoof Ground", this, false);
   private final NumberValue GK = new NumberValue("Timer", this, 0.1, 0.05, 1.0, 0.01);
   private final NumberValue GL = new NumberValue("Min Flags", this, 1.0, 1.0, 5.0, 1.0);
   private final BooleanValue GM = new BooleanValue("C06 To C04", this, false);
   private final BooleanValue GN = new BooleanValue("Flat Test", this, false);
   private final NumberValue GO = new NumberValue("Flat Ticks", this, 10.0, 8.0, 12.0, 1.0);
   private final BooleanValue GP = new BooleanValue("Stuck When Not Flagged", this, false);
   private final BooleanValue GQ = new BooleanValue("Only Send Once", this, false);
   private boolean GR;
   private boolean GS;
   private int GT;
   private int GU;
   private int hV;
   private double x;
   private double y;
   private double z;
   private double uf;
   private double ug;
   private double uh;
   private boolean GV;
   private boolean GW;
   @EventLink
   public final dk<Event_ek> GX = var1x -> {
      if (this.GU == 0 && this.hV >= 0) {
         if (aHu.bki.aO) {
            aHu.bki.jump();
         }

         if (aHu.bki.cvA >= 0.3F && !this.GV) {
            this.x = aHu.bki.gW;
            this.y = aHu.bki.gX;
            this.z = aHu.bki.gY;
            this.uf = aHu.bki.uf;
            this.ug = aHu.bki.ug;
            this.uh = aHu.bki.uh;
            this.GV = true;
         }

         if (this.hV == 7) {
            aHu.bki.uf = this.uf;
            aHu.bki.ug = this.ug;
            aHu.bki.uh = this.uh;
            this.hV = -4;
            this.GV = false;
         }

         if (this.hV != -4 && this.GV) {
            aHu.bki.uf = 0.0;
            aHu.bki.ug = 0.0;
            aHu.bki.uh = 0.0;
            aHu.bki.setPosition(this.x, this.y, this.z);
            this.hV++;
         }
      }

      if (this.GU == 1) {
         if (this.GR) {
            if (this.GG.xq()) {
               ait.strafe(this.GH.xq().doubleValue());
            }

            label69: {
               String var2x = this.GF.xq().getName();
               byte var3 = -1;
               switch (var2x.hashCode()) {
                  case -1019425297:
                     if (!var2x.equals("SlowJump")) {
                        break label69;
                     }

                     boolean var4 = false;
                     break;
                  case 2320462:
                     if (!var2x.equals("Jump")) {
                        break label69;
                     }

                     var3 = 1;
                  default:
                     switch (var3) {
                        case 0:
                           break;
                        case 1:
                           aHu.bki.jump();
                        default:
                           break label69;
                     }
               }

               aHu.bki.ug = 0.42;
            }

            aHu.bki.tT = 0;
            aHu.bka.dDF = 1.0F;
            this.GR = false;
            this.GW = false;
         } else if (this.GS) {
            if (ait.isMoving()) {
               if (aHu.bki.ug <= 0.05 && !aHu.aLB.ckO.RQ() || aHu.bki.tT >= this.GO.xq().intValue()) {
                  this.GS = false;
                  aHu.bka.dDF = 0.3F;
               }
            } else if (aHu.bki.ug < -0.1) {
               this.GS = false;
               aHu.bka.dDF = 0.1F;
            }
         }
      }
   };
   @EventLink
   public final dk<ej> GY = var1x -> {
      if (this.GU == 1 && !this.GS) {
         if (this.GP.xq()) {
            aHu.bki.setPosition(aHu.bki.cvC, aHu.bki.cvD, aHu.bki.cvE);
         }

         aHu.bka.dDF = 1.0F;
         if (!this.GQ.xq() || !this.GW) {
            label54: {
               double var2x;
               double var6;
               label53: {
                  label52: {
                     label51: {
                        aHu.bka.dDF = this.GK.xq().floatValue();
                        var2x = var1x.getPosX() + this.GI.xq().doubleValue();
                        var6 = var1x.getPosZ() + this.GI.xq().doubleValue();
                        String var8 = this.GE.xq().getName();
                        byte var9 = -1;
                        switch (var8.hashCode()) {
                           case -2001194238:
                              if (!var8.equals("VoidTP2")) {
                                 break label54;
                              }

                              var9 = 2;
                              break label51;
                           case -1911998296:
                              if (!var8.equals("Packet")) {
                                 break label54;
                              }

                              boolean var14 = false;
                              break label53;
                           case -1727122640:
                              if (!var8.equals("VoidTP")) {
                                 break label54;
                              }

                              boolean var13 = true;
                              break label52;
                           case 857595018:
                              if (!var8.equals("Packet2")) {
                                 break label54;
                              }

                              var9 = 3;
                              break;
                           case 857595019:
                              if (!var8.equals("Packet3")) {
                                 break label54;
                              }

                              var9 = 4;
                           default:
                              switch (var9) {
                                 case 0:
                                    break label53;
                                 case 1:
                                    break label52;
                                 case 2:
                                    break label51;
                                 case 3:
                                    break;
                                 case 4:
                                    double var4 = var1x.getPosY() + this.GI.xq().doubleValue();
                                    ahu.n(new net.minecraft.network.play.client.f(var2x, var4, var6, this.GJ.xq()));
                                 default:
                                    break label54;
                              }
                        }

                        double var10 = var1x.getPosY() - this.GI.xq().doubleValue();
                        ahu.n(new net.minecraft.network.play.client.f(var2x, var10, var6, this.GJ.xq()));
                        break label54;
                     }

                     var1x.setPosX(var2x);
                     var1x.setPosZ(var6);
                     var1x.setPosY(var1x.getPosY() + this.GI.xq().doubleValue());
                     break label54;
                  }

                  var1x.setPosX(var2x);
                  var1x.setPosZ(var6);
                  var1x.setPosY(var1x.getPosY() - this.GI.xq().doubleValue());
                  break label54;
               }

               double var11 = var1x.getPosY();
               ahu.n(new net.minecraft.network.play.client.f(var2x, var11, var6, this.GJ.xq()));
            }

            this.GW = true;
         }
      }
   };
   @EventLink
   public final dk<Event_fj> GZ = var1x -> {
      Packet var2x = var1x.ds();
      if (this.GV && this.GU != 1 && var2x instanceof net.minecraft.network.play.client.e) {
         var1x.cF();
      }

      if (this.GM.xq() && this.GU == 1) {
         if (var2x instanceof net.minecraft.network.play.client.h var3) {
            var1x.cF();
            ahu.n(new net.minecraft.network.play.client.f(var3.agE(), var3.agF(), var3.agG(), var3.isOnGround()));
         }

         if (var2x instanceof net.minecraft.network.play.client.g) {
            var1x.cF();
         }
      }
   };
   @EventLink
   public final dk<Event_fi> Ha = var1x -> {
      Packet var2x = var1x.ds();
      if (var2x instanceof net.minecraft.network.play.server.i) {
         if (this.GU == 1) {
            this.GT++;
            if (this.GT >= this.GL.xq().intValue() && !this.GR && !this.GS) {
               this.GR = true;
               this.GS = true;
               this.GT = 0;
            }
         } else {
            this.GU = 1;
         }
      }

      if (var2x instanceof t var3 && var3.getEntityID() == aHu.bki.getEntityId()) {
         var1x.cF();
      }
   };

   public Flight_Mode_ne(String var1, FlightModule var2) {
      super(var1, var2);
   }

   @Override
   public void onEnable() {
      this.GR = false;
      this.GS = false;
      this.GT = 0;
      this.GU = this.GN.xq() && ait.isMoving() ? 0 : 1;
      this.hV = 0;
      this.GV = false;
      this.GW = false;
   }

   @Override
   public void onDisable() {
      aHu.bka.dDF = 1.0F;
   }
}
