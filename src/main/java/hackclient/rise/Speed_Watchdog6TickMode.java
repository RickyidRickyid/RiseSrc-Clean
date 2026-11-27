package hackclient.rise;

import java.util.Objects;
import net.minecraft.block.Block;
import net.minecraft.block.BlockStairs;
import net.minecraft.entity.Entity;
import net.minecraft.init.Blocks;
import net.minecraft.network.Packet;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.Vec3;

public class Speed_Watchdog6TickMode extends aks<SpeedModule> {
   private static float SE = 0.0F;
   private static float SF = 42.5F;
   private Entity TH = null;
   private int Sh = 0;
   private boolean TI = false;
   public static boolean Ou;
   public static boolean Ov;
   public static int hQ;
   double jz;
   boolean Ow;
   public static int Ox;
   public static int Oy;
   private double OB;
   private double OC;
   private double OD;
   private double OE;
   private double OF;
   public static double OG;
   @EventLink
   public final dk<Event_fi> TJ = var0 -> {
      Packet var10000 = var0.ds();
      Objects.requireNonNull(var10000);
      Packet var1x = var10000;
      switch (var1x) {
      
         default:
            break;
      }
   };
   @EventLink
   public final dk<Event_ea> TK = var0 -> {
      if (hQ < 23 && hQ > 7) {
         var0.setJump(false);
      }
   };
   @EventLink
   public final dk<Event_fa> TL = var0 -> {
      if (hQ < 23 && hQ > 7) {
         var0.setPosZ(0.0);
         var0.setPosX(0.0);
      }
   };
   @EventLink
   public final dk<Event_ep> TM = var1x -> {
      if (aHu.bki.aO) {
         this.TI = false;
      }

      AxisAlignedBB var2x = aHu.bki.Ve();
      net.minecraft.client.multiplayer.j var3 = aHu.bkd;

      for (double var4 = var2x.dwX; var4 < var2x.dxa; var4 += 0.3) {
         for (double var6 = var2x.dwZ; var6 < var2x.dxc; var6 += 0.3) {
            net.minecraft.util.b var8 = new net.minecraft.util.b(var4, var2x.dwY - 0.05, var6);
            Block var9 = var3.L(var8).dg();
            if (var9 instanceof BlockStairs) {
               this.TI = true;
               break;
            }
         }

         if (this.TI) {
            break;
         }
      }

      double var10 = net.minecraft.util.bt.aM(Math.toDegrees(ait.direction()));
      double var11 = net.minecraft.util.bt.aM(Math.toDegrees(Math.atan2(aHu.bki.uh, aHu.bki.uf)) - 90.0);
      if (aHu.bki.cxN == 9 && hQ < 23) {
         hQ = 23;
      }

      if (hQ > 24 && !this.TI && aHu.bki.cwr > 5) {
         if (aHu.bki.tT == 0) {
            if (hQ <= 48 && (aHu.bki.a(net.minecraft.potion.a.djM) || hQ <= 66)) {
               ait.strafe(ait.getAllowedHorizontalDistance() - 0.01);
            } else {
               ait.strafe(ait.getAllowedHorizontalDistance());
            }

            if (aHu.bki.aO) {
               aHu.bki.jump();
            }
         }

         if (aHu.bki.tT == 1) {
            if (aHu.bki.a(net.minecraft.potion.a.djM) && aHu.bki.b(net.minecraft.potion.a.djM).dkA + 1 >= 2) {
               ait.strafe(0.48);
            } else if (aHu.bki.a(net.minecraft.potion.a.djM) && aHu.bki.b(net.minecraft.potion.a.djM).dkA + 1 >= 2) {
               ait.strafe(0.4);
            } else if (aHu.bki.a(net.minecraft.potion.a.djM) && aHu.bki.b(net.minecraft.potion.a.djM).dkA + 1 == 1) {
               ait.strafe(0.405);
            } else {
               ait.strafe(0.33);
            }

            aHu.bki.ug = 0.31;
         }

         if (aHu.bki.tT == 2) {
            if (aHu.bki.a(net.minecraft.potion.a.djM)) {
               aHu.bki.uf *= 1.005;
               aHu.bki.uh *= 1.005;
            }

            aHu.bki.ug -= 0.11;
         }

         if (aHu.bki.tT == 3) {
            aHu.bki.ug -= 0.22;
         }

         if (aHu.bki.tT == 4) {
            if (aHu.bki.a(net.minecraft.potion.a.djM)) {
               if (hQ > 66) {
                  aHu.bki.uf *= 1.01;
                  aHu.bki.uh *= 1.01;
               }
            } else {
               aHu.bki.uf *= 1.005;
               aHu.bki.uh *= 1.005;
            }
         }

         if (aHu.bki.tT == 5 && aiv.ag(aHu.bki.ug * 2.0)) {
            aHu.bki.ug += 0.085;
            if (aHu.bki.a(net.minecraft.potion.a.djM)) {
               if (hQ > 66) {
                  ait.strafe(ait.getAllowedHorizontalDistance() * 1.069);
               }
            } else {
               ait.strafe();
               if (hQ > 154) {
               }
            }
         }

         if (aiv.q(0.0, aHu.bki.ug, 0.0) != Blocks.cOs) {
            if (aHu.bki.a(net.minecraft.potion.a.djM)) {
               if (hQ > 66) {
                  ait.strafe(ait.getAllowedHorizontalDistance() * 1.059);
               }
            } else {
               ait.strafe();
            }
         }

         if (aiv.we()) {
         }

         aHu.bki.cvJ = 0.2F;
         if (aHu.bki.tT == 1) {
         }

         if (ait.speed() < 0.125) {
            ait.strafe(0.125);
         }

         if (ahr.n(var10, var11) > 40.0 && aHu.bki.a(net.minecraft.potion.a.djM)) {
            aHu.bki.uf *= 0.74;
            aHu.bki.uh *= 0.74;
         }
      }

      if (hQ < 8 || this.TI || aHu.bki.cwr < 6) {
         if (aHu.bki.aO) {
            aHu.bki.jump();
         }

         if (aHu.bki.aO && !aHu.bki.a(net.minecraft.potion.a.djM)) {
            ait.strafe(ait.getAllowedHorizontalDistance() - 0.01);
         } else if (aHu.bki.aO) {
            ait.strafe(0.26);
         }

         if (ait.speed() < 0.125) {
            ait.strafe(0.125);
         }

         if (aHu.bki.tT == 1) {
            ait.strafe();
            aHu.bki.ug += 0.057F;
         }

         if (aHu.bki.tT == 3) {
            aHu.bki.ug -= 0.1309F;
         }

         if (aHu.bki.tT == 4) {
            aHu.bki.ug -= 0.2;
         }

         if (aHu.bki.tT == 5) {
         }
      }

      if (hQ == 24) {
         ait.strafe(0.125);
      }
   };
   @EventLink
   public final dk<Event_ek> TN = var0 -> {
      if (hQ > 44 && hQ < 47) {
      }
   };
   @EventLink
   public final dk<ej> TO = var0 -> {
      aHu.bki.Ve();
      hQ++;
      if (hQ < 23) {
         if (aHu.bki.aO && hQ > 3) {
            var0.setPosY(var0.getPosY() + (hQ % 2 != 0 ? 0.296875 : 0.001));
            var0.setOnGround(false);
         }
      } else if (aHu.bki.aO) {
         var0.setPosY(var0.getPosY() + 0.001);
      }
   };
   @EventLink
   public final dk<Event_ee> TP = var1x -> {
      if (hQ >= 23 && hQ >= 8 && !this.TI && aHu.bki.cwr >= 6) {
         var1x.setJumpMotion(0.4F);
      } else {
         var1x.setJumpMotion(0.42F);
      }
   };
   @EventLink
   public final dk<Event_ei> TQ = var0 -> {
      double var1x = net.minecraft.util.bt.aM(Math.toDegrees(ait.direction()));
      double var3 = net.minecraft.util.bt.aM(Math.toDegrees(Math.atan2(aHu.bki.uh, aHu.bki.uf)) - 90.0);
      if (ahr.n(var1x, var3) > 90.0) {
         if (aHu.bki.a(net.minecraft.potion.a.djM)) {
            ait.a(ait.speed(), (float)var3 - 180.0F);
         } else {
            ait.a(ait.speed(), (float)var3 - 180.0F);
         }
      }
   };

   public Speed_Watchdog6TickMode(String var1, SpeedModule var2) {
      super(var1, var2);
   }

   @Override
   public void onEnable() {
      this.OE = (double)aHu.bki.pn;
      this.OF = (double)aHu.bki.po;
      hQ = 0;
      aHu.bki.pn = (float)this.OE;
      if (aHu.bki.aO) {
         aHu.bki.jump();
      } else {
         ChatUtil.b("start on the ground");
         this.xk().setEnabled(false);
      }

      this.OB = aHu.bki.gW;
      this.OC = aHu.bki.gX;
      this.OD = aHu.bki.gY;
      this.jz = aHu.bki.gX;
      Ov = true;
      Ou = false;
   }

   @Override
   public void onDisable() {
      double var1 = aHu.bki.gW - this.OB;
      double var3 = aHu.bki.gX - this.OC;
      double var5 = aHu.bki.gY - this.OD;
      double var7 = Math.sqrt(var1 * var1 + var3 * var3 + var5 * var5);
      Ou = false;
      this.Ow = false;
      ChatUtil.b(aHu.bki.ae);
      ChatUtil.c("Distance traveled: " + var7);
      if (aHu.bki.aO) {
         ait.stop();
      }

      aHu.bki.cvJ = 0.6F;
   }

   private boolean a(Vec3 var1, Vec3 var2) {
      net.minecraft.client.entity.c var3 = net.minecraft.client.d.BL().bki;
      net.minecraft.client.multiplayer.j var4 = net.minecraft.client.d.BL().bkd;
      AxisAlignedBB var5 = var3.Ve().ag(var2.dDW, var2.dDX, var2.dDY);
      return !var4.a(var3, var5).isEmpty();
   }
}
