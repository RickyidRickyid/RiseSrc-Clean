package hackclient.rise;

import java.util.ArrayList;
import java.util.Objects;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.t;

public class LongJump_WatchdogFireBallMode extends aks<LongJumpModule> {
   public final BooleanValue OP = new BooleanValue("Boost", this, true);
   private int qK = -1;
   private int hV = -1;
   private boolean Lk;
   public static boolean Ll;
   private boolean Lm;
   private int Ln;
   private boolean Lo;
   private boolean OQ;
   rip.vantage.commons.util.time.a bN = new rip.vantage.commons.util.time.a();
   public static boolean dj = false;
   public static boolean tv;
   private int tT;
   private final ArrayList<Packet<?>> OR = new ArrayList<>();
   private float ud;
   private double vD;
   private double vE;
   private boolean gD;
   @EventLink
   public final dk<Event_fj> OS = var1x -> {
      Packet var2x = var1x.ds();
      if (var2x instanceof net.minecraft.network.play.client.k
         && ((net.minecraft.network.play.client.k)var1x.ds()).lN() != null
         && ((net.minecraft.network.play.client.k)var1x.ds()).lN().bP() instanceof net.minecraft.item.az) {
         this.Lo = true;
      }

      if (this.Ln == 1) {
      }
   };
   @EventLink(
      cH = 2
   )
   public final dk<Event_fi> OT = var1x -> {
      Packet var2x = var1x.ds();
      if (!tv) {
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

         Packet var10000 = var1x.ds();
         Objects.requireNonNull(var10000);
         Object var3 = var10000;
         switch (var3) {
            case t var5:
               if (var5.getEntityID() == aHu.bki.getEntityId() && !var1x.isCancelled()) {
                  this.hV = 0;
                  this.Lk = true;
                  this.Lo = false;
                  Ll = true;
                  this.OR.add(var5);
                  var1x.cF();
                  dj = true;
                  double var10 = (double)var5.ahz() / 8000.0;
                  double var8 = (double)var5.ahB() / 8000.0;
                  this.ud = (float)Math.toDegrees(Math.atan2(var8, var10));
                  if (this.ud < -180.0F) {
                     this.ud += 360.0F;
                  }

                  if (this.ud > 180.0F) {
                     this.ud -= 360.0F;
                  }

                  this.vD = var10;
                  this.vE = var8;
               }
               break;
            case net.minecraft.network.play.server.bc var6:
               if (dj) {
                  var1x.cF();
                  this.OR.add(var6);
               }
               break;
            case net.minecraft.network.play.server.a var7:
               if (dj) {
                  var1x.cF();
                  this.OR.add(var7);
               }
               break;
            default:
               if (dj) {
               }
         }
      }
   };
   @EventLink
   public final dk<ej> OU = var1x -> {
      if (this.Ln == 0) {
         bs.d(false);
         bs.a(new Vector2f(aHu.bki.pn, 89.0F), 10.0, cb.gH);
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
         }
      }
   };
   @EventLink(
      cH = 2
   )
   public final dk<Event_ek> OV = var1x -> {
      if (dj && aHu.bki.tT == 13) {
         tv = true;
         dj = false;
         this.OR.forEach(ahu::q);
         this.OR.clear();
         tv = false;
         this.tT = 0;
      }

      if (!aHu.bki.aO) {
         bs.a(new Vector2f(aHu.bki.pn + 45.0F, aHu.bki.po), 10.0, cb.gH);
      }
   };
   @EventLink
   public final dk<Event_ea> OW = var1x -> {
      if (this.gD) {
         this.gD = false;
      }

      if (dj || tv) {
         this.gD = false;
      }

      if (!dj && tv) {
      }
   };

   public LongJump_WatchdogFireBallMode(String var1, LongJumpModule var2) {
      super(var1, var2);
   }

   @Override
   public void onDisable() {
      this.OR.clear();
      tv = false;
      dj = false;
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
      if (aHu.bki.aO) {
      }

      this.OR.clear();
      tv = false;
      dj = false;
      if (this.hN() == -1) {
         ChatUtil.b("Could not find Fireball");
         this.toggle();
      } else {
         Ll = true;
         this.Ln = 0;
      }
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
