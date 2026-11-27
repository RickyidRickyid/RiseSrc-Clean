package hackclient.rise;

import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.t;

public class LongJump_WatchdogFireBall2Mode extends aks<LongJumpModule> {
   public final BooleanValue OX = new BooleanValue("Boost", this, true);
   private int qK = -1;
   private int hV = -1;
   private boolean Lk;
   public static boolean Ll;
   private boolean Lm;
   private int Ln;
   private boolean Lo;
   private boolean OQ;
   rip.vantage.commons.util.time.a bN = new rip.vantage.commons.util.time.a();
   @EventLink
   public final dk<Event_fj> OY = var1x -> {
      Packet var2x = var1x.ds();
      if (var2x instanceof net.minecraft.network.play.client.k
         && ((net.minecraft.network.play.client.k)var1x.ds()).lN() != null
         && ((net.minecraft.network.play.client.k)var1x.ds()).lN().bP() instanceof net.minecraft.item.az) {
         this.Lo = true;
         if (aHu.bki.aO) {
            aHu.bki.jump();
         }
      }
   };
   @EventLink
   public final dk<Event_fi> OZ = var1x -> {
      if (aHu.bki != null && aHu.bkd != null) {
         Packet var2x = var1x.ds();
         if (var2x instanceof t) {
            if (((t)var1x.ds()).getEntityID() != aHu.bki.getEntityId()) {
               return;
            }

            if (this.Lo) {
               this.hV = 0;
               this.Lk = true;
               this.Lo = false;
               Ll = true;
            }
         }
      }
   };
   @EventLink(
      cH = 0
   )
   public final dk<ej> Pa = var1x -> {
      if (aHu.bki != null && aHu.bkd != null) {
         if (aHu.bki.cxN == 10) {
            aHu.bki.ug = 1.1F;
         }

         if (aHu.bki.ae <= 80 && aHu.bki.ae >= 1 && (aHu.bki.ae % 1 == 0 || aHu.bki.ae <= 15)) {
            aHu.bki.ug += 0.028F;
         }

         if (aHu.bki.ae == 28) {
            if (this.OX.xq()) {
            }

            aHu.bki.ug = 0.16F;
         }

         if (aHu.bki.ae == 33) {
            aHu.bki.ug = -0.082F;
         }

         if (aHu.bki.ae == 27) {
         }

         if (aHu.bki.ae == 22) {
         }

         if (aHu.bki.ae >= 35 && aHu.bki.ae <= 50) {
            ait.strafe();
         }

         if (aHu.bki.ae >= 3 && aHu.bki.ae <= 50) {
            ait.strafe();
         }

         if (this.Ln == 0) {
            var1x.setYaw(aHu.bki.pn - 180.0F);
            var1x.setPitch(89.0F);
            int var2x = this.hN();
            if (var2x != -1 && var2x != aHu.bki.cLn.cMU) {
               this.qK = aHu.bki.cLn.cMU;
               if (aHu.bki.cuV > 1) {
                  aHu.bki.cLn.cMU = var2x;
               }
            }
         }

         if (this.Ln == 1) {
            if (!this.Lm) {
               ahu.m(new net.minecraft.network.play.client.k(aHu.bki.VW()));
               this.Lm = true;
            }
         } else if (this.Ln == 2 && this.qK != -1) {
            aHu.bki.cLn.cMU = this.qK;
            this.qK = -1;
         }

         if (this.hV > 1) {
            this.toggle();
         } else {
            if (this.Lk) {
               Ll = true;
               this.hO();
               this.hV++;
            }

            if (this.Ln < 3) {
               this.Ln++;
            }

            if (this.Lk) {
               if (this.hV > 1) {
                  Ll = this.Lk = false;
                  this.hV = 0;
                  return;
               }

               Ll = true;
               this.hV++;
               this.hO();
            }
         }
      }
   };
   @EventLink
   public final dk<Event_ep> Pb = var0 -> {
      if (aHu.bki.ae <= 70 && aHu.bki.ae >= 1 && (aHu.bki.ae % 1 == 0 || aHu.bki.ae <= 15)) {
         aHu.bki.uf *= 1.0003;
         aHu.bki.uh *= 1.0003;
      }

      if (aHu.bki.cxN == 10) {
      }

      if (aHu.bki.ae == 1) {
         aHu.bki.uf *= 1.15;
         aHu.bki.uh *= 1.15;
         aHu.bki.ug = 1.33;
      }

      if (aHu.bki.ae == 15) {
         aHu.bki.ug = 0.39;
      }

      if (aHu.bki.ae == 22) {
         aHu.bki.ug = 0.05;
      }

      if (aHu.bki.ae == 23) {
         aHu.bki.ug = 0.005;
      }

      if (aHu.bki.ae == 24) {
         aHu.bki.ug += 0.01;
         ChatUtil.c(aHu.bki.ug);
      }

      if (aHu.bki.ae == 25) {
         aHu.bki.ug += 0.015;
         ChatUtil.c(aHu.bki.ug);
      }

      if (aHu.bki.ae == 26) {
         aHu.bki.ug += 0.015;
         ChatUtil.c(aHu.bki.ug);
      }

      if (aHu.bki.ae == 33) {
         aHu.bki.ug += 0.015;
      }

      if (aHu.bki.ae == 35) {
         aHu.bki.ug += 0.015;
         ChatUtil.c(aHu.bki.ug);
      }

      if (aHu.bki.ae == 38) {
         aHu.bki.ug += 0.03;
         ChatUtil.c(aHu.bki.ug);
      }

      if (aHu.bki.cxN == 8) {
         aHu.bki.uf *= 1.02;
         aHu.bki.uh *= 1.02;
      }

      if (aHu.bki.cxN == 7) {
         aHu.bki.uf *= 1.0004;
         aHu.bki.uh *= 1.0004;
      }

      if (aHu.bki.cxN == 6) {
         aHu.bki.uf *= 1.0004;
         aHu.bki.uh *= 1.0004;
      }

      if (aHu.bki.cxN == 5) {
         aHu.bki.uf *= 1.0004;
         aHu.bki.uh *= 1.0004;
      }

      if (aHu.bki.cxN <= 4 && aHu.bki.cxN != 0) {
         aHu.bki.uf *= 1.0004;
         aHu.bki.uh *= 1.0004;
      }
   };

   public LongJump_WatchdogFireBall2Mode(String var1, LongJumpModule var2) {
      super(var1, var2);
   }

   @Override
   public void onDisable() {
      if (aHu.bki.aO) {
         ait.stop();
      }

      if (this.qK != -1) {
         aHu.bki.cLn.cMU = this.qK;
      }

      this.hV = this.qK = -1;
      this.Lk = Ll = this.Lm = false;
      this.Ln = 0;
   }

   @Override
   public void onEnable() {
      if (this.hN() == -1) {
         ChatUtil.b("Could not find Fireball");
         this.toggle();
      } else {
         Ll = true;
         this.Ln = 0;
      }
   }

   private void hO() {
      ait.strafe(1.768F);
   }

   private int hN() {
      int var1 = -1;

      for (int var2 = 0; var2 < 9; var2++) {
         ItemStack var3 = aHu.bki.cLn.fi(var2);
         if (var3 != null && var3.bP() == Items.cVf) {
            var1 = var2;
            break;
         }
      }

      return var1;
   }
}
