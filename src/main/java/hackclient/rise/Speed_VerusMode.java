package hackclient.rise;

import java.util.Random;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;

public class Speed_VerusMode extends aks<SpeedModule> {
   private int hV;
   private boolean Tp;
   private boolean Tq;
   private int Tr;
   private boolean NU;
   private double NV;
   private float jp;
   private float jq;
   private boolean GS = true;
   private boolean cJ = false;
   private int Ts = 0;
   private final BooleanModeValue Tt = new BooleanModeValue("Sub-Mode", this)
      .add(new SubMode("Hop"))
      .add(new SubMode("yPort"))
      .add(new SubMode("Fast"))
      .add(new SubMode("LowHop"))
      .cr("Hop");
   @EventLink
   public final dk<ej> Tu = var1x -> {
      if (ait.isMoving()) {
         String var2x = this.Tt.xq().getName();
         byte var3 = -1;
         switch (var2x.hashCode()) {
            case 2182268:
               if (!var2x.equals("Fast")) {
                  break;
               }

               var3 = 0;
            default:
               switch (var3) {
                  case 0:
                     if (!(aHu.bki.cyp > 0.0F)) {
                        this.Tq = true;
                        return;
                     }

                     if (aHu.bki.aO) {
                        if (ait.speed() > 0.3) {
                           this.Tq = false;
                        }

                        var1x.setOnGround(true);
                        ait.strafe(0.41);
                        aHu.bki.ug = 0.42F;
                        aHu.bka.dDF = 2.1F;
                        this.hV = 0;
                     } else {
                        if (this.hV >= 10) {
                           this.Tp = true;
                           ait.strafe(0.35F);
                           return;
                        }

                        if (this.Tp) {
                           if (this.Tq) {
                              ait.strafe(0.2);
                           } else if (this.hV <= 1) {
                              ait.strafe(0.35F);
                           } else {
                              ait.strafe((double)(0.69F - ((float)this.hV - 2.0F) * 0.019F));
                           }
                        }

                        aHu.bki.ug = 0.0;
                        aHu.bka.dDF = 0.9F;
                        var1x.setOnGround(true);
                        aHu.bki.aO = true;
                     }
               }
         }

         this.hV++;
      }
   };
   @EventLink
   public final dk<Event_ep> Tv = var1x -> {
      String var2x = this.Tt.xq().getName();
      byte var3 = -1;
      switch (var2x.hashCode()) {
         case 72745:
            if (!var2x.equals("Hop")) {
               break;
            }

            var3 = 0;
         default:
            switch (var3) {
               case 0:
                  double var4 = ait.getAllowedHorizontalDistance();
                  if (ait.isMoving()) {
                     switch (aHu.bki.tT) {
                        case 0:
                           float var6 = 0.39F;
                           float var7 = aHu.bki.cvm ? 0.42F : (var6 == 0.4F ? var6 : 0.42F);
                           aHu.bki.ug = ait.jumpBoostMotion((double)var7);
                           this.NV = var4 * 1.76;
                           break;
                        case 1:
                           this.NV = this.NV - 0.439 * (this.NV - var4);
                           break;
                        default:
                           this.NV = this.NV - this.NV / 159.9F;
                     }

                     aHu.bka.dDF = 1.0F;
                     this.NU = false;
                  } else if (!this.NU) {
                     this.NV = ait.getAllowedHorizontalDistance();
                     aHu.bka.dDF = 1.0F;
                     this.NU = true;
                  }

                  var1x.setSpeed(Math.max(this.NV, var4), Math.random() / 2000.0);
                  if (aHu.bki.cvN <= 20) {
                     var1x.setSpeed(this.NV * 2.0);
                  }

                  if (aHu.bki.isInWater()) {
                     var1x.setSpeed(0.4);
                  }

                  if (aHu.bki.a(net.minecraft.potion.a.djM)) {
                     var1x.setSpeed(0.93 * Math.max(this.NV, var4), 1.0);
                     if (aHu.bki.cvm) {
                        this.NV = ait.getAllowedHorizontalDistance();
                     }

                     if (aHu.bki.cvN <= 20) {
                        var1x.setSpeed(this.NV * 2.0);
                     }
                  }
            }
      }

      if (this.Tt.xq().getName().equals("yPort")) {
         ait.preventDiagonalSpeed();
         if (this.Ts > 0) {
            this.Ts--;
         } else {
            this.cJ = false;
         }

         if (aHu.aLB.ckO.RQ() && aHu.bki.aO) {
            aHu.bki.ug = 0.42F;
         }

         if (!aHu.aLB.ckO.RQ() && aHu.bki.tT < 2) {
            int var8 = aiy.wr();
            if (var8 == -1) {
            }

            if (!bb.a(false, true, false, false, false) && !this.e(ScaffoldModule.class).isEnabled()) {
               Random var9 = new Random();
               float var10 = var9.nextFloat();
               float var5 = var9.nextFloat();
               ahu.m(
                  new net.minecraft.network.play.client.k(
                     new net.minecraft.util.b(aHu.bki.gW, aHu.bki.gX, aHu.bki.gY), net.minecraft.util.ao.dzH.PK(), new ItemStack(Items.cTR), var10, 1.0F, var5
                  )
               );
            }

            if (this.GS) {
               this.GS = false;
            }

            if (aHu.bki.a(net.minecraft.potion.a.djM)) {
               ait.strafe(0.179 * (double)(1 + aHu.bki.b(net.minecraft.potion.a.djM).ajR()) + 0.46);
            } else {
               ait.strafe(0.4645);
            }

            if (!bb.a(false, true, true, false, false)) {
            }

            if (!bb.a(false, true, false, false, false) & this.cJ) {
               this.Tr = aHu.bki.aUE + 2;
            }

            if (!bb.a(false, true, false, false, false) & aHu.bki.aUE % 10 == 1) {
               this.Tr = aHu.bki.aUE + 2;
            }

            if (aHu.bki.aO) {
               aHu.bki.ug = 0.0;
               if (aHu.bki.a(net.minecraft.potion.a.djM)) {
                  ait.strafe(0.092 * (double)(1 + aHu.bki.b(net.minecraft.potion.a.djM).ajR()) + 0.55);
               } else {
                  ait.strafe(0.558);
               }
            }

            ait.preventDiagonalSpeed();
         } else {
            this.GS = true;
            if (aHu.bki.a(net.minecraft.potion.a.djM)) {
               ait.strafe(0.04 * (double)(1 + aHu.bki.b(net.minecraft.potion.a.djM).ajR()) + 0.41);
            } else {
               var1x.setSpeed(0.41);
            }
         }

         ait.preventDiagonalSpeed();
      }
   };
   @EventLink
   public final dk<Event_fa> Tw = var1x -> {
      if (ait.isMoving()) {
         if (this.Tt.xq().getName().equals("LowHop")) {
            if (aHu.bki.aO) {
               var1x.setPosY(0.42F);
               ait.strafe(0.69F + ait.speedPotionAmp(0.1));
               aHu.bki.ug = 0.0;
            } else {
               ait.strafe(0.41F + ait.speedPotionAmp(0.055));
            }

            if (aHu.bki.cvN <= 20) {
               ait.strafe(1.0 + ait.speedPotionAmp(0.055));
            }

            aHu.bki.setSprinting(true);
            aHu.bki.bob = true;
         }
      }
   };
   @EventLink
   public final dk<Event_ea> Tx = var1x -> {
      var1x.setJump(false);
      var1x.setSneak(false);
      this.jp = var1x.getForward();
      this.jq = var1x.getStrafe();
   };
   @EventLink
   public final dk<Event_er> Ty = var1x -> {
      this.cJ = true;
      this.Ts = 10;
   };
   @EventLink(
      cH = 1
   )
   dk<Event_ek> dq = var1x -> {
      if (this.Tt.xq().getName().equals("Hop")) {
         bs.a(new Vector2f((float)Math.toDegrees(ait.h(this.jp, this.jq)), aHu.bki.po), 2.0, cb.gJ);
      }
   };

   public Speed_VerusMode(String var1, SpeedModule var2) {
      super(var1, var2);
   }

   @Override
   public void onEnable() {
      this.GS = true;
      if (this.Tt.xq().getName().equals("yPort") && !bb.a(true, true, true, true, true) && !this.e(ScaffoldModule.class).isEnabled()) {
         Random var1 = new Random();
         float var2 = var1.nextFloat();
         float var3 = var1.nextFloat();
         ahu.m(
            new net.minecraft.network.play.client.k(
               new net.minecraft.util.b(aHu.bki.gW, aHu.bki.gX, aHu.bki.gY), net.minecraft.util.ao.dzH.PK(), new ItemStack(Items.cTR), var2, 1.0F, var3
            )
         );
      }

      this.Tp = this.Tq = false;
      this.hV = 0;
   }

   @Override
   public void onDisable() {
      if (this.Tt.xq().getName().equals("yPort") && !bb.a(true, true, true, true, true) && !this.e(ScaffoldModule.class).isEnabled()) {
         Random var1 = new Random();
         float var2 = var1.nextFloat();
         float var3 = var1.nextFloat();
         ahu.m(
            new net.minecraft.network.play.client.k(
               new net.minecraft.util.b(aHu.bki.gW, aHu.bki.gX, aHu.bki.gY), net.minecraft.util.ao.dzH.PK(), new ItemStack(Items.cTR), var2, 1.0F, var3
            )
         );
      }
   }
}
